package com.example.lec;

import javafx.scene.Node;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;


import java.io.IOException;

public class HelloController {

    @FXML
    private Button BTlogin;

    @FXML
    private Button BTregister;

    @FXML
    private Label LBlogin;

    @FXML
    private Label LBpassword;

    @FXML
    private Label LBusername;

    @FXML
    private RadioButton RDcustomer;

    @FXML
    private RadioButton RDstuff;

    @FXML
    private PasswordField TXpassword;

    @FXML
    private TextField TXusername;

    @FXML
    private Pane background;

    @FXML
    private ImageView logo;

    @FXML
    void ButtonRegisterPage(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("register.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void buttonLogin(ActionEvent event) throws IOException {
        String username = TXusername.getText();
        String password = TXpassword.getText();

        String position = RDcustomer.isSelected() ? "Customer" : RDstuff.isSelected() ? "Staff" : "";

        if (username.isEmpty() || password.isEmpty() || position.isEmpty()) {
            LBlogin.setText("Please fill all fields and select a position");
            return;
        }

        database Database = null;
        boolean success = Database.checkLogin(username, password, position);

        if (success) {
            LBlogin.setText("You have successfully logged in.!");

            Parent root = FXMLLoader.load(getClass().getResource("dashboard.fxml"));
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();

        } else {
            LBlogin.setText("Not match username, password, or position");
        }
    }

    @FXML
    void buttonSelectPosition(ActionEvent event) {

    }

}
