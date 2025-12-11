package controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import model.Customer;

import java.util.ArrayList;

public class SampleController {
    public TextField txtID;
    public TextField txtUsername;
    public TextField txtAddress;
    public TextField txtSalary;
    public TextField txtEmail;

    public TableView tblCustomerList;
    public TableColumn colID;
    public TableColumn colUsername;
    public TableColumn colAddress;
    public TableColumn colSalary;
    public TableColumn colEmail;

    ArrayList<Customer> customerArrayList = new ArrayList<>();

    public void btnClickMeOnAction(ActionEvent actionEvent) {
        String id = txtID.getText();
        String username = txtUsername.getText();
        String address = txtAddress.getText();
        double salary = Double.parseDouble(txtSalary.getText());
        String email = txtEmail.getText();

        Customer customer = new Customer(username, email, address, salary, id);
        customerArrayList.add(customer);

        System.out.println(customerArrayList);
        loadTable();
    }

    private void loadTable() {
        colID.setCellValueFactory(new PropertyValueFactory<>("id"));
        colUsername.setCellValueFactory(new PropertyValueFactory<>("username"));
        colAddress.setCellValueFactory(new PropertyValueFactory<>("address"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("salary"));
        colEmail.setCellValueFactory(new PropertyValueFactory<>("email"));
        tblCustomerList.setItems(FXCollections.observableList(customerArrayList));
    }

    public void btnReloadOnAction(ActionEvent actionEvent) {
        loadTable();
    }
}
