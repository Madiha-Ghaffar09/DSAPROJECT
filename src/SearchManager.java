class SearchManager {

    private UserManager userManager;

    public SearchManager(UserManager userManager) {
        this.userManager = userManager;
    }

    public User searchUser(String username) {
        return userManager.getUser(username);
    }
}