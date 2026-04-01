public class User {
    private String userId;       
    private boolean isValid;    

    public User(String userId) {
        this.userId = userId;
        this.isValid = true;
    }

    public String getUserId() { return userId; }
    public boolean isValid() { return isValid; }
    public void setValid(boolean valid) { isValid = valid; }
}
