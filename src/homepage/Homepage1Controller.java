package homepage;
 
import com.mysql.cj.xdevapi.Statement;
import static homepage.date.cID;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;
import loginpage.login_db;
import org.controlsfx.control.Notifications;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import net.sf.jasperreports.engine.JRException;
import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import net.sf.jasperreports.view.JasperViewer;

public class Homepage1Controller implements Initializable {

    @FXML
    private AnchorPane Home_panel;
    @FXML
    private AnchorPane Hero_panel;
    @FXML
    private Button homebtn;
    @FXML
    private Button herobtn;
    @FXML
    private Button homebtn12;
    @FXML
    private Button homebtn11;
    @FXML
    private Button homebtn111;
    @FXML
    private Button homebtn121;
    @FXML
    public Button hunkbtn1;
    @FXML
    private Button bajajbtn;
    @FXML
    private AnchorPane Bajaj_panel;
    @FXML
    private Button homebtn1111;
    @FXML
    private Button hondabtn;
    @FXML
    private AnchorPane honda_panel;
    @FXML
    private Button inventorybtn;
    @FXML
    private Button suzukibtn;
    @FXML
    private AnchorPane suzuki_Panel;
    @FXML
    private AnchorPane Inventory;
    @FXML
    private TableView<sparepartdata> inventory_tableview;
    @FXML
    private TableColumn<sparepartdata, String> col_id;
    @FXML
    private TableColumn<sparepartdata, String> col_BikeCompany;
    @FXML
    private TableColumn<sparepartdata, String> col_BikeName;
    @FXML
    private TableColumn<sparepartdata, String> col_SparePartName;
    @FXML
    private TableColumn<sparepartdata, String> col_Stock;
    @FXML
    private TableColumn<sparepartdata, String> col_Price;
    @FXML
    private TableColumn<sparepartdata, String> col_Status;
    @FXML
    private TableColumn<sparepartdata, String> col_Date;
    @FXML
    private ImageView Inv_ImageView;
    @FXML
    private Button importbtn;
    @FXML
    private Button Inventory_addbtn;
    @FXML
    private Button Inventory_updatebtn;
    @FXML
    private Button Inventory_clearbtn;
    @FXML
    private Button Inventory_deletebtn;

    private Connection connect;
    private PreparedStatement prepare;
    private Statement statement;
    private ResultSet result;
    @FXML
    private Button hunkbtn111;
    @FXML
    private Button homebtn11111;
    @FXML
    private Button hunkbtn112;
    @FXML
    private Button homebtn11112;
    @FXML
    private TextField Inventory_id;
    @FXML
    private TextField Inventory_spare;
    @FXML
    private TextField Inventory_stock;
    @FXML
    private TextField Inventory_price;
    @FXML
    private AnchorPane mainForm;

    private Image image;
    @FXML
    private ComboBox<String> choose_status;
    @FXML
    private AnchorPane upperbar;
    @FXML
    private AnchorPane splender;
    @FXML
    private Button back1;
    @FXML
    private GridPane menu_gridpanel;
    @FXML
    private TableView<sparepartdata> menu_tableview;
    @FXML
    private TableColumn<sparepartdata, String> menu_col_productname;
    @FXML
    private TableColumn<sparepartdata, String> menu_col_quantity;
    @FXML
    private TableColumn<sparepartdata, String> menu_col_price;
    @FXML
    private Label menu_total;
    @FXML
    private Label menu_change;
    @FXML
    private TextField menu_amount;
    @FXML
    private Button menu_paybtn;
    @FXML
    private Button menu_removebtn;
    @FXML
    private Button menu_receiptbtn;

    private ObservableList<sparepartdata> cardListData = FXCollections.observableArrayList();
    private Alert alert;
    @FXML
    private TableView<customerData> customers_tableView;
    @FXML
    private TableColumn<customerData, String> customers_col_id;
    @FXML
    private TableColumn<customerData, String> customers_col_total;
    @FXML
    private TableColumn<customerData, String> customers_col_date;
    @FXML
    private TableColumn<customerData, String> customers_col_cashier;
    @FXML
    private AnchorPane customers_form;
    @FXML
    private Label dashboard_NC;
    @FXML
    private Label dashboard_TI;
    @FXML
    private Label dashboard_TotalI;
    @FXML
    private Label dashboard_NSP;
    @FXML
    private AreaChart<sparepartdata, String> dashboard_incomeChart;
    @FXML
    private BarChart<sparepartdata, String> dashboard_CustomerChart;
    @FXML
    private Button comform;
    @FXML
    private AnchorPane listpanel;
    @FXML
    private TableView<sparepartdata> list_view;
    @FXML
    private TableColumn<?, ?> spare_name;
    @FXML
    private TableColumn<?, ?> list_price;
    @FXML
    private Label totalpr;
    @FXML
    private Label customerid;
    @FXML
    private Button okbtn;

