package javafx.exam;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class App extends Application {

    Connection connection = null;
    PreparedStatement pst = null;
    ResultSet rest = null;

    private ObservableList<Products> data;

    TableView table;


    @Override
    public void start(Stage stage) throws IOException {

        Label detailsLabel = new Label("Product Details :");

        Label idLabel = new Label("ID :");
        TextField idField = new TextField();

        Label nameLabel = new Label("Name :");
        TextField nameField = new TextField();

        Label categoryLabel = new Label("Category :");
        TextField categoryField = new TextField();

        Label priceLabel = new Label("Price :");
        TextField priceField = new TextField();

        Label stockLabel = new Label("Stock :");
        TextField stockField = new TextField();

        HBox idhbox = new HBox(idLabel, idField);
        HBox namehbox = new HBox(nameLabel, nameField);
        HBox categoryhbox = new HBox(categoryLabel, categoryField);
        HBox pricehbox = new HBox(priceLabel, priceField);
        HBox stockhbox = new HBox(stockLabel, stockField);
        idhbox.getStyleClass().add("hbox");
        namehbox.getStyleClass().add("hbox");
        categoryhbox.getStyleClass().add("hbox");
        pricehbox.getStyleClass().add("hbox");
        stockhbox.getStyleClass().add("hbox");

        Button addBtn = new Button("Add Product");
        Button updateBtn = new Button("Update Price");
        Button deleteBtn = new Button("Delete Product");
        Button clearBtn = new Button("Clear");
        deleteBtn.getStyleClass().add("remove");

        FlowPane inputsPane = new FlowPane(idhbox, namehbox, categoryhbox, pricehbox, stockhbox);
        FlowPane buttonsPane = new FlowPane(addBtn, updateBtn, deleteBtn, clearBtn);
        inputsPane.setAlignment(Pos.CENTER_LEFT);
        inputsPane.getStyleClass().add("flow-pane");
        buttonsPane.getStyleClass().add("flow-pane");

        VBox productDetails = new VBox(detailsLabel, inputsPane, buttonsPane);
        productDetails.getStyleClass().add("container");


        Label productList = new Label("Products List :");

        table = new TableView();
        TableColumn<Products, Integer> idColumn = new TableColumn("ID");
        TableColumn<Products, String> nameColumn = new TableColumn("Name");
        TableColumn<Products, String> categoryColumn = new TableColumn("Category");
        TableColumn<Products, Double> priceColumn = new TableColumn("Price");
        TableColumn<Products, Integer> stockColumn = new TableColumn("Stock");

        idColumn.setCellValueFactory(new PropertyValueFactory("id"));
        nameColumn.setCellValueFactory(new PropertyValueFactory("name"));
        categoryColumn.setCellValueFactory(new PropertyValueFactory("category"));
        priceColumn.setCellValueFactory(new PropertyValueFactory("price"));
        stockColumn.setCellValueFactory(new PropertyValueFactory("stock"));

        table.getColumns().addAll(idColumn, nameColumn, categoryColumn, priceColumn, stockColumn);
        updateTable();

        VBox productListvbox = new VBox(productList, table);
        productListvbox.getStyleClass().add("container");


        Label totalProducts = new Label("Total Products :");

        Label title = new Label("Total Number of Products");
        Label totalNumber = new Label("Products");
        totalNumber.setId("total");

        Button calcTotal = new Button("Total Products");

        VBox totalProductvbox = new VBox(totalProducts, title, totalNumber, calcTotal);
        totalProductvbox.getStyleClass().add("container");


        // Buttons Actions =======

        addBtn.setOnAction((ev)->{

            connection = DBConnection.DBConnection();

            int idValue = Integer.parseInt(idField.getText());
            String nameValue = nameField.getText();
            String categoryValue = categoryField.getText();
            double priceValue = Double.parseDouble(priceField.getText());
            int stockValue = Integer.parseInt(stockField.getText());

            String insert = "Insert into Products (id, name, category, price, stock) values (?,?,?,?,?)";

            try {
                
                pst = connection.prepareStatement(insert);

                pst.setInt(1, idValue);
                pst.setString(2, nameValue);
                pst.setString(3, categoryValue);
                pst.setDouble(4, priceValue);
                pst.setInt(5, stockValue);

                if (pst.executeUpdate() == 1) {System.out.println("Inserting Successful");}
                else {System.out.println("Inserting Failed");}

                pst.close();
                connection.close();

            } catch (SQLException ex) {
                System.out.println(ex.toString());
            }

            updateTable();
        });


        updateBtn.setOnAction((ev)->{

            connection = DBConnection.DBConnection();

            int idValue = Integer.parseInt(idField.getText());
            double priceValue = Double.parseDouble(priceField.getText());

            String update = "Update Products set price = ? where id = ?";

            try {
                
                pst = connection.prepareStatement(update);

                pst.setDouble(1, priceValue);
                pst.setInt(2, idValue);

                if (pst.executeUpdate() == 1) {System.out.println("Updating Successful");}
                else {System.out.println("Updating Failed");}

                pst.close();
                connection.close();

            } catch (SQLException ex) {
                System.out.println(ex.toString());
            }

            updateTable();
        });

        deleteBtn.setOnAction((ev)->{

            connection = DBConnection.DBConnection();

            int idValue = Integer.parseInt(idField.getText());

            String delete = "Delete from Products where id = ?";

            try {
                
                pst = connection.prepareStatement(delete);
                pst.setInt(1, idValue);

                if (pst.executeUpdate() == 1) {System.out.println("Deleting Successful");}
                else {System.out.println("Deleting Failed");}

                pst.close();
                connection.close();

            } catch (SQLException ex) {
                System.out.println(ex.toString());
            }

            updateTable();
        });

        clearBtn.setOnAction(((ev)->{

            idField.clear();
            nameField.clear();
            categoryField.clear();
            priceField.clear();
            stockField.clear();
        }));


        calcTotal.setOnAction((ev)->{

            connection = DBConnection.DBConnection();

            String select = "Select * from Products";

            int count = 0;

            try {
                
                pst = connection.prepareStatement(select);

                rest = pst.executeQuery();


                while (rest.next()) {count++;}

                pst.close();
                connection.close();

            } catch (SQLException ex) {
                System.out.println(ex.toString());
            }

            totalNumber.setText(count + " Products");
            updateTable();
        });

        VBox root = new VBox(productDetails, productListvbox, totalProductvbox);
        root.setAlignment(Pos.CENTER);

        Scene scene = new Scene(root, 1280, 720);
        scene.getStylesheets().add("style.css");
        stage.setTitle("207-Store Inventory");
        stage.setScene(scene);
        stage.show();
    }

    public void updateTable() {

        data = FXCollections.observableArrayList();

        connection = DBConnection.DBConnection();

        String select = "Select * from Products";

        try {
            
            pst = connection.prepareStatement(select);

            rest = pst.executeQuery();

            while (rest.next()) {

                data.add(new Products(rest.getInt(1), rest.getString(2), rest.getString(3), rest.getDouble(4), rest.getInt(5)));

                table.setItems(data);
            }

            pst.close();
            connection.close();

        } catch (SQLException ex) {
            System.out.println(ex.toString());
        }
    }

    public static void main(String[] args) {
        launch();
    }

}