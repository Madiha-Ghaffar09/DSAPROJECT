class Post {

    private String username;
    private String content;
    private int likes;

    public Post(String username, String content) {
        this.username = username;
        this.content = content;
        this.likes = 0;
    }

    public String getUsername() {
        return username;
    }

    public String getContent() {
        return content;
    }

    public int getLikes() {
        return likes;
    }

    public void likePost() {
        likes++;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }

    @Override
    public String toString() {
        return "Posted By: " + username +
                "\nPost: " + content +
                "\nLikes: " + likes;
    }
}