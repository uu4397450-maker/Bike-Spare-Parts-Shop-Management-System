package loginpage;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.controlsfx.control.Notifications;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javafx.scene.control.Hyperlink;
import javafx.scene.layout.AnchorPane;

public class FXML1Controller implements Initializable {

    @FXML
    private TextField User_textField;
    @FXML
    private PasswordField Pass_field;
    @FXML
    private Button button1;

    //DATABASS TOOLS
    private Connection connect;
    private PreparedStatement prepare;
    private ResultSet result;
    @FXML
    private AnchorPane login1;
    @FXML
    private Hyperlink change_user;
    @FXML
    private AnchorPane login2;
    @FXML
    private Button cancle;

    @FXML
    public void SwitchForm(ActionEvent event) {
        if (event.getSource() == change_user) {
            login1.setVisible(false);
            login2.setVisible(true);
        } else if (event.getSource() == cancle) {
            login1.setVisible(true);
            login2.setVisible(false);
        }
    }

    @FXML
    public void login() {

        String sql = "SELECT * FROM userlogin WHERE username=? and password=?";

        connect = login_db.connectdb();

        try {
            prepare = connect.prepareStatement(sql);
            prepare.setString(1, User_textField.getText());
            prepare.setString(2, Pass_field.getText());

            result = prepare.executeQuery();
            if (User_textField.getText().isEmpty() || Pass_field.getText().isEmpty()) {
                System.out.println("login fail...");
                Notifications.create().darkStyle().title("Please fill all blacck field").position(Pos.CENTER).showError();

            } else {
                if (result.next()) {
                    System.out.println("login successfull...");
                    Parent root = FXMLLoader.load(getClass().getResource("/homepage/homepage1.fxml"));
                    Stage stage = (Stage) Pass_field.getScene().getWindow();
                    stage.setTitle("Bike Spare part Management System");
                    Scene scene = new Scene(root);
                    stage.setScene(scene);
                } else {
                    //IF USERNAME/PASSWORD IS WRONG
                    Notifications.create().darkStyle().title("Username & Password is wrong").position(Pos.CENTER).showError();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();

        }
    }

    public void initialize(URL url, ResourceBundle rb) {
    }
}
