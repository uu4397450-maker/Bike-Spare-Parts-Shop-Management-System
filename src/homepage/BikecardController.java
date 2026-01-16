package homepage;

import com.mysql.cj.xdevapi.Statement;
import java.net.URL;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import loginpage.login_db;

/**
 * FXML Controller class
 *
 * @author Admin
 */
public class BikecardController implements Initializable {

    @FXML
    private AnchorPane card_form;
    @FXML
    private Label sparepart_name;
    @FXML
    private Label sparepart_price;
    @FXML
    private ImageView sparepart_image;
    @FXML
    private Spinner<Integer> sparepart_spinner;
    @FXML
    private Button sparepart_addbtn;

    private sparepartdata proddata;

    private String prodID;

    private String prod_date;
    private String prod_image;

    private Alert alert;

    private Image image;
    private Connection connect;
    private PreparedStatement prepare;
    private Statement statement;
    private ResultSet result;

    private double totalp;
    private double pr;

    private SpinnerValueFactory<Integer> spin;

    public void setdata(sparepartdata proddata) {
        this.proddata = proddata;

        prod_image = proddata.getImage();
        prod_date = String.valueOf(proddata.getDate());
        prodID = proddata.getProd_id();
        sparepart_name.setText(proddata.getSparepart_name());
        sparepart_price.setText("Rs:" + String.valueOf(proddata.getPrice()));
        String path = "file:" + proddata.getImage();
        image = new Image(path, 127, 112, false, true);
        sparepart_image.setImage(image);
        pr = proddata.getPrice();

    }
    private int qty;

    public void setQuantity() {
        spin = new SpinnerValueFactory.IntegerSpinnerValueFactory(0, 100, 0);
        sparepart_spinner.setValueFactory(spin);
    }


    public void addbtn() {

        Homepage1Controller hForm1 = new Homepage1Controller();
        hForm1.customerID();
        qty = sparepart_spinner.getValue();

        String un = "Unavailable";
        String check = "";
        String checkAvailable = "SELECT status FROM spareparts WHERE prod_id = ?";

        connect = login_db.connectdb();

        try {

            int checkStck = 0;
            String checkStock = "SELECT stock FROM spareparts WHERE prod_id = ?";

            prepare = connect.prepareStatement(checkStock);
            prepare.setString(1, prodID);
            result = prepare.executeQuery();

            Date date1 = new Date();
            java.sql.Date sqlDate = new java.sql.Date(date1.getTime());

            if (result.next()) {
                checkStck = result.getInt("stock");
            }

            int upStock = checkStck - qty;
            if (checkStck == 0) {

                String updateStock = "UPDATE spareparts SET sparepart_name = ?, stock = ?, price = ?, status = ?, image = ?, date = ? WHERE prod_id = ?";
                prepare = connect.prepareStatement(updateStock);
                prepare.setString(1, sparepart_name.getText());
                prepare.setInt(2, upStock);
                prepare.setDouble(3, pr);
                prepare.setString(4, "0");
                prepare.setString(5, prod_image);
                prepare.setDate(6, sqlDate);
                prepare.setString(7, prodID);

                prepare.executeUpdate();

            }

            prepare = connect.prepareStatement(checkAvailable);
            prepare.setString(1, prodID);
            result = prepare.executeQuery();

            if (result.next()) {
                check = result.getString("status");
            }

            if (!check.equals("Available") || qty == 0) {
                alert = new Alert(Alert.AlertType.CONFIRMATION);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Something Wrong :3");
                alert.showAndWait();
                return;
            }

            if (checkStck < qty) {
                alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error Message");
                alert.setHeaderText(null);
                alert.setContentText("Invalid. This part is Out of stock");
                alert.showAndWait();
                return;
            } else {

                prod_image = prod_image.replace("\\", "\\"); // Ensure valid path

                // Insert into customer table
                String insertData = "INSERT INTO customer (customer_id,prod_id, sparepart_name, quantity, price, date,image, em_username) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
                prepare = connect.prepareStatement(insertData);

                prepare.setString(1, String.valueOf(date.cID));
                prepare.setString(2, prodID);
                prepare.setString(3, sparepart_name.getText());
                prepare.setInt(4, qty);
                totalp = qty * pr;
                prepare.setDouble(5, totalp);
                prepare.setDate(6, sqlDate);

                prepare.setString(7, prod_image);
                prepare.setString(8, date.username);
                prepare.executeUpdate();

                // Update spareparts table
//                int upStock = checkStck - qty;
                String updateStock = "UPDATE spareparts SET sparepart_name = ?, stock = ?, price = ?, status = ?, image = ?, date = ? WHERE prod_id = ?";
                prepare = connect.prepareStatement(updateStock);
                prepare.setString(1, sparepart_name.getText());
                prepare.setInt(2, upStock);
                prepare.setDouble(3, pr);
                prepare.setString(4, check);
                prepare.setString(5, prod_image);
                prepare.setDate(6, sqlDate);
                prepare.setString(7, prodID);

                prepare.executeUpdate();

                alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setTitle("Information Message");
                alert.setHeaderText(null);
                alert.setContentText("Successfully Added!");
                alert.showAndWait();

                hForm1.sparegetTotal();
//                hForm1.spareDisplayTotal();

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void BikecardController() {
        System.out.println("BikecardController Initialized!");
    }

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        setQuantity();
    }

}
