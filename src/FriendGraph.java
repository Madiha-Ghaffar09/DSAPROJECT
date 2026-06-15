import java.util.ArrayList;
import java.util.HashMap;

class FriendGraph {

    private HashMap<String, ArrayList<String>> graph;

    public FriendGraph() {
        graph = new HashMap<>();
    }

    public void addUser(String username) {

        if (!graph.containsKey(username)) {
            graph.put(username, new ArrayList<>());
        }
    }

    public void addFriend(String user1, String user2) {

        addUser(user1);
        addUser(user2);

        graph.get(user1).add(user2);
        graph.get(user2).add(user1);
    }

    public ArrayList<String> getFriends(String username) {

        if (!graph.containsKey(username)) {
            return new ArrayList<>();
        }

        return graph.get(username);
    }

    public void displayFriends(String username) {

        if (!graph.containsKey(username)) {
            System.out.println("User not found!");
            return;
        }

        System.out.println("Friends of " + username + ":");

        for (String friend : graph.get(username)) {
            System.out.println(friend);
        }
    }
}