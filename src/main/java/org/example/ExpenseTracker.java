package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.*;

public class ExpenseTracker extends Application {
    public void start(Stage stage) {
        TextField tfCategory = new TextField();
        TextField tfAmount = new TextField();
        TextField tfNote = new TextField();

        Button btnAdd = new Button("Add Expense");
        Button btnShow = new Button("Show Summary");
        Button btnClear = new Button("Clear Fields");

        Label lblStatus = new Label();

        TextArea textArea = new TextArea();
        textArea.setEditable(false);

        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(12);

        grid.add(new Label("Category:"), 0, 0);
        grid.add(tfCategory, 1, 0);
        grid.add(new Label("Amount:"), 0, 1);
        grid.add(tfAmount, 1, 1);
        grid.add(new Label("Note:"), 0, 2);
        grid.add(tfNote, 1, 2);

        btnAdd.setOnAction(e -> {
            String category = tfCategory.getText().trim();
            String amountText = tfAmount.getText().trim();
            String note = tfNote.getText().trim();

            if (category.isEmpty() || amountText.isEmpty()) {
                lblStatus.setText("Error: Fill required fields");
                return;
            }

            try {
                double amount = Double.parseDouble(amountText);
                BufferedWriter bw = new BufferedWriter(new FileWriter("expenses.txt", true));
                bw.write(category + "|" + amount + "|" + note);
                bw.newLine();
                bw.close();

                lblStatus.setText("Saved!");
            } catch (Exception ex) {
                lblStatus.setText("Invalid amount!");
            }
        });
        btnShow.setOnAction(e -> {
            textArea.clear();
            double total = 0;
            try {
                BufferedReader br = new BufferedReader(new FileReader("expenses.txt"));
                String line;
                while ((line = br.readLine()) != null) {
                    String[] parts = line.split("\\|");
                    String cat = parts[0];
                    double amt = Double.parseDouble(parts[1]);
                    String note = parts[2];
                    total += amt;
                    textArea.appendText(cat + " --- $" + amt + " (" + note + ")\n");
                }
                textArea.appendText("Total: $" + total);
                br.close();
            } catch (Exception ex) {
                lblStatus.setText("Error reading file");
            }
        });
        btnClear.setOnAction(e -> {
            tfCategory.clear();
            tfAmount.clear();
            tfNote.clear();
            lblStatus.setText("");
        });

        VBox root = new VBox(12, grid, btnAdd, btnShow, btnClear, lblStatus, textArea);

        Scene scene = new Scene(root, 460, 420);
        stage.setTitle("Expense Tracker");
        stage.setScene(scene);
        stage.show();
    }
    public static void main(String[] args) {
        launch();
    }
}