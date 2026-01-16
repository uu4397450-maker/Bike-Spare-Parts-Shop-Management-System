
package Splender_s1;

import homepage.Homepage1Controller;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;


public class SplenderController implements Initializable {

    @FXML
    public ScrollPane splender_scroll;
    @FXML
    public ScrollPane hunk_panel;
    @FXML
    private Tab listbox1;

    
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        Parent node;
        try {
            node = FXMLLoader.load(getClass().getResource("//homepage/bikecard.fxml"));
            listbox1.setContent(node);
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
    }    

    @FXML
    private void backbtn1(ActionEvent event) {
         try{
           Parent root=FXMLLoader.load(getClass().getResource("/homepage/homepage1.fxml"));
           Stage stage= (Stage)hunk_panel.getScene().getWindow();
           Scene scene=new Scene(root);
           stage.setScene(scene);
          }catch(Exception e){
              e.printStackTrace();
              System.exit(0);
    }
         
    }
    
        
        
}
