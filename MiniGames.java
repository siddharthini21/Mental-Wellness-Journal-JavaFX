
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.*;

public class MiniGames {

    private static final int SIZE = 3;
    private static Button[][] buttons = new Button[SIZE][SIZE];
    private static boolean gameOver = false;

    public static void show(Stage stage) {
        Stage gameStage = new Stage();
        gameStage.setTitle("Tic Tac Toe 🎮");

        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setStyle("-fx-padding: 30; -fx-background-color: #FFF3E0;");

        Label status = new Label("Your Turn (X)");
        status.setStyle("-fx-font-size: 18px; -fx-text-fill: #4E342E;");

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                Button btn = new Button("");
                btn.setMinSize(80, 80);
                btn.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-background-color: #FFCCBC;");
                final int row = i, col = j;

                btn.setOnAction(e -> {
                    if (!gameOver && btn.getText().isEmpty()) {
                        btn.setText("X");
                        btn.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-background-color: #FFAB91;");
                        if (checkWinner("X")) {
                            status.setText("You Win! 😎");
                            gameOver = true;
                        } else if (!isBoardFull()) {
                            computerMove(status);
                        } else {
                            status.setText("It's a Draw! 😐");
                            gameOver = true;
                        }
                    }
                });

                buttons[i][j] = btn;
                grid.add(btn, j, i);
            }
        }

        VBox root = new VBox(20, status, grid);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: #FFE0B2;");
        Scene scene = new Scene(root, 400, 450);

        gameStage.setScene(scene);
        gameStage.show();
    }

    private static void computerMove(Label status) {
        List<Button> emptyButtons = new ArrayList<>();
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (buttons[i][j].getText().isEmpty()) {
                    emptyButtons.add(buttons[i][j]);
                }
            }
        }

        if (emptyButtons.isEmpty()) return;

        Random random = new Random();
        Button move = emptyButtons.get(random.nextInt(emptyButtons.size()));
        move.setText("O");
        move.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-background-color: #FFCDD2;");

        if (checkWinner("O")) {
            status.setText("Computer Wins! 🤖");
            gameOver = true;
        } else if (isBoardFull()) {
            status.setText("It's a Draw! 😐");
            gameOver = true;
        } else {
            status.setText("Your Turn (X)");
        }
    }

    private static boolean checkWinner(String symbol) {
        for (int i = 0; i < SIZE; i++) {
            if (buttons[i][0].getText().equals(symbol) && buttons[i][1].getText().equals(symbol) && buttons[i][2].getText().equals(symbol))
                return true;
            if (buttons[0][i].getText().equals(symbol) && buttons[1][i].getText().equals(symbol) && buttons[2][i].getText().equals(symbol))
                return true;
        }
        if (buttons[0][0].getText().equals(symbol) && buttons[1][1].getText().equals(symbol) && buttons[2][2].getText().equals(symbol))
            return true;
        if (buttons[0][2].getText().equals(symbol) && buttons[1][1].getText().equals(symbol) && buttons[2][0].getText().equals(symbol))
            return true;

        return false;
    }

    private static boolean isBoardFull() {
        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                if (buttons[i][j].getText().isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }
}
