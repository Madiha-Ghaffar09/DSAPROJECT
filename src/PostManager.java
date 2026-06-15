import java.io.*;

class PostManager {

    private CustomLinkedList<Post> posts;

    public PostManager() {
        posts = new CustomLinkedList<>();
        loadPosts();
    }

    public void addPost(Post post) {
        posts.add(post);
        savePosts();
    }

    public CustomLinkedList<Post> getPosts() {
        return posts;
    }

    public void likePost(int index) {

        Post post = posts.get(index);

        if(post != null){

            post.likePost();

            savePosts();
        }
    }

    private void savePosts() {

        try {

            PrintWriter writer =
                    new PrintWriter(new FileWriter("posts.txt"));

            for (int i = 0; i < posts.size(); i++) {

                Post post = posts.get(i);

                writer.println(
                        post.getUsername() + "," +
                                post.getContent() + "," +
                                post.getLikes()
                );
            }

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadPosts() {

        try {

            File file = new File("posts.txt");

            if (!file.exists()) {
                return;
            }

            BufferedReader br =
                    new BufferedReader(new FileReader(file));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                if (data.length >= 3) {

                    Post post =
                            new Post(data[0], data[1]);

                    int likes =
                            Integer.parseInt(data[2]);

                    for (int i = 0; i < likes; i++) {
                        post.likePost();
                    }

                    posts.add(post);
                }
            }

            br.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}