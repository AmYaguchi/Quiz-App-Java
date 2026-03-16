package com.quizapp;

import java.sql.Connection;

import com.quizapp.database.DatabaseManager;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        Label label = new Label("Quiz App Started");

        Scene scene = new Scene(new StackPane(label), 400, 200);

        stage.setTitle("Quiz App");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {

        try {
            Connection conn = DatabaseManager.getConnection();
            System.out.println("Database connected!");
            conn.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        launch(args);
    }
}