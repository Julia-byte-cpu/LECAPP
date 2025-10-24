package com.example.lec;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class Register {

    @FXML
    private Button BTlogin;

    @FXML
    private Button BTregister;

    @FXML
    private RadioButton RBcustomer;

    @FXML
    private RadioButton RBfemale;

    @FXML
    private RadioButton RBmale;

    @FXML
    private RadioButton RBstaff;

    @FXML
    private TextField TXaddress;

    @FXML
    private TextField TXidnumber;

    @FXML
    private TextField TXmeter;

    @FXML
    private PasswordField TXpassword;

    @FXML
    private TextField TXusername;

    @FXML
    void address(ActionEvent event) {

    }

    @FXML
    void buttonloginpage(ActionEvent event) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("hello-view.fxml"));
            Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void buttonregister(ActionEvent event) {
        String username = TXusername.getText();
        String password = TXpassword.getText();
        String address = TXaddress.getText();
        String idNumber = TXidnumber.getText();
        String meterNumber = TXmeter.getText();

        String gender = RBmale.isSelected() ? "Male" : RBfemale.isSelected() ? "Female" : "";

        String position = RBcustomer.isSelected() ? "Customer" : RBstaff.isSelected() ? "Staff" : "";

        database Database = null;
        boolean success = Database.registerUser(username, password, gender, position, address, idNumber, meterNumber);

        if (success) {
            System.out.println("You have successfully registerd!");
            buttonloginpage(event);
        } else {
            System.out.println("Registration failed. Please try again.");
        }
    }

    @FXML
    void idnumber(ActionEvent event) {

    }

    @FXML
    void meternumber(ActionEvent event) {

    }

    @FXML
    void password(ActionEvent event) {

    }

    @FXML
    void selectgender(ActionEvent event) {

    }

    @FXML
    void selectposition(ActionEvent event) {

    }

    @FXML
    void username(ActionEvent event) {

    }

}
