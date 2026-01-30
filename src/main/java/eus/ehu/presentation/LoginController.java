package eus.ehu.presentation;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {
    @FXML
    private Button myButton;

    @FXML
    private Label messageLabel;

    @FXML
    private TextField username;

    @FXML
    private PasswordField password;

    @FXML
    private void handleButtonClick() {

        messageLabel.getStyleClass().removeAll("lbl-success", "lbl-danger");
        
        String user = username.getText();
        String passwd = password.getText();

        if(user.equals("admin") && passwd.equals("123456")){
            messageLabel.setText("Correct!");
            messageLabel.setVisible(true);
            messageLabel.getStyleClass().add("lbl-success");

        }else{
            messageLabel.setText("Try again!");
            messageLabel.setVisible(true);
            messageLabel.getStyleClass().add("lbl-danger");
        }
    }
}

