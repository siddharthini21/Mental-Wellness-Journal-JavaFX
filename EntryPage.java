import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.text.Font;
import javafx.stage.Stage;

import java.io.*;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.Locale;

public class EntryPage {
    private Stage stage;
    private String username;

    public EntryPage(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public void start(Stage stage) {
        VBox root = new VBox(15);
        root.setStyle("-fx-padding: 30; -fx-alignment: center; -fx-background-color: #E0F7FA;");

        Label title = new Label("Write Your Day");
        title.setFont(new Font("Arial Bold", 24));

        DatePicker datePicker = new DatePicker(LocalDate.now());

        TextArea entryArea = new TextArea();
        entryArea.setPromptText("How was your day? Write freely...");

        Button saveBtn = new Button("Save Entry");
        Label message = new Label();

        saveBtn.setOnAction(e -> {
            String entry = entryArea.getText();
            if(entry.isEmpty()) { message.setText("Entry cannot be empty!"); return; }

            LocalDate date = datePicker.getValue();
            String dayName = date.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);

            String mood = Utils.detectMood(entry);

            saveEntry(username, date.toString(), dayName, entry, mood);

            new MoodPage(stage, username, mood).start(stage);
        });

        root.getChildren().addAll(title, datePicker, entryArea, saveBtn, message);

        Scene scene = new Scene(root, 600, 500);
        stage.setScene(scene);
        stage.setTitle("Mental Wellness Journal - Entry");
        stage.show();
    }

    private void saveEntry(String username, String date, String day, String entry, String mood) {
        try {
            File folder = new File("data");
            if(!folder.exists()) folder.mkdir();
            BufferedWriter bw = new BufferedWriter(new FileWriter("data/entries.txt", true));
            bw.write("User: " + username + "\n");
            bw.write("Date: " + date + " (" + day + ")\n");
            bw.write("Entry: " + entry + "\n");
            bw.write("Mood: " + mood + "\n");
            bw.write("-----\n");
            bw.close();
        } catch(Exception e) { e.printStackTrace(); }
    }
}

