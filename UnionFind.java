package SocialNetworkProject;
import java.util.*;
class UnionFind {
    private Map<String, String> parent;

    public UnionFind(Set<String> users) {
        parent = new HashMap<>();
        for (String user : users) {
            parent.put(user, user);
        }
    }

    private String find(String user) {
        if (!parent.get(user).equals(user)) {
            parent.put(user, find(parent.get(user))); // Path compression
        }
        return parent.get(user);
    }

    public void union(String user1, String user2) {
        String root1 = find(user1);
        String root2 = find(user2);
        if (!root1.equals(root2)) {
            parent.put(root1, root2);
        }
    }

    public List<Set<String>> getGroups() {
        Map<String, Set<String>> groups = new HashMap<>();
        for (String user : parent.keySet()) {
            String root = find(user);
            groups.putIfAbsent(root, new HashSet<>());
            groups.get(root).add(user);
        }
        return new ArrayList<>(groups.values());
    }
}
