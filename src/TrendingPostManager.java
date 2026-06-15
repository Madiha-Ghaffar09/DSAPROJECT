import java.util.Comparator;
import java.util.PriorityQueue;

class TrendingPostManager {

    private PriorityQueue<Post> trendingPosts;

    public TrendingPostManager() {

        trendingPosts = new PriorityQueue<>(
                new Comparator<Post>() {
                    @Override
                    public int compare(Post p1, Post p2) {
                        return p2.getLikes() - p1.getLikes();
                    }
                }
        );
    }

    public void addPost(Post post) {
        trendingPosts.add(post);
    }

    public Post getTopTrendingPost() {

        if (trendingPosts.isEmpty()) {
            return null;
        }

        return trendingPosts.peek();
    }

    public void displayTrendingPosts() {

        PriorityQueue<Post> temp =
                new PriorityQueue<>(trendingPosts);

        while (!temp.isEmpty()) {
            System.out.println(temp.poll());
            System.out.println("------------------");
        }
    }
}