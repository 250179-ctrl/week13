package org.example;

import javafx.application.Application;
import javafx.animation.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.util.Duration;

public class CountdownTimer extends Application {
    int remainingSeconds = 0;
    Timeline timeline;
    @Override
    public void start(Stage stage) {
        TextField input = new TextField();
        input.setPromptText("Enter minutes");
        Label timeLabel = new Label("00:00");
        timeLabel.setStyle("-fx-font-size: 52px; -fx-font-weight: bold;");
        Label status = new Label();
        Button startBtn = new Button("Start");
        Button pauseBtn = new Button("Pause / Resume");
        Button resetBtn = new Button("Reset");
        timeline = new Timeline(
                new KeyFrame(Duration.seconds(1), e -> {
                    if (remainingSeconds > 0) {
                        remainingSeconds--;
                        int min = remainingSeconds / 60;
                        int sec = remainingSeconds % 60;
                        timeLabel.setText(String.format("%02d:%02d", min, sec));
                    } else {
                        timeline.stop();
                        timeLabel.setStyle("-fx-text-fill: red; -fx-font-size: 52px;");
                        FadeTransition ft = new FadeTransition(Duration.seconds(0.5), timeLabel);
                        ft.setFromValue(1.0);
                        ft.setToValue(0.1);
                        ft.setCycleCount(Animation.INDEFINITE);
                        ft.setAutoReverse(true);
                        ft.play();
                    }

                })
        );
        timeline.setCycleCount(Animation.INDEFINITE);
        startBtn.setOnAction(e -> {
            String val = input.getText().trim();
            try {
                int minutes = Integer.parseInt(val);

                if (minutes <= 0) {
                    status.setText("Enter pasitive number");
                    return;
                }
                remainingSeconds = minutes * 60;
                int min = remainingSeconds / 60;
                int sec = remainingSeconds % 60;
                timeLabel.setText(String.format("%02d:%02d", min, sec));
                timeLabel.setStyle("-fx-text-fill: black; -fx-font-size: 52px;");
                timeline.play();
                status.setText("");
            } catch (Exception ex) {
                status.setText("invalid input");
            }
        });
        pauseBtn.setOnAction(e -> {
            if (timeline.getStatus() == Animation.Status.RUNNING) {
                timeline.pause();
            } else {
                timeline.play();
            }
        });
        resetBtn.setOnAction(e -> {
            timeline.stop();
            remainingSeconds = 0;
            timeLabel.setText("00:00");
            timeLabel.setStyle("-fx-text-fill: black; -fx-font-size: 52px;");
        });
        VBox root = new VBox(16, input, timeLabel, startBtn, pauseBtn, resetBtn, status);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(30));
        Scene scene = new Scene(root, 340, 260);
        stage.setTitle("Countdown Timer");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}
