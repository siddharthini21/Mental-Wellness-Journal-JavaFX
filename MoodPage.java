import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class MoodPage {
    private Stage stage;
    private String username;
    private String mood;

    public MoodPage(Stage stage, String username, String mood) {
        this.stage = stage;
        this.username = username;
        this.mood = mood;
    }

    public void start(Stage stage) {
        VBox root = new VBox(20);
        root.setStyle("-fx-padding: 30; -fx-alignment: center; -fx-background-color: #FFFDE7;");

        Label moodLabel = new Label("MOOD DETECTED: " + mood);
        moodLabel.setFont(new Font("Arial Black", 28));

        Label quoteLabel = new Label(Utils.getQuoteForMood(mood));
        quoteLabel.setFont(new Font("Arial Italic", 18));

        Hyperlink therapistLink = new Hyperlink("Need a therapist? Click here!");
        therapistLink.setOnAction(e -> Main.getHostServicesInstance().showDocument("https://www.betterhelp.com/"));

        HBox sectionButtons = new HBox(15);
        Button gamesBtn = new Button("Games");
        Button storyBtn = new Button("Story");

        gamesBtn.setOnAction(e -> MiniGames.show(stage));
        storyBtn.setOnAction(e -> showStory());

        sectionButtons.getChildren().addAll(gamesBtn, storyBtn);

        root.getChildren().addAll(moodLabel, quoteLabel, therapistLink, sectionButtons);

        Scene scene = new Scene(root, 600, 500);
        stage.setScene(scene);
        stage.setTitle("Mood - Mental Wellness Journal");
        stage.show();
    }

    private void showStory() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Funny Story");
        alert.setHeaderText("Here's a quick story for you 😄");
        alert.setContentText(Utils.getFunnyStory());
        alert.showAndWait();
    }
}

