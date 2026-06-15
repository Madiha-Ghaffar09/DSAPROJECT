import java.io.*;
import java.util.HashMap;

class UserManager {

    private HashMap<String, User> users;

    public UserManager() {
        users = new HashMap<>();
        loadUsers();
    }

    public boolean registerUser(User user) {

        if (users.containsKey(user.getUsername())) {
            return false;
        }

        users.put(user.getUsername(), user);
        saveUsers();

        return true;
    }

    public boolean login(String username, String password) {

        User user = users.get(username);

        if (user == null) {
            return false;
        }

        return user.getPassword().equals(password);
    }

    public User getUser(String username) {
        return users.get(username);
    }

    private void saveUsers() {

        try {

            PrintWriter writer =
                    new PrintWriter(new FileWriter("users.txt"));

            for (User user : users.values()) {
                writer.println(user);
            }

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadUsers() {

        try {

            File file = new File("users.txt");

            if (!file.exists()) {
                return;
            }

            BufferedReader br =
                    new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length == 3) {

                    User user = new User(
                            data[0],
                            data[1],
                            data[2]
                    );

                    users.put(user.getUsername(), user);
                }
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}