package UI;

import javafx.fxml.FXML;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class MainUIController {

    @FXML
    private TextArea inputText;

    @FXML
    private TextField regexField;

    @FXML
    private TextField replaceField;

    @FXML
    private TextArea outputText;

    @FXML
    private void handleApplyRegex() {
        try {
            String text = inputText.getText();
            String pattern = regexField.getText();
            String replacement = replaceField.getText();
            String result = text.replaceAll(pattern, replacement);
            outputText.setText(result);
        } catch (Exception e) {
            outputText.setText("Error: " + e.getMessage());
        }
    }
}