package SocialNetworkProject;
public class Main {
    public static void main(String[] args) {
        SocialNetwork sn = new SocialNetwork();

        sn.addFriend("Alice", "Bob");
        sn.addFriend("Bob", "Charlie");
        sn.addFriend("Charlie", "David");
        sn.addFriend("Eve", "Frank");

        System.out.println("Friend suggestions for Alice: " + sn.suggestFriends("Alice"));
        System.out.println("Connected components: " + sn.getConnectedComponents());

        sn.addFriend("Alice", "Eve");
        System.out.println("Connected components after linking Alice & Eve: " + sn.getConnectedComponents());
    }
}
