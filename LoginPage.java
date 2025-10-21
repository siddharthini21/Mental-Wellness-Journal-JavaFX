import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.util.HashMap;

public class LoginPage {
    private Stage stage;
    private HashMap<String, String> users = new HashMap<>();

    public LoginPage(Stage stage) {
        this.stage = stage;
        users.put("sid", "1234"); // demo user
    }

    public void start(Stage stage) {
        VBox root = new VBox(15);
        root.setStyle("-fx-padding: 40; -fx-alignment: center; -fx-background-color: #FFF3E0;");

        Label title = new Label("Mental Wellness Journal");
        title.setFont(new Font("Arial Black", 28));

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        Label message = new Label();

        Button loginBtn = new Button("Sign In");
        loginBtn.setOnAction(e -> {
            String user = usernameField.getText();
            String pass = passwordField.getText();
            if(users.containsKey(user)) {
                if(users.get(user).equals(pass)) {
                    new EntryPage(stage, user).start(stage);
                } else {
                    message.setText("Incorrect password!");
                }
            } else {
                message.setText("User not found. Please sign up.");
            }
        });

        Hyperlink signUpLink = new Hyperlink("New User? Sign up here");
        signUpLink.setOnAction(e -> {
            String user = usernameField.getText();
            String pass = passwordField.getText();
            if(user.isEmpty() || pass.isEmpty()) { message.setText("Enter username and password"); return; }
            users.put(user, pass);
            message.setText("User created! Now sign in.");
        });

        root.getChildren().addAll(title, usernameField, passwordField, loginBtn, message, signUpLink);

        Scene scene = new Scene(root, 600, 500);
        stage.setScene(scene);
        stage.setTitle("Login - Mental Wellness Journal");
        stage.show();
    }
}

