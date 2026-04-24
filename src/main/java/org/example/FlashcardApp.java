package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;

public class FlashcardApp extends Application {
    ArrayList<String[]> cards = new ArrayList<>();
    int index = 0;
    boolean showQuestion = true;
    Label cardLabel = new Label();
    Label indexLabel = new Label();
    @Override
    public void start(Stage stage) {
        loadCards();
        if (cards.isEmpty()) {
            Label error = new Label("No cards found!");
            Scene scene = new Scene(new VBox(error), 400, 200);
            stage.setScene(scene);
            stage.show();
            return;
        }
        updateCard();
        Button flip = new Button("Flip");
        Button next = new Button("Next");
        Button prev = new Button("Previous");
        flip.setOnAction(e -> {
            showQuestion = !showQuestion;
            updateCard();
        });
        next.setOnAction(e -> {
            index = (index + 1) % cards.size();
            showQuestion = true;
            updateCard();
        });
        prev.setOnAction(e -> {
            index = (index - 1 + cards.size()) % cards.size();
            showQuestion = true;
            updateCard();
        });
        VBox root = new VBox(15, indexLabel, cardLabel, flip, next, prev);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 480, 300);
        stage.setTitle("Flashcard App");
        stage.setScene(scene);
        stage.show();
    }
    void loadCards() {
        try {
            BufferedReader br = new BufferedReader(new FileReader("cards.txt"));
            String line;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split("\\|");
                cards.add(parts);
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    void updateCard() {
        String[] card = cards.get(index);
        if (showQuestion) {
            cardLabel.setText(card[0]);
            cardLabel.setStyle("-fx-background-color: lightblue; -fx-font-size: 20;");
        } else {
            cardLabel.setText(card[1]);
            cardLabel.setStyle("-fx-background-color: lightgreen; -fx-font-size: 20;");
        }
        indexLabel.setText("Card " + (index + 1) + " / " + cards.size());
    }
    public static void main(String[] args) {

        launch();
    }
}
