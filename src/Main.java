import com.loginform.users.LoginForm;

void main() {
    LoginForm user = new LoginForm("", "");
    user.userLogin();

    if (user.authenticate()) {
        IO.println("Welcome " + user.getEnteredUsername());
    } else {
        IO.println("Incorrect details");
    }
}
