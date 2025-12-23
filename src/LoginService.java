public class LoginService {

    public static boolean login(String username, String password) {

        if (username == null || username.trim().isEmpty()) {
            return false;
        }

        if (password == null || password.trim().isEmpty()) {
            return false;
        }

        if (!username.equals("admin") || !password.equals("admin123")) {
            return false;
        }

        return true;
    }
}
