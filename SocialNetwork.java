package SocialNetworkProject;

import java.util.*;
public class SocialNetwork {
    private Map<String, Set<String>> friendsMap = new HashMap<>();

    // Add a user to the network
    public void addUser(String name) {
        friendsMap.putIfAbsent(name, new HashSet<>());
    }

    // Add friendship (both ways)
    public void addFriend(String user1, String user2) {
        addUser(user1);
        addUser(user2);
        friendsMap.get(user1).add(user2);
        friendsMap.get(user2).add(user1);
    }

    // Remove friendship
    public void removeFriend(String user1, String user2) {
        if (friendsMap.containsKey(user1))
            friendsMap.get(user1).remove(user2);
        if (friendsMap.containsKey(user2))
            friendsMap.get(user2).remove(user1);
    }

    // Suggest friends-of-friends using BFS
    public List<String> suggestFriends(String user) {
        List<String> suggestions = new ArrayList<>();
        if (!friendsMap.containsKey(user))
            return suggestions;

        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();
        Map<String, Integer> level = new HashMap<>();

        visited.add(user);
        queue.add(user);
        level.put(user, 0);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            for (String neighbor : friendsMap.get(current)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    level.put(neighbor, level.get(current) + 1);
                    queue.add(neighbor);
                    // Friends-of-friends are at distance 2
                    if (level.get(neighbor) == 2) {
                        suggestions.add(neighbor);
                    }
                }
            }
        }
        return suggestions;
    }

    // Find connected components using Union-Find
    public List<Set<String>> getConnectedComponents() {
        UnionFind uf = new UnionFind(friendsMap.keySet());
        for (String user : friendsMap.keySet()) {
            for (String friend : friendsMap.get(user)) {
                uf.union(user, friend);
            }
        }
        return uf.getGroups();
    }
}
