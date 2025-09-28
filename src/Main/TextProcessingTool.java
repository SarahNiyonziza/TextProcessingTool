package Main;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import Regex.RegexProcessor;

public class TextProcessingTool extends Application {

    @Override
    public void start(Stage stage) {
        TextArea inputText = new TextArea();
        TextField regexField = new TextField();
        TextField replaceField = new TextField();
        TextArea outputText = new TextArea();

        Button searchBtn = new Button("Search");
        Button replaceBtn = new Button("Replace");

        RegexProcessor RegexProcessor = null;
        searchBtn.setOnAction(e -> {
            String result = RegexProcessor.findMatches(inputText.getText(), regexField.getText());
            outputText.setText(result);
        });

        replaceBtn.setOnAction(e -> {
            String result = RegexProcessor.replaceText(inputText.getText(), regexField.getText(), replaceField.getText());
            outputText.setText(result);
        });

        VBox layout = new VBox(10, new Label("Input Text:"), inputText,
                new Label("Regex:"), regexField,
                new Label("Replacement:"), replaceField,
                new HBox(10, searchBtn, replaceBtn),
                new Label("Output:"), outputText);

        Scene scene = new Scene(layout, 600, 500);
        stage.setTitle("Text Processing Tool");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}