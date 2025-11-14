/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */

import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.Menu;
import javafx.scene.control.MenuBar;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.KeyCombination;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.BorderPane;

/**
 * FXML Controller class
 *
 * @author 2389873
 */
public class Lab10FXMLController implements Initializable {

    @FXML
    private MenuBar menuBar;
    @FXML
    public MenuItem newItem;
    @FXML
    private MenuItem openItem;
    @FXML
    private MenuItem closeItem;
    @FXML
    private MenuItem saveItem;
    @FXML
    private CheckMenuItem gridItem;
    @FXML
    private MenuItem copyItem;
    @FXML
    private Menu searchMenu;
    @FXML
    private MenuItem replaceitem;
    @FXML
    private RadioMenuItem smallItem;
    @FXML
    private RadioMenuItem mediumItem;
    @FXML
    private RadioMenuItem largeItem;
    @FXML
    private BorderPane mainPane;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        ToggleGroup tg = new ToggleGroup();
        smallItem.setToggleGroup(tg);
        mediumItem.setToggleGroup(tg);
        largeItem.setToggleGroup(tg);
        
        closeItem.setDisable(true);
        
        newItem.setAccelerator(KeyCombination.keyCombination("Ctrl + N"));
        
        ContextMenu popup = new ContextMenu();
        MenuItem help = new MenuItem("Help");
        MenuItem inspect = new MenuItem("Inspect");
        popup.getItems().addAll(help, inspect);
        mainPane.setOnMouseClicked(e -> {
            if (e.getButton() == MouseButton.SECONDARY) {
                popup.show(mainPane, e.getScreenX() - 50, e.getScreenY() - 25 );
            }
        });
        help.setOnAction(e -> {
            System.out.println("You pressed Help, What do you need help with");
        });
        inspect.setOnAction(e -> {
            System.out.println("You pressed Inspect");
        });
    }    

    @FXML
    private void handleNew(ActionEvent event) {
        System.out.println("New has been pressed");
        newItem.setDisable(true);
        openItem.setDisable(true);
        closeItem.setDisable(false);
    }

    @FXML
    private void handleOpen(ActionEvent event) {
        System.out.println("Open has been pressed");
        newItem.setDisable(true);
        openItem.setDisable(true);
        closeItem.setDisable(false);
    }

    @FXML
    private void handleClose(ActionEvent event) {
        System.out.println("Close has been pressed");
        newItem.setDisable(false);
        openItem.setDisable(false);
        closeItem.setDisable(true);
    }

    @FXML
    private void handleGrid(ActionEvent event) {
       if (gridItem.isSelected()) {
           System.out.println("Use GridLines selected");
       }
       else { 
          System.out.println("Use GridLines unselected");
       }
    }

    @FXML
    private void handleCopy(ActionEvent event) {
        System.out.println("Copy has been pressed");
    }

    @FXML
    private void handleFind(ActionEvent event) {
        System.out.println("find has been pressed");
    }

    @FXML
    private void handleReplace(ActionEvent event) {
        System.out.println("replace has been pressed");
    }

    @FXML
    private void handleSmall(ActionEvent event) {
        System.out.println("small has been pressed");
    }

    @FXML
    private void handleMedium(ActionEvent event) {
        System.out.println("medium has been pressed");
    }

    @FXML
    private void handleLarge(ActionEvent event) {
        System.out.println("large has been pressed");
    }
    
}
