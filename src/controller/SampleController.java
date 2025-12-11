package controller;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import model.Customer;

public class SampleController {
    public TextField txtID;
    public TextField txtUsername;
    public TextField txtAddress;
    public TextField txtSalary;
    public TextField txtEmail;

    public void btnClickMeOnAction(ActionEvent actionEvent) {
        System.out.println(txtID.getText());
        System.out.println(txtUsername.getText());
        System.out.println(txtAddress.getText());
        System.out.println(txtSalary.getText());
        System.out.println(txtEmail.getText());

        int id = Integer.parseInt(txtID.getText());
        String username = txtUsername.getText();
        String address = txtAddress.getText();
        double salary = Double.parseDouble(txtSalary.getText());
        String email = txtEmail.getText();

        Customer customer = new Customer(username, email, address, salary, id);
        System.out.println(customer);
    }

}
