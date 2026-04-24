package org.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.Insets;

import java.io.*;
import java.util.*;

public class ContactBook extends Application {
    Stage stage;
    ListView<String> listView = new ListView<>();
    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        showMainScene();
    }
    void showMainScene() {
        loadContacts();
        Button addBtn = new Button("Add New");
        Button deleteBtn = new Button("Delete Selected");
        Button refreshBtn = new Button("Refresh");
        addBtn.setOnAction(e -> showAddScene());
        deleteBtn.setOnAction(e -> {
            String selected = listView.getSelectionModel().getSelectedItem();
            if (selected == null) return;
            try {
                List<String> lines = new ArrayList<>();
                BufferedReader br = new BufferedReader(new FileReader("contacts.txt"));
                String line;
                while ((line = br.readLine()) != null) {
                    String formatted = formatLine(line);
                    if (!formatted.equals(selected)) {
                        lines.add(line);
                    }
                }
                br.close();

                BufferedWriter bw = new BufferedWriter(new FileWriter("contacts.txt"));
                for (String l : lines) {
                    bw.write(l);
                    bw.newLine();
                }
                bw.close();

                loadContacts();
            } catch (Exception ex) {
            }
        });
        refreshBtn.setOnAction(e -> loadContacts());
        VBox root = new VBox(10, listView, addBtn, deleteBtn, refreshBtn);
        root.setPadding(new Insets(20));
        Scene scene = new Scene(root, 480, 380);
        stage.setScene(scene);
        stage.setTitle("Contact Book");
        stage.show();
    }

    void showAddScene() {
        TextField nameField = new TextField();
        TextField phoneField = new TextField();
        TextField emailField = new TextField();
        Label status = new Label();
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.add(new Label("Name:"), 0, 0);
        grid.add(nameField, 1, 0);
        grid.add(new Label("Phone:"), 0, 1);
        grid.add(phoneField, 1, 1);
        grid.add(new Label("Email:"), 0, 2);
        grid.add(emailField, 1, 2);

        Button saveBtn = new Button("Save");
        Button cancelBtn = new Button("Cancel");
        saveBtn.setOnAction(e -> {
            String name = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            String email = emailField.getText().trim();
            if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
                status.setText("Fill all fields");
                return;
            }
            try {
                BufferedWriter bw = new BufferedWriter(new FileWriter("contacts.txt", true));
                bw.write(name + "|" + phone + "|" + email);
                bw.newLine();
                bw.close();
                showMainScene();
            } catch (Exception ex) {
                status.setText("Error");
            }
        });
        cancelBtn.setOnAction(e -> showMainScene());
        VBox root = new VBox(10, grid, saveBtn, cancelBtn, status);
        root.setPadding(new Insets(20));
        Scene scene = new Scene(root, 480, 380);
        stage.setScene(scene);
    }

    void loadContacts() {
        listView.getItems().clear();
        try {
            BufferedReader br = new BufferedReader(new FileReader("contacts.txt"));
            String line;
            while ((line = br.readLine()) != null) {
                listView.getItems().add(formatLine(line));
            }
            br.close();
        } catch (Exception ex) {
        }
    }
    String formatLine(String line) {
        String[] p = line.split("\\|");
        return p[0] + " --- " + p[1] + "@" + p[2];
    }
    public static void main(String[] args) {
        launch();
    }
}