    public void dashboardDisplayNC() {
        String sql = "SELECT COUNT(id) AS count FROM receipt";
        Connection connect = null;
        PreparedStatement prepare = null;
        ResultSet result = null;

        try {
            connect = login_db.connectdb(); // Establish connection
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery(); // Assign the result set

            int nc = 0;
            if (result.next()) {
                nc = result.getInt("count"); // Fetch the count correctly
            }

            dashboard_NC.setText(String.valueOf(nc));

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close resources to prevent memory leaks
            try {
                if (result != null) {
                    result.close();
                }
                if (prepare != null) {
                    prepare.close();
                }
                if (connect != null) {
                    connect.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void dashboardDisplayTI() {
        Date date = new Date();
        java.sql.Date sqlDate = new java.sql.Date(date.getTime());

        String sql = "SELECT SUM(total) AS totalSum FROM receipt WHERE date = ?";

        Connection connect = null;
        PreparedStatement prepare = null;
        ResultSet result = null;

        try {
            connect = login_db.connectdb(); // Establish connection
            prepare = connect.prepareStatement(sql);
            prepare.setDate(1, sqlDate); // Use parameterized query to prevent SQL injection
            result = prepare.executeQuery(); // Execute query

            int ti = 0;
            if (result.next()) {
                ti = result.getInt("totalSum"); // Use alias for SUM(total)
            }

            dashboard_TI.setText("Rs: " + ti);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close resources to prevent memory leaks
            try {
                if (result != null) {
                    result.close();
                }
                if (prepare != null) {
                    prepare.close();
                }
                if (connect != null) {
                    connect.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void dashboardTotal() {
        String sql = "SELECT SUM(total) AS totalSum FROM receipt";

        Connection connect = null;
        PreparedStatement prepare = null;
        ResultSet result = null;

        try {
            connect = login_db.connectdb(); // Establish connection
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery(); // Execute query

            double ti = 0.0;
            if (result.next()) {
                ti = result.getDouble("totalSum"); // Fetch SUM(total) as a double
            }

            dashboard_TotalI.setText("Rs: " + ti);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close resources to prevent memory leaks
            try {
                if (result != null) {
                    result.close();
                }
                if (prepare != null) {
                    prepare.close();
                }
                if (connect != null) {
                    connect.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void dashboardNSP() {

        String sql = "SELECT COUNT(quantity) AS quantityCount FROM customer";

        Connection connect = null;
        PreparedStatement prepare = null;
        ResultSet result = null;

        try {
            connect = login_db.connectdb(); // Establish connection
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery(); // Execute query

            int q = 0; // Use int instead of double
            if (result.next()) {
                q = result.getInt("quantityCount"); // Fetch the count correctly
            }

            dashboard_NSP.setText(String.valueOf(q));

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // Close resources to prevent memory leaks
            try {
                if (result != null) {
                    result.close();
                }
                if (prepare != null) {
                    prepare.close();
                }
                if (connect != null) {
                    connect.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void dashboardIncomeChart() {
        dashboard_incomeChart.getData().clear();

        String sql = "SELECT date, SUM(total) AS totalSum FROM receipt GROUP BY date ORDER BY date ASC";

        Connection connect = null;
        PreparedStatement prepare = null;
        ResultSet result = null;
        XYChart.Series<String, Number> chart = new XYChart.Series<>();

        try {
            connect = login_db.connectdb();
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            while (result.next()) {

                chart.getData().add(new XYChart.Data<>(result.getString(1), result.getFloat(2)));
            }

            // Explicit cast to match expected type
            dashboard_incomeChart.getData().add((XYChart.Series) chart);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (result != null) {
                    result.close();
                }
                if (prepare != null) {
                    prepare.close();
                }
                if (connect != null) {
                    connect.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public void dashboardCustomerChart() {
        dashboard_CustomerChart.getData().clear();

        String sql = "SELECT date, COUNT(id) AS totalSum FROM receipt GROUP BY date ORDER BY date ASC";

        Connection connect = null;
        PreparedStatement prepare = null;
        ResultSet result = null;
        XYChart.Series<String, Number> chart = new XYChart.Series<>();

        try {
            connect = login_db.connectdb();
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            while (result.next()) {

                chart.getData().add(new XYChart.Data<>(result.getString(1), result.getInt(2)));
            }

            // Explicit cast to match expected type
            dashboard_CustomerChart.getData().add((XYChart.Series) chart);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                if (result != null) {
                    result.close();
                }
                if (prepare != null) {
                    prepare.close();
                }
                if (connect != null) {
                    connect.close();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @FXML
    public void Inventory_addbtn() throws SQLException {
        if (Inventory_id.getText().isEmpty()
                || choose_comp.getSelectionModel().getSelectedItem() == null
                || choose_bike.getSelectionModel().getSelectedItem() == null
                || Inventory_spare.getText().isEmpty()
                || Inventory_stock.getText().isEmpty()
                || Inventory_price.getText().isEmpty()
                || date.path == null) {
            Notifications.create().darkStyle().title("Error massage").text("Please fill all fields").position(Pos.CENTER).show();
        } else {
            String prodId = Inventory_id.getText();  // "prod-001"
            String numberPart = prodId.replaceAll("[^0-9]", "");  // Extract numeric part, "001"

            if (!numberPart.isEmpty()) {
                int numericPart = Integer.parseInt(numberPart);  // Parse the numeric part
                int newNumber = numericPart + 1;  // Increment the numeric part by 1
                String newProdId = "prod-" + String.format("%03d", newNumber);
                String checkid = "SELECT * FROM spareparts WHERE prod_id=? ";
                String checkcomp = "SELECT * FROM spareparts WHERE comp_name=? ";

                connect = login_db.connectdb();

                try {

                    prepare = connect.prepareStatement(checkid);
                    prepare.setString(1, newProdId);
                    result = prepare.executeQuery();

                    if (result.next()) {
                        Notifications.create().darkStyle().title("Error massage").text("is already taken").show();
                    } else {
                        String insertdata = "INSERT INTO spareparts "
                                + "(prod_id,comp_name,bike_name,sparepart_name,stock,price,status,image,date) " + "VALUES(?,?,?,?,?,?,?,?,?)";

                        prepare = connect.prepareStatement(insertdata);
                        prepare.setString(1, Inventory_id.getText());
                        prepare.setString(2, (String) choose_comp.getSelectionModel().getSelectedItem());
                        prepare.setString(3, (String) choose_bike.getSelectionModel().getSelectedItem());
                        prepare.setString(4, Inventory_spare.getText());
                        prepare.setString(5, Inventory_stock.getText());
                        prepare.setString(6, Inventory_price.getText());
                        prepare.setString(7, (String) choose_status.getSelectionModel().getSelectedItem());
                        String path = date.path;
                        path = path.replace("\\", "\\\\");
                        prepare.setString(8, path);

                        //to get current date
                        Date date = new Date();
                        java.sql.Date sqlDate = new java.sql.Date(date.getTime());

                        prepare.setString(9, String.valueOf(sqlDate));

                        prepare.executeUpdate();
                        Notifications.create().darkStyle().title("Error massage").text("Successfully added").show();

                        inventoryshowdata();
                        inventryclearbtn();

                        menuDisplayCard();

                    }
                } catch (Exception e) {
                    e.printStackTrace();

                }

            }

        }
    }

    @FXML
    public void inventryDeletebtn() {
        if (date.id == 0) {
            Notifications.create().darkStyle().title("Error massage").text("Please fill all fields").position(Pos.CENTER).show();
        } else {
            alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Are you sure you want to DELETE Product ID :" + Inventory_id.getText());
            Optional<ButtonType> option = alert.showAndWait();

            if (option.get().equals(ButtonType.OK)) {
                String deleteData = "DELETE FROM spareparts WHERE id=" + date.id;
                connect = login_db.connectdb();
                try {
                    prepare = connect.prepareStatement(deleteData);
                    prepare.executeUpdate();
                    Notifications.create().darkStyle().title("Error massage").text("Data Deleted!").show();

                    inventoryshowdata();
                    inventryclearbtn();

                    menuDisplayCard();

                } catch (Exception e) {
                    e.printStackTrace();
                }

            } else {

                Notifications.create().darkStyle().title("Error massage").text("Cancelled").show();
            }

        }

    }

    @FXML
    public void inventryclearbtn() {
        Inventory_id.setText("");
        choose_comp.getSelectionModel().clearSelection();
        choose_bike.getSelectionModel().clearSelection();
        Inventory_spare.setText("");
        Inventory_stock.setText("");
        Inventory_price.setText("");
        choose_status.getSelectionModel().clearSelection();
        date.path = "";
        date.id = 0;
        Inv_ImageView.setImage(null);

    }

    @FXML
    public void inventoryUpdatebtn() {
        if (Inventory_id.getText().isEmpty()
                || choose_comp.getSelectionModel().getSelectedItem() == null
                || choose_bike.getSelectionModel().getSelectedItem() == null
                || Inventory_spare.getText().isEmpty()
                || Inventory_stock.getText().isEmpty()
                || Inventory_price.getText().isEmpty()
                || choose_status.getSelectionModel().getSelectedItem() == null
                || date.path == null || date.id == 0) {
            Notifications.create().darkStyle().title("Error massage").text("Please fill all fields").position(Pos.CENTER).show();
        } else {

            String updateData = "UPDATE spareparts SET "
                    + "prod_id='" + Inventory_id.getText() + "',comp_name='" + choose_comp.getSelectionModel().getSelectedItem() + "',bike_name= '"
                    + choose_bike.getSelectionModel().getSelectedItem() + "',sparepart_name='" + Inventory_spare.getText() + "',stock='" + Inventory_stock.getText()
                    + "',price='" + Inventory_price.getText() + "',status='" + choose_status.getSelectionModel().getSelectedItem()
                    + "',image ='" + date.path + "',date='" + date.date1 + "'WHERE id=" + date.id;

            connect = login_db.connectdb();

            try {

                Notifications.create().darkStyle().title("Error massage").text("Data Update!").show();
                prepare = connect.prepareStatement(updateData);
                prepare.executeUpdate();

                inventoryshowdata();
                inventryclearbtn();

                menuDisplayCard();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    //let  make behavior of import bin first.
    @FXML
    public void inventryImportbtn() {

        FileChooser openFile = new FileChooser();
        openFile.getExtensionFilters().add(new ExtensionFilter("open Image File", "*png", "*jpg"));

        File file = openFile.showOpenDialog(mainForm.getScene().getWindow());

        if (file != null) {
            date.path = file.getAbsolutePath();
            image = new Image(file.toURI().toString(), 110, 100, false, true);

            Inv_ImageView.setImage(image);

        }

    }

    // merge all datas.
    public ObservableList<sparepartdata> inventoryDataList() {
        ObservableList<sparepartdata> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM spareparts";
        Connection connect = null;
        PreparedStatement prepare = null;
        ResultSet result = null;

        try {
            connect = login_db.connectdb();
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            while (result.next()) {
                sparepartdata sparedata = new sparepartdata(
                        result.getInt("id"),
                        result.getString("prod_id"),
                        result.getString("comp_name"),
                        result.getString("bike_name"),
                        result.getString("sparepart_name"),
                        result.getInt("stock"),
                        result.getDouble("price"),
                        result.getString("status"),
                        result.getString("image"),
                        result.getDate("date")
                );
                listData.add(sparedata);
                System.out.println(sparedata.getComp_name());
                System.out.println(sparedata.getBike_name());
            }
        } catch (SQLException e) {
            e.printStackTrace(); // or use a logging framework
        } finally {
            try {
                if (result != null) {
                    result.close();
                }
                if (prepare != null) {
                    prepare.close();
                }
                if (connect != null) {
                    connect.close();
                }
            } catch (SQLException ex) {
                ex.printStackTrace();
            }
        }
        return listData;
    }

    private ObservableList<sparepartdata> inventorylistdata;

// Method to show the data in table
    public void inventoryshowdata() {
        inventorylistdata = inventoryDataList();

        col_id.setCellValueFactory(new PropertyValueFactory<>("prod_id"));
        col_BikeCompany.setCellValueFactory(new PropertyValueFactory<>("comp_name"));
        col_BikeName.setCellValueFactory(new PropertyValueFactory<>("bike_name"));
        col_SparePartName.setCellValueFactory(new PropertyValueFactory<>("sparepart_name"));
        col_Stock.setCellValueFactory(new PropertyValueFactory<>("stock"));
        col_Price.setCellValueFactory(new PropertyValueFactory<>("price"));
        col_Status.setCellValueFactory(new PropertyValueFactory<>("status"));
        col_Date.setCellValueFactory(new PropertyValueFactory<>("date"));

        System.out.println("Inventory Data Size: " + inventorylistdata.size());

        inventory_tableview.setItems(inventorylistdata);
    }

    @FXML
    public void inventorySelectData() {

        sparepartdata proddata = inventory_tableview.getSelectionModel().getSelectedItem();
        int num = inventory_tableview.getSelectionModel().getSelectedIndex();

        if ((num - 1) < -1) {
            return;
        }

        Inventory_id.setText(proddata.getProd_id());
        Inventory_spare.setText(proddata.getSparepart_name());
        Inventory_stock.setText(String.valueOf(proddata.getStock()));
        Inventory_price.setText(String.valueOf(proddata.getPrice()));

        date.path = proddata.getImage();

        String path = "file:" + proddata.getImage();
        date.date1 = String.valueOf(proddata.getDate());
        date.id = proddata.getid();

        image = new Image(path, 110, 100, false, true);
        Inv_ImageView.setImage(image);

//          choose_comp.setText(String.valueOf(proddata.getComp_name()));
//          choose_bike.setText(String.valueOf(proddata.getComp_name()));
    }

    public ObservableList<sparepartdata> menuGetData() {

        String sql = "SELECT * FROM spareparts";

        ObservableList<sparepartdata> listData = FXCollections.observableArrayList();
        connect = login_db.connectdb();

        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            sparepartdata prod;

            while (result.next()) {
                prod = new sparepartdata(result.getInt("id"),
                        result.getString("prod_id"),
                        result.getString("sparepart_name"),
                        result.getInt("stock"),
                        result.getDouble("price"),
                        result.getString("image"), result.getDate("date"));
                cardListData.add(prod);

            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return cardListData;
    }

//         public void menuDisplayCard() {
//   
//        cardListData.clear();
//        cardListData.addAll(menuGetData());
//        
//        int row =0;
//        int column = 0;
//        
//        menu_gridpanel.getRowConstraints().clear();
//        menu_gridpanel.getColumnConstraints().clear();
//        
//        for(int q=0; q< cardListData.size();q++){
//        try{
//            FXMLLoader load = new FXMLLoader();
//            load.setLocation(getClass().getResource("bikecard.fxml"));
//            AnchorPane pane = load.load();
//            BikecardController cardc = load.getController();
//            cardc.setdata(cardListData.get(q));
//            
//            if(column == 3){
//                column = 0;
//                row+=1;
//            }
//            
//            menu_gridpanel.add(pane, column++, row);
//            
//        }  catch (Exception e) {
//                e.printStackTrace();
//            }
//        }
    public void menuDisplayCard() {
        cardListData.clear();

        // Get fresh data from the database
        cardListData.setAll(menuGetData());

        List<sparepartdata> newData = new ArrayList<>(menuGetData()); // Prevent concurrent modification
        cardListData.setAll(newData);

        menu_gridpanel.getChildren().clear(); // Clears all existing elements

        int row = 0;
        int column = 0;
        menu_gridpanel.getRowConstraints().clear();
        menu_gridpanel.getColumnConstraints().clear();

        try {
            for (sparepartdata data : cardListData) {
                System.out.println("Loading bikecard.fxml...");

                FXMLLoader load = new FXMLLoader(getClass().getResource("bikecard.fxml"));
                AnchorPane pane = load.load();

                BikecardController cardc = load.getController();
                if (cardc == null) {
                    System.out.println("ERROR: BikecardController is NULL!");
                    continue;
                }

                cardc.setdata(data);
                menu_gridpanel.add(pane, column, row);

                GridPane.setMargin(pane, new Insets(5));

                column++;

                if (column >= 3) {
                    column = 0;

                    row++;
                }

            }

            inventoryshowdata();
        } catch (IOException e) {
            e.printStackTrace();
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Loading Cards");
            alert.setHeaderText("An error occurred while loading bike cards.");
            alert.setContentText("Please check your FXML and controller setup.");
            alert.showAndWait();
        }
    }

    @FXML
    private ComboBox<String> choose_comp;
    @FXML
    private ComboBox<String> choose_bike;
    public String[] bikecomp = {"HERO", "BAJAJ", "HONDA", "SUZUKI"};
    public String[] heroBikes = {"HERO HUNK", "HERO SPLENDER", "HERO Xtreme", "HERO XPLUSE", "HERO IMPLUSE"};
    public String[] bajajBikes = {"BAJAJ DISCOVER", "BAJAJ AVENGER", "BAJAJ DOMINER", "BAJAJ PLATINA", "BAJAJ PLUSAR"};
    public String[] hondaBikes = {"HONDA CB Shine", "HONDA CBR 150R", "HONDA Unicorn"};
    public String[] suzukiBikes = {"SUZUKI Gixxer", "SUZUKI Access", "SUZUKI V-Strom"};

    @FXML
    public void reglbikecomp() {
        ObservableList<String> listData = FXCollections.observableArrayList(bikecomp);

        // Set the company ComboBox items
        choose_comp.setItems(listData);

        // Add an event listener to update bike names when a company is selected
        choose_comp.setOnAction(event -> updateBikeNames());

    }

    private void updateBikeNames() {
        // Get the selected company
        String selectedCompany = (String) choose_comp.getValue();

        ObservableList<String> bikeNames = FXCollections.observableArrayList();

        // Update the bike names based on the selected company
        if (selectedCompany != null) {
            switch (selectedCompany) {
                case "HERO":
                    bikeNames.addAll(heroBikes);
                    break;
                case "BAJAJ":
                    bikeNames.addAll(bajajBikes);
                    break;
                case "HONDA":
                    bikeNames.addAll(hondaBikes);
                    break;
                case "SUZUKI":
                    bikeNames.addAll(suzukiBikes);
                    break;
            }
        }

        // Set the bike names to the bike ComboBox
        choose_bike.setItems(bikeNames);
    }
    private String[] statusList = {"Available", "UNavailable"};
//     public void inventoryStatusList(){
//          
//         List<String> statusL= new ArrayList<>();
//         
//         for(String data : statusList){
//             statusL.add(data);
//         }
//         ObservableList<String> listData = FXCollections.observableArrayList(statusL);
//         choose_status.setItems(listData);
//     }

    public void inventoryStatusList(ComboBox<String> choose_status) {
        String[] statusList = {"Available", "Unavailable"};

        // Convert the array to an ObservableList
        ObservableList<String> listData = FXCollections.observableArrayList(statusList);

        // Set the items of the ComboBox
        choose_status.setItems(listData);
    }

    public ObservableList<sparepartdata> spareGetOrder() {
        customerID();

        ObservableList<sparepartdata> listData = FXCollections.observableArrayList();

        String sql = "SeLECT * FROM customer WHERE customer_id = " + date.cID;

        connect = login_db.connectdb();

        try {

            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            sparepartdata prod;

            while (result.next()) {
                prod = new sparepartdata(result.getInt("id"),
                        result.getString("prod_id"),
                        result.getString("sparepart_name"),
                        result.getInt("quantity"),
                        result.getDouble("price"),
                        result.getString("image"),
                        result.getDate("date"));

                listData.add(prod);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return listData;

    }

    private ObservableList<sparepartdata> spareOrderListData;

    public void spareShowOrderData() {

        spareOrderListData = spareGetOrder();

        menu_col_productname.setCellValueFactory(new PropertyValueFactory<>("sparepart_name"));
        menu_col_quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        menu_col_price.setCellValueFactory(new PropertyValueFactory<>("price"));

        menu_tableview.setItems(spareOrderListData);

    }

    public ObservableList<sparepartdata> spareGetReceiptOrder() {

        ObservableList<sparepartdata> listData = FXCollections.observableArrayList();

        String sql = "SeLECT * FROM customer WHERE customer_id = " + (date.cID - 1);

        connect = login_db.connectdb();

        try {

            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            sparepartdata prod;

            while (result.next()) {
                prod = new sparepartdata(result.getInt("id"),
                        result.getString("prod_id"),
                        result.getString("sparepart_name"),
                        result.getInt("quantity"),
                        result.getDouble("price"),
                        result.getString("image"),
                        result.getDate("date"));

                listData.add(prod);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return listData;

    }

    private ObservableList<sparepartdata> listspareOrderListData;

    public void sparerecitData() {

        listspareOrderListData = spareGetReceiptOrder();

        spare_name.setCellValueFactory(new PropertyValueFactory<>("sparepart_name"));
//        menu_col_quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
        list_price.setCellValueFactory(new PropertyValueFactory<>("price"));

        list_view.setItems(listspareOrderListData);

    }

    public double total;

    public void sparegetReceiptTotal() {

        try {
            // Instead of using ?, directly concatenate the customer_id
            String query = "SELECT COALESCE(SUM(price), 0) AS total_price FROM customer WHERE customer_id = " + (date.cID - 1);

            System.out.println("Executing Query: " + query);

            prepare = connect.prepareStatement(query);
            result = prepare.executeQuery(query);

            if (result.next()) {
                total = result.getDouble("total_price");
                System.out.println(" Total Price Retrieved: " + total);

            } else {
                System.out.println(" No matching data found for customer_id: " + (date.cID - 1));
            }

            // Update UI
        } catch (SQLException e) {
            System.out.println(" SQL Error: " + e.getMessage());
        } finally {
            // Close resources
            try {
                if (result != null) {
                    result.close();
                }
                if (prepare != null) {
                    prepare.close();
                }
                if (connect != null) {
                    connect.close();
                }
            } catch (SQLException ex) {
                System.out.println("❌ Error closing resources: " + ex.getMessage());
                customerID();
            }
        }
    }

    public void spareDisplayReciptTotal() {

        sparegetTotal();
        totalpr.setText("RS: " + total);
        customerid.setText(String.valueOf(date.cID - 1));
    }

    private int getid;

    @FXML
    public void spareSelectOrder() {
        sparepartdata prod = menu_tableview.getSelectionModel().getSelectedItem();
        int num = menu_tableview.getSelectionModel().getSelectedIndex();

        if ((num - 1) < -1) {
            return;
        }
        // to get id per order
        getid = prod.getid();
    }

    public double totalp;

//    public void spareDisplayTotal(){
//         
//        customerID();
//        String total = "SELECT SUM(price) FROM customer WHERE customer_id "+cID;
//        
//        connect = login_db.connectdb();
//        
//        try{
//            
//            prepare = connect.prepareStatement(total);
//            result = prepare.executeQuery(total);
//            
//            while(result.next()){
//                totalp = result.getDouble("SUM(price)");
//            }
//            
//            menu_total.setText("RS"+totalp);
//            
//            
//        } catch (Exception e) {
//            e.printStackTrace();}
//        
//        
//        
//    }
//    public void spareDisplayTotal() {
//        customerID();
//        System.out.println("✅ Customer ID Generated: " + date.cID);
//
//        // Corrected SQL query
//        String total = "SELECT COALESCE(SUM(price), 0) AS total_price FROM customer WHERE customer_id = ? " ;
//
//        connect = login_db.connectdb();
//
//        try {
//            prepare = connect.prepareStatement(total);
//            prepare.setInt(1, date.cID);  // Use parameterized query to prevent SQL injection
//            result = prepare.executeQuery(total);
//
//            if (result.next()) {
//                totalp = result.getDouble("total_price");
//                 System.out.println(totalp);
//            }
//
//            menu_total.setText("RS" + totalp);
//            System.out.println(totalp);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
    public void sparegetTotal() {
        customerID();
        System.out.println("✅ Customer ID Generated: " + date.cID);

        connect = login_db.connectdb();
        if (connect == null) {
            System.out.println("❌ Database connection failed!");
            return;
        }

        try {
            // Instead of using ?, directly concatenate the customer_id
            String query = "SELECT COALESCE(SUM(price), 0) AS total_price FROM customer WHERE customer_id = " + date.cID;

            System.out.println("🔍 Executing Query: " + query);

            prepare = connect.prepareStatement(query);
            result = prepare.executeQuery(query);

            if (result.next()) {
                totalp = result.getDouble("total_price");
                System.out.println("✅ Total Price Retrieved: " + totalp);

            } else {
                System.out.println("❌ No matching data found for customer_id: " + date.cID);
            }

            // Update UI
        } catch (SQLException e) {
            System.out.println("❌ SQL Error: " + e.getMessage());
        } finally {
            // Close resources
            try {
                if (result != null) {
                    result.close();
                }
                if (prepare != null) {
                    prepare.close();
                }
                if (connect != null) {
                    connect.close();
                }
            } catch (SQLException ex) {
                System.out.println("❌ Error closing resources: " + ex.getMessage());
                customerID();
            }
        }
    }

    public void spareDisplayTotal() {

        sparegetTotal();
        menu_total.setText("RS" + totalp);
    }

    private double amount;
    private double change;

    @FXML
    public void spareAmount() {
        sparegetTotal();
        if (menu_amount.getText().isEmpty() || totalp == 0) {

            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Invalid Amount");
            alert.showAndWait();

        } else {
            amount = Double.parseDouble(menu_amount.getText());
            if (amount < totalp) {
                menu_amount.setText("");
            } else {
                change = (amount - totalp);
                menu_change.setText("Rs :" + change);
            }

        }

    }

    @FXML
    public void sparePayBtn() {

        if (totalp == 0) {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Please Select First!");
            alert.showAndWait();
        } else {
            sparegetTotal();
            String insertPay = "INSERT INTO receipt (customer_id, total, date, em_username) "
                    + "VALUES(?,?,?,?)";

            connect = login_db.connectdb();

            try (Connection connect = login_db.connectdb(); PreparedStatement prepare = connect.prepareStatement(insertPay)) {

                if (amount == 0) {
                    alert = new Alert(Alert.AlertType.ERROR);
                    alert.setTitle("Error Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Something Wrong");
                    alert.showAndWait();
                } else {
                    alert = new Alert(Alert.AlertType.CONFIRMATION);
                    alert.setTitle("Confirmation Message");
                    alert.setHeaderText(null);
                    alert.setContentText("Are you sure?");
                    Optional<ButtonType> option = alert.showAndWait();

                    if (option.get().equals(ButtonType.OK)) {
                        customerID();
                        sparegetTotal();
                        prepare.setString(1, String.valueOf(date.cID));
                        prepare.setString(2, String.valueOf(totalp));

                        Date date1 = new Date();
                        java.sql.Date sqlDate = new java.sql.Date(date1.getTime());

                        prepare.setString(3, String.valueOf(sqlDate));
                        prepare.setString(4, date.username);

                        prepare.executeUpdate();

                        alert = new Alert(Alert.AlertType.INFORMATION);
                        alert.setTitle("Information Message");
                        alert.setHeaderText(null);
                        alert.setContentText("Successful.");
                        alert.showAndWait();

                        menu_receiptbtn.setDisable(false);

                        spareShowOrderData();
                        spareRestart();

                    } else {
                        alert = new Alert(Alert.AlertType.WARNING);
                        alert.setTitle("Information Message");
                        alert.setHeaderText(null);
                        alert.setContentText("Cancelled.");
                        alert.showAndWait();
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }

        }

    }

    @FXML
    public void spareRemove() {

        if (getid == 0) {
            alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error Message");
            alert.setHeaderText(null);
            alert.setContentText("Please select the sparepart you want to remove.");
            alert.showAndWait();
        } else {

            String deleteData = "DELETE FROM customer WHERE id =" + getid;

            connect = login_db.connectdb();

            try {
                alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Confirmation Message");
                alert.setHeaderText(null);
                alert.setContentText("Are you sure you want to delete this purchase?");
                Optional<ButtonType> option = alert.showAndWait();

                if (option.get().equals(ButtonType.OK)) {

                    prepare = connect.prepareStatement(deleteData);
                    prepare.executeUpdate();

                }

                spareShowOrderData();

            } catch (Exception e) {
                e.printStackTrace();

            }
        }

    }

    public void spareReceipt() {

    }

    public void spareRestart() {

        totalp = 0;
        change = 0;
        amount = 0;
        menu_total.setText("Rs:");
        menu_amount.setText("");
        menu_change.setText("RS:");
    }

    public void customerID() {

        String sql = "SELECT MAX(customer_id) AS max_id FROM customer";
        connect = login_db.connectdb();

        try {
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();

            int cID = 0; // Default if table is empty

            if (result.next()) {
                int maxID = result.getInt("max_id");
                if (!result.wasNull()) {
                    cID = maxID;
                }
            }

            // Check receipt table
            String checkCID = "SELECT MAX(customer_id) AS max_id FROM receipt";
            prepare = connect.prepareStatement(checkCID);
            result = prepare.executeQuery(checkCID);

            int checkID = 0;
            if (result.next()) {
                checkID = result.getInt("max_id");
            }
            if (cID == 0) {
                cID += 1;
            } else if (cID == checkID) {
                cID += 1;
            }

            date.cID = cID;  // ✅ Update date.cID
            System.out.println("✅ Customer ID Generated: " + date.cID);

        } catch (Exception e) {
            e.printStackTrace();
        }

    }
    
//    public void recipt1() throws JRException{
//        String reportPath = "C:\\Users\\Admin\\JaspersoftWorkspace\\report11\\bikeSparePart.jrxml";
//        JasperReport jr =  JasperCompileManager.compileReport(reportPath);
//        JasperPrint jp = JasperFillManager.fillReport(jr, null);
//        JasperViewer.viewReport(jp);
//    }
 public void recipt1() throws JRException {
    String reportPath = "C:\\Users\\Admin\\Documents\\NetBeansProjects\\project1\\src\\homepage\\report11\\bikeSparePart.jrxml";

    try {
        // Compile the .jrxml file
        JasperReport jr = JasperCompileManager.compileReport(reportPath);

        // Get connection from your login_db class
        Connection con = loginpage.login_db.connectdb();

        if (con != null) {
            // Fill the report with DB data
            JasperPrint jp = JasperFillManager.fillReport(jr, new HashMap<>(), con);

            // View the report
            JasperViewer.viewReport(jp, false);
        } else {
            System.out.println("Failed to connect to the database.");
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}



    public ObservableList<customerData> customersDataList() {
        ObservableList<customerData> listData = FXCollections.observableArrayList();
        String sql = "SELECT * FROM receipt";

        try {
            connect = login_db.connectdb();
            prepare = connect.prepareStatement(sql);
            result = prepare.executeQuery();
            customerData cData;

            while (result.next()) {
                cData = new customerData(
                        result.getInt("id"),
                        result.getInt("customer_id"),
                        result.getDouble("total"),
                        result.getDate("date"),
                        result.getString("em_username")
                );
                listData.add(cData);

            }
        } catch (SQLException e) {
            e.printStackTrace();

        }
        return listData;
    }

    private ObservableList<customerData> customersListData;

    public void customerShowData() {
        customersListData = customersDataList();

        customers_col_id.setCellValueFactory(new PropertyValueFactory<>("customerID"));
        customers_col_total.setCellValueFactory(new PropertyValueFactory<>("total"));
        customers_col_date.setCellValueFactory(new PropertyValueFactory<>("date"));
        customers_col_cashier.setCellValueFactory(new PropertyValueFactory<>("emUsername"));

        customers_tableView.setItems(customersListData);

    }

    @FXML
    // to change the panels
    public void SwitchForm(ActionEvent event) {
        if (event.getSource() == homebtn) {
            Home_panel.setVisible(true);
            Hero_panel.setVisible(false);
            Bajaj_panel.setVisible(false);
            honda_panel.setVisible(false);
            suzuki_Panel.setVisible(false);
            Inventory.setVisible(false);
            listpanel.setVisible(false);
            dashboardDisplayNC();
            dashboardDisplayTI();
            dashboardTotal();
            dashboardNSP();
            dashboardIncomeChart();
            dashboardCustomerChart();
        } else if (event.getSource() == herobtn) {
            Home_panel.setVisible(false);
            Hero_panel.setVisible(true);
            Bajaj_panel.setVisible(false);
            honda_panel.setVisible(false);
            suzuki_Panel.setVisible(false);
            Inventory.setVisible(false);
            listpanel.setVisible(false);
        } else if (event.getSource() == bajajbtn) {
            Home_panel.setVisible(false);
            Hero_panel.setVisible(false);
            Bajaj_panel.setVisible(true);
            honda_panel.setVisible(false);
            suzuki_Panel.setVisible(false);
            Inventory.setVisible(false);
            listpanel.setVisible(false);

            customerShowData();

        } else if (event.getSource() == hondabtn) {
            Home_panel.setVisible(false);
            Hero_panel.setVisible(false);
            Bajaj_panel.setVisible(false);
            honda_panel.setVisible(true);
            suzuki_Panel.setVisible(false);
            Inventory.setVisible(false);
            listpanel.setVisible(false);
        } else if (event.getSource() == suzukibtn) {
            Home_panel.setVisible(false);
            Hero_panel.setVisible(false);
            Bajaj_panel.setVisible(false);
            honda_panel.setVisible(false);
            suzuki_Panel.setVisible(true);
            Inventory.setVisible(false);
            listpanel.setVisible(false);
        } else if (event.getSource() == homebtn11) {
            Home_panel.setVisible(false);
            Hero_panel.setVisible(false);
            Bajaj_panel.setVisible(false);
            honda_panel.setVisible(false);
            suzuki_Panel.setVisible(false);
            Inventory.setVisible(false);
            mainForm.setVisible(false);
            upperbar.setVisible(false);
            splender.setVisible(true);
            listpanel.setVisible(false);
            menu_receiptbtn.setDisable(true);

            menuDisplayCard();
            spareDisplayTotal();
            spareShowOrderData();
            dashboardIncomeChart();
            dashboardCustomerChart();

        } else if (event.getSource() == comform) {
            Home_panel.setVisible(false);
            Hero_panel.setVisible(false);
            Bajaj_panel.setVisible(false);
            honda_panel.setVisible(false);
            suzuki_Panel.setVisible(false);
            Inventory.setVisible(false);
            mainForm.setVisible(false);
            upperbar.setVisible(false);
            splender.setVisible(true);
            listpanel.setVisible(false);

            menuDisplayCard();
            spareDisplayTotal();
            spareShowOrderData();
            dashboardIncomeChart();
            dashboardCustomerChart();
        } else if (event.getSource() == back1) {
            Home_panel.setVisible(true);
            Hero_panel.setVisible(false);
            Bajaj_panel.setVisible(false);
            honda_panel.setVisible(false);
            suzuki_Panel.setVisible(false);
            Inventory.setVisible(false);
            mainForm.setVisible(true);
            upperbar.setVisible(true);
            splender.setVisible(false);
            listpanel.setVisible(false);

        } else if (event.getSource() == menu_receiptbtn) {
            Home_panel.setVisible(false);
            Hero_panel.setVisible(false);
            Bajaj_panel.setVisible(false);
            honda_panel.setVisible(false);
            suzuki_Panel.setVisible(false);
            Inventory.setVisible(false);
            mainForm.setVisible(false);
            upperbar.setVisible(false);
            splender.setVisible(true);
            listpanel.setVisible(true);

            sparegetReceiptTotal();

            spareDisplayReciptTotal();

            sparerecitData();

        } else if (event.getSource() == okbtn) {
            Home_panel.setVisible(false);
            Hero_panel.setVisible(false);
            Bajaj_panel.setVisible(false);
            honda_panel.setVisible(false);
            suzuki_Panel.setVisible(false);
            Inventory.setVisible(false);
            mainForm.setVisible(false);
            upperbar.setVisible(false);
            splender.setVisible(true);
            listpanel.setVisible(false);
            menu_receiptbtn.setDisable(true);

        } else if (event.getSource() == inventorybtn) {
            Home_panel.setVisible(false);
            Hero_panel.setVisible(false);
            Bajaj_panel.setVisible(false);
            honda_panel.setVisible(false);
            suzuki_Panel.setVisible(false);
            Inventory.setVisible(true);
            listpanel.setVisible(false);

            reglbikecomp();
        }

    }

    @FXML
    // to open the bike panel
    private void splenderbtn(ActionEvent event) {
        System.out.println("splender successfull...");
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/Splender_s1/splender.fxml"));
            Stage stage = (Stage) homebtn12.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
        } catch (Exception e) {
            e.printStackTrace();
            System.exit(0);
        }

    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        dashboardDisplayNC();
        dashboardDisplayTI();
        dashboardTotal();
        dashboardNSP();
        dashboardIncomeChart();
        dashboardCustomerChart();
        reglbikecomp();
        inventoryshowdata();
        inventoryStatusList(choose_status);

        menuDisplayCard();
        spareGetOrder();
        spareDisplayTotal();
        spareShowOrderData();
        customerShowData();

        //inventory_tableview.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
    }

    @FXML
    private void act(ActionEvent event) {
    }

}
