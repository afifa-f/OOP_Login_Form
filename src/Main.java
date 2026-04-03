import com.loginform.users.LoginForm;
import com.loginform.authentication.SimpleAuthenticator;

public class Main {
    static void main() {

        boolean loggedIn = false;
        int failedAttempts = 0;

        while (!loggedIn && failedAttempts < 3) {
            LoginForm user = new LoginForm();
            user.userLogin();
            SimpleAuthenticator auth = new SimpleAuthenticator();
            boolean correctDetails = auth.authenticate(user.getEnteredUsername(), user.getEnteredPassword());

            if (correctDetails){
                loggedIn = true;
                IO.println(user.getEnteredUsername() + " has logged in");
            } else {
                failedAttempts++;
                if (failedAttempts < 3) {
                    int attempts = 3 - failedAttempts;
                    IO.println("Incorrect username or password! " + attempts + " attempts remaining");
                }
            }
        }
    }
}
