class LoginSystem {
    String username = "admin";
    String password = "1234";

    void check(String u, String p) {
        if (u.equals(username) && p.equals(password)) {
            System.out.println("Login OK");
        } else {
            System.out.println("Login Failed");
        }
    }
}
class LoginSystem_demo {

    public static void main(String[] args) {
        LoginSystem l = new LoginSystem();
        l.check("admin", "1234");  
        l.check("user", "pass");   
    }
} 