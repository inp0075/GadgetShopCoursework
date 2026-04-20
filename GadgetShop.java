//======================================================
//Name of Program:Gadget Shop
//Purpose:The purpose of this program is to develop 
//a user-friendly gadget management system using JavaFX.
//The application allows users to add, view,
//and manage different types of gadgets such as mobile phones and MP3 players.
//It also provides functionality for making calls,
//downloading music, and saving data for future use.
//Author:Inna Predeth
//Date Programmed:14.04.2026
//======================================================



//The program N1 (the main program).

//Import Statements.
//These are used to include necessary libraries.

//It allows the program to save the store inventory to a file 
//and load it when the application starts again.
import java.io.*; 
  
//It is used to safely close the application when the user presses the Exit button.
import javafx.application.Platform;

//It shows error messages, information messages, and confirmation dialogs.   
import javafx.scene.control.Alert;
 
//It allows the program to check the user's choice, such as confirming 
//whether the user really wants to exit the application.  
import javafx.scene.control.ButtonType;
 
//This is the main class required to create a JavaFX application. 
//The program extends this class to launch the graphical user 
//interface and start the JavaFX lifecycle using the start() method.  
import javafx.application.Application;
 
//It represents the main container for all visual elements in the JavaFX window. 
//It holds the layout and controls that make up 
//the graphical interface of the program.  
import javafx.scene.Scene;
 
//This package contains user interface controls such as 
//Button, Label, TextField, ListView, RadioButton, and TabPane. 
//These components allow the program to collect user input, display information, 
//and interact with the user. 
import javafx.scene.control.*;
 
//This package provides layout containers such as GridPane, VBox, and HBox. 
//Layouts are used to organize the interface elements in a structured way,
//ensuring the application window is easy to use and visually clear.  
import javafx.scene.layout.*;
  
//The Stage represents the main application window. 
//It is the top-level container that holds the Scene and 
//displays the user interface on the screen.
import javafx.stage.Stage;

//It provides classes for positioning and spacing elements in the interface.   
import javafx.geometry.*;
 
//It is used to store and manage the list of gadgets in the shop. 
//It allows the program to dynamically add, remove,and access gadgets 
//which solves the problem of managing the store inventory efficiently.  
import java.util.ArrayList;  

//Class Declaration.
//The GadgetShop class represents the main JavaFX application. 
//Application class which is required to create any JavaFX graphical user interface. 
public class GadgetShop extends Application {
    //Input Fields.  
    //These TextField objects are used to collect basic gadget information from the user.
    private final TextField modelField = new TextField();
    private final TextField priceField = new TextField();
    private final TextField weightField = new TextField();
    private final TextField sizeField = new TextField();

    private final TextField creditField = new TextField();
    private final TextField phoneNumberField = new TextField();
    private final TextField durationField = new TextField();

    private final TextField memoryField = new TextField();
    private final TextField downloadSizeField = new TextField();
     
    //It is used when filtering the list (Mobile, MP3, or all).
    private boolean showAll = false;
    private final ArrayList<Integer> displayedIndices = new ArrayList<>();
    private TabPane tabPane;
    private Tab mobileTab;
    private Tab mp3Tab;
    
    //Data Storage
    //This ArrayList stores all gadgets (both Mobile and MP3).
    //It uses polymorphism because both Mobile and MP3 inherit from the Gadget class.
    private final ArrayList<Gadget> gadgets = new ArrayList<>();
    
    //Inventory Display. The ListView control is used to display the gadgets stored in the shop inventory.                          
    //Each gadget is converted to a string using the toString() method and displayed in the list.
    private ListView<String> inventoryList;
    
    //Start Method (GUI Setup).
    //This is the main method that builds the GUI. 
    
    @Override
    //The Stage represents the main application window.
    public void start(Stage stage) {
        //A GridPane layout is used to organise the interface into rows and columns.
        GridPane root = new GridPane();
        //The program sets padding. 
        root.setPadding(new Insets(20));
        //The program sets spacing.  
        root.setHgap(40);
        //This improves readability and ensures that interface elements do not overlap.
        root.setVgap(20);
        
        //Background Styling. 
        //A gradient background is used to improve the visual appearance of the application.
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #f5f7fa, #c3cfe2);");
        
        //Input Form (Left Card). 
        //This component acts as a form where the user enters gadget information.
        //A VBox layout is used to arrange input fields verticall.
        VBox formCard = new VBox(10);
        formCard.setPadding(new Insets(15));
        formCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #dddddd;" +
                "-fx-border-radius: 12;"
        );
        
        //Mobile Section. 
        VBox mobileBox = new VBox(8);
        mobileBox.getChildren().addAll(
                new Label("Initial Credit (min):"), creditField
        );

        Button addMobileButton = new Button("📱 Add Mobile");
        Button callButton = new Button("📞 Make Call");

        mobileBox.getChildren().addAll(addMobileButton, callButton);

        //MP3 Section.
        VBox mp3Box = new VBox(8);
        mp3Box.getChildren().addAll(
                new Label("Initial Memory (GB):"), memoryField
        );

        Button addMP3Button = new Button("🎧 Add MP3");
        Button downloadButton = new Button("⬇Download Music");

        mp3Box.getChildren().addAll(addMP3Button, downloadButton);
        
        
        //The Call Card provides functionality for mobile phones.
        VBox callCard = new VBox(10);
        callCard.setPadding(new Insets(15));
        
        callCard.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;" +
            "-fx-border-radius: 12;" +
            "-fx-border-color: #dddddd;"
        );
    
        //The Download Card provides functionality for MP3 players.
        VBox downloadCard = new VBox(10);
        downloadCard.setPadding(new Insets(15));
        
        downloadCard.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;" +
            "-fx-border-radius: 12;" +
            "-fx-border-color: #dddddd;"
        );
        
        //Tabs (Mobile and MP3).      
        //Two tabs are created to separate Mobile and MP3 functionality.
        mobileTab = new Tab("📱 Mobile");
        mobileTab.setClosable(false);
        
        
        mp3Tab = new Tab("🎧 MP3");
        mp3Tab.setClosable(false);
        
        tabPane = new TabPane();
        tabPane.getTabs().addAll(mobileTab, mp3Tab);
        
        //Size.
        tabPane.setStyle(
            "-fx-tab-min-width: 120;" +
            "-fx-tab-min-height: 35;"
        );
        //Colour.
        tabPane.lookupAll(".tab").forEach(tab ->
        tab.setStyle("-fx-background-color: #3498db;"));
        
        //This listener runs whenever the user changes the tab.
        //It shows only the controls related to the selected gadget type,
        //and refreshes the inventory so the list matches the current tab.
        tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
            showAll = false;
            inventoryList.getSelectionModel().clearSelection();
            clearFields();
            if(newTab == mobileTab){
                mobileBox.setVisible(true);
                mobileBox.setManaged(true);
                
                callCard.setVisible(true);
                callCard.setManaged(true);
        
                mp3Box.setVisible(false);
                mp3Box.setManaged(false);
                
                downloadCard.setVisible(false);
                downloadCard.setManaged(false);
            }
        
            if(newTab == mp3Tab){
                mp3Box.setVisible(true);
                mp3Box.setManaged(true);
        
                mobileBox.setVisible(false);
                mobileBox.setManaged(false);
                
                downloadCard.setVisible(true);
                downloadCard.setManaged(true);
                
                callCard.setVisible(false);
                callCard.setManaged(false);
            }
            refreshInventory();
        
        });

        mobileBox.setVisible(true);
        mp3Box.setVisible(false);
        
        mobileBox.setManaged(true);
        mp3Box.setManaged(false);
        
        downloadCard.setVisible(false);
        downloadCard.setManaged(false);
        
        formCard.getChildren().addAll(
        new Label("Model:"), modelField,
        new Label("Price (£):"), priceField,
        new Label("Weight (g):"), weightField,
        new Label("Size (sm):"), sizeField

        );
        
        formCard.getChildren().addAll(mobileBox, mp3Box);
        
        root.add(tabPane, 0, 1);
                
        root.add(formCard, 0, 2);

        //Right Card (Make Call, Phone Number, Call Duration, Download Music).
        VBox inventoryCard = new VBox(10);
        inventoryCard.setPadding(new Insets(15));
             
        inventoryCard.setStyle(
                  "-fx-background-color: white;" +
                  "-fx-background-radius: 15;" +
                  "-fx-border-radius: 15;" +
                  "-fx-border-color: #dddddd;" +
                  "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10,0,0,3);"

        );
        
        Label callTitle = new Label("📞 Make Call");
        
        callCard.getChildren().addAll(
                callTitle,
                new Label("Phone Number:"), phoneNumberField,
                new Label("Call Duration:"), durationField,
                callButton
        );
        
        Label downloadTitle = new Label("🎧 Download Music");
        
        downloadCard.getChildren().addAll(
                downloadTitle,
                new Label("Download Size:"), downloadSizeField,
                downloadButton
        );
        
        VBox actionColumn = new VBox(20, callCard, downloadCard);
        
        //Inventory List.
        //This displays all gadgets in the store. 
        inventoryList = new ListView<>();
        
        inventoryList.setPrefHeight(250);
        inventoryList.setPrefWidth(350);

        inventoryList.setStyle(
        "-fx-background-radius: 10;"
        );
        
        //When the user clicks a gadget in the list, this listener fills the form with its data.
        //This makes it easier to view or work with the selected item.
        inventoryList.getSelectionModel().selectedIndexProperty().addListener((obs, oldVal, newVal) -> {
            int listIndex = newVal.intValue();
            if (listIndex >= 0 && listIndex < displayedIndices.size()) {
                int index = displayedIndices.get(listIndex);
                Gadget g = gadgets.get(index);
        
                modelField.setText(g.getModel());
                priceField.setText(String.valueOf(g.getPrice()));
                weightField.setText(String.valueOf(g.getWeight()));
                sizeField.setText(g.getSize());
                
                clearMobileFields();
                clearMP3Fields();
                if(g instanceof Mobile){
                    Mobile m = (Mobile) g;
                    creditField.setText(String.valueOf(m.getCreditMinutes()));
                }
        
                if(g instanceof MP3){
                    MP3 mp3 = (MP3) g;
                    memoryField.setText(String.valueOf(mp3.getAvailableMemory()));//
                }
            }
        });
        
        //Creating buttons.
        Button displayAllButton = new Button("📋 Display All");
        Button clearButton = new Button("🧹 Clear");
        Button deleteButton = new Button("🗑 Delete Gadget");
        Button exitButton = new Button("Exit");
        
        //It creates a horizontal layout that arranges all buttons in one row with spacing between them.
        HBox bottomButtons = new HBox(10, displayAllButton, clearButton, deleteButton, exitButton);
        
        //Add colour to all buttons.
        addMobileButton.setStyle("-fx-background-color: green; -fx-text-fill: white;");
        addMP3Button.setStyle("-fx-background-color: blue; -fx-text-fill: white;");
        downloadButton.setStyle("-fx-background-color: brown; -fx-text-fill: white;");
        callButton.setStyle("-fx-background-color: purple; -fx-text-fill: white;");
        
        displayAllButton.setStyle("-fx-background-color: #00897B; -fx-text-fill: white;");
        clearButton.setStyle("-fx-background-color: orange; -fx-text-fill: white;");
        deleteButton.setStyle("-fx-background-color: black; -fx-text-fill: white;");
        exitButton.setStyle("-fx-background-color: red; -fx-text-fill:white;");

        inventoryCard.getChildren().addAll(
                new Label("Store Inventory"),
                inventoryList,
                bottomButtons
        );

        root.add(inventoryCard, 1, 2);
        root.add(actionColumn, 2, 2);
        
        //Buttons and Actions.
        //Each button is connected to a method that performs a specific action.
        addMobileButton.setOnAction(e -> handleAddMobile());
        addMP3Button.setOnAction(e -> handleAddMP3());
        callButton.setOnAction(e -> handleCall());
        downloadButton.setOnAction(e -> handleDownload());

        displayAllButton.setOnAction(e -> {
            showAll = true;
            refreshInventory();   
        }); 
        clearButton.setOnAction(e -> clearFields());
        deleteButton.setOnAction(e -> handleDelete());
        exitButton.setOnAction(e -> {    
        
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Exit Application");
            alert.setHeaderText("Are you sure you want to exit?");
            alert.setContentText("Click OK to exit or Cancel to continue.");
        
            if(alert.showAndWait().get() == ButtonType.OK){
                saveGadgets();   
        
                Platform.exit();
            }
        });

        loadGadgets();
        refreshInventory();
        
        Scene scene = new Scene(root, 900, 550);
        stage.setScene(scene);
        stage.setTitle("Gadget Shop Mini Store");
        stage.show();
    
        stage.setOnCloseRequest(e -> {
        saveGadgets();
        System.exit(0);
        });
    
    }
    
    //Input Validation.
    //Adding Gadgets.
    //This method reads the values entered by the user,
    //creates a new Mobile object and adds it to the shop list.
    //If the input is invalid, the program shows an error instead of crashing.
    private void handleAddMobile() {

    try {

        Mobile mobile = new Mobile(
                modelField.getText(),
                Double.parseDouble(priceField.getText()),
                Integer.parseInt(weightField.getText()),
                sizeField.getText(),
                Integer.parseInt(creditField.getText())
        );
        //The gadget is stored in the ArrayList.
        gadgets.add(mobile);

        refreshInventory();
        clearFields();

    } catch (Exception ex) {
        showError("Invalid Mobile input");
    }
    }
    
    //This method creates a new MP3 object from the entered data
    //and stores it in the inventory list.
    //Invalid input is caught and reported with an error message.
    private void handleAddMP3() {

    try {

        MP3 mp3 = new MP3(
                modelField.getText(),
                Double.parseDouble(priceField.getText()),
                Integer.parseInt(weightField.getText()),
                sizeField.getText(),
                Integer.parseInt(memoryField.getText())
        );
        //The gadget is stored in the ArrayList.
        gadgets.add(mp3);

        refreshInventory();
        clearFields();

    } catch (Exception ex) {
        showError("Invalid MP3 input");
    }
    }
    
    //This method allows the user to make a call using the selected mobile phone.
    //It checks whether an item is selected and whether it is really a Mobile.
    private void handleCall() {  

        try {
            int index = getSelectedIndex();
            if(index < 0){
                showError("Please select a gadget first.");
                return;
            }
            Gadget g = gadgets.get(index);
            if (g instanceof Mobile) {
                Mobile mobile = (Mobile) g;
                int duration = Integer.parseInt(durationField.getText());
                showInfo(mobile.makeCall(phoneNumberField.getText(), duration));
            } else {
                showError("Selected gadget is not a Mobile");
            }
        } catch (NumberFormatException ex) {
            showError("Duration must be a number.");
        }
    }
    
    //Downloading Music.
    //This method downloads music to the selected MP3 player.
    //It checks that the chosen gadget is an MP3 and reads the requested file size.
    private void handleDownload() {  

        try {
    
            int index = getSelectedIndex();
    
            if(index < 0){
                showError("Please select a gadget from the list.");
                return;
            }
    
            Gadget g = gadgets.get(index);
            
            //If the selected gadget is an MP3 player, the program casts it
            //and shows the memory information in the correct field.
            if (g instanceof MP3) {
    
                MP3 mp3 = (MP3) g;
    
                int size = Integer.parseInt(downloadSizeField.getText());
    
                showInfo(mp3.downloadMusic(size));
    
            } else {
    
                showError("Selected gadget is not an MP3");
    
            }
    
        } catch (NumberFormatException ex) {
    
            showError("Download size must be a number.");
    
        }
    }
    
    //Deleting Gadgets.
    //Removes the selected gadget from the list.
    private void handleDelete() { 

    int index = getSelectedIndex();

    if(index < 0){
        showError("Please select a gadget to delete.");
        return;
    }

    gadgets.remove(index);

    refreshInventory();
    }
    
    //Filtering Inventory.
    //This method rebuilds the visible inventory list
    //and displays only the gadgets that should currently be shown.
    private void refreshInventory() {
        inventoryList.getItems().clear();
        displayedIndices.clear();
        Tab selected = tabPane.getSelectionModel().getSelectedItem();
        for (int i = 0; i < gadgets.size(); i++) {
            Gadget g = gadgets.get(i);
            boolean show = showAll
                || (selected == mobileTab && g instanceof Mobile)
                || (selected == mp3Tab && g instanceof MP3);
            if(show){
                inventoryList.getItems().add(i + " - " + g.toString()); 
                displayedIndices.add(i);
            }
            
        }
    }
    
    //This method clears all input fields in the form.
    //It is used after adding gadgets or when switching between tasks.
    private void clearFields() {
        modelField.clear();
        priceField.clear();
        weightField.clear();
        sizeField.clear();
        creditField.clear();
        phoneNumberField.clear();
        durationField.clear();
        memoryField.clear();
        downloadSizeField.clear();
    }
    
    //Clears only the fields related to mobile phone actions.
    private void clearMobileFields(){
            creditField.clear();
            phoneNumberField.clear();
            durationField.clear();
        }
    
    //Clears only the fields used for MP3 functions.
    private void clearMP3Fields(){
            memoryField.clear();
            downloadSizeField.clear();
    }
    
    //Alerts.
    //Shows an error dialog when the user enters invalid data
    //or tries to perform an incorrect action.
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    //Alerts.
    //Shows a simple information dialog with the result of an action.
    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    //This method converts the selected position in the visible list
    //back to the real index in the main gadgets collection.
    private int getSelectedIndex() {  
        int listIndex = inventoryList.getSelectionModel().getSelectedIndex();
        if (listIndex < 0 || listIndex >= displayedIndices.size()) return -1;
        return displayedIndices.get(listIndex);
    }
    
    //Saving Data.
    //This method saves all gadgets to a text file.
    //Each line starts with a letter that tells the program
    //whether the object is a Mobile or an MP3 player.
        private void saveGadgets() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("gadgets.txt"))) {
            for (Gadget g : gadgets) {
                if (g instanceof Mobile) {
                    Mobile m = (Mobile) g;
                    writer.println("M," +
                            m.getModel() + "," +
                            m.getPrice() + "," +
                            m.getWeight() + "," +
                            m.getSize() + "," +
                            m.getCreditMinutes());    
                } else if (g instanceof MP3) {
                    MP3 mp3 = (MP3) g;
                    writer.println("P," +
                            mp3.getModel() + "," +
                            mp3.getPrice() + "," +
                            mp3.getWeight() + "," +
                            mp3.getSize() + "," +
                            mp3.getAvailableMemory());
                }
            }
        } catch (IOException e) {
            showError("Error saving gadgets.");
        }
    }
    
    //Loading Data.
    //This method reads gadget data from the file when the program starts.
    //It recreates the correct object type from each saved line.
        private void loadGadgets() {   
            
        gadgets.clear(); 
        
        File file = new File("gadgets.txt");
    
        if (!file.exists()) return;
    
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
    
            String line;
    
            while ((line = reader.readLine()) != null) {
    
                String[] parts = line.split(",");
    
                if (parts[0].equals("M")) {
    
                    gadgets.add(new Mobile(
                            parts[1],
                            Double.parseDouble(parts[2]),
                            Integer.parseInt(parts[3]),
                            parts[4],
                            Integer.parseInt(parts[5])
                    ));
    
                } else if (parts[0].equals("P")) {
    
                    gadgets.add(new MP3(
                            parts[1],
                            Double.parseDouble(parts[2]),
                            Integer.parseInt(parts[3]),
                            parts[4],
                            Integer.parseInt(parts[5])
                    ));
                }
            }
    
        } catch (Exception e) {
            showError("Error loading gadgets.");
        }
    }
    
    //Main Method.
    //This starts the JavaFX application.
    public static void main(String[] args) {
        launch();
    }
}




/*
//N2
import java.io.*;
import javafx.application.Platform;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import javafx.geometry.*;
import java.util.ArrayList;

public class GadgetShop extends Application {

    private final TextField modelField = new TextField();
    private final TextField priceField = new TextField();
    private final TextField weightField = new TextField();
    private final TextField sizeField = new TextField();

    private final TextField creditField = new TextField();
    private final TextField phoneNumberField = new TextField();
    private final TextField durationField = new TextField();

    private final TextField memoryField = new TextField();
    private final TextField downloadSizeField = new TextField();

    private final ArrayList<Gadget> gadgets = new ArrayList<>();
    private ListView<String> inventoryList;

    @Override
    public void start(Stage stage) {

        GridPane root = new GridPane();
        root.setPadding(new Insets(20));
        root.setHgap(40);
        root.setVgap(20);
        
        root.setStyle("-fx-background-color: linear-gradient(to bottom, #f5f7fa, #c3cfe2);");
        
        // ===== LEFT CARD =====
        VBox formCard = new VBox(10);
        formCard.setPadding(new Insets(15));
        formCard.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #dddddd;" +
                "-fx-border-radius: 12;"
        );
        

        // ===== MOBILE SECTION =====
        VBox mobileBox = new VBox(8);
        mobileBox.getChildren().addAll(
                new Label("Initial Credit (min):"), creditField
        );

        Button addMobileButton = new Button("📱 Add Mobile");
        Button callButton = new Button("📞 Make Call");

        mobileBox.getChildren().addAll(addMobileButton, callButton);

        // ===== MP3 SECTION =====
        VBox mp3Box = new VBox(8);
        mp3Box.getChildren().addAll(
                new Label("Initial Memory (GB):"), memoryField
        );

        Button addMP3Button = new Button("🎧 Add MP3");
        Button downloadButton = new Button("⬇Download Music");

        mp3Box.getChildren().addAll(addMP3Button, downloadButton);
         
        
         //===== CALL CARD =====
        VBox callCard = new VBox(10);
        callCard.setPadding(new Insets(15));
        
        callCard.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;" +
            "-fx-border-radius: 12;" +
            "-fx-border-color: #dddddd;"
        );
    
        
        // ===== DOWNLOAD CARD =====
        VBox downloadCard = new VBox(10);
        downloadCard.setPadding(new Insets(15));
        
        downloadCard.setStyle(
            "-fx-background-color: white;" +
            "-fx-background-radius: 12;" +
            "-fx-border-radius: 12;" +
            "-fx-border-color: #dddddd;"
        );
        
        
        Tab mobileTab = new Tab("📱 Mobile");
        mobileTab.setClosable(false);
        
        
        Tab mp3Tab = new Tab("🎧 MP3");
        mp3Tab.setClosable(false);
        
        TabPane tabPane = new TabPane();
        tabPane.getTabs().addAll(mobileTab, mp3Tab);
        
        
        //size
        tabPane.setStyle(
            "-fx-tab-min-width: 120;" +
            "-fx-tab-min-height: 35;"
        );
        //colour
        tabPane.lookupAll(".tab").forEach(tab ->
        tab.setStyle("-fx-background-color: #3498db;"));

    
        tabPane.getSelectionModel().selectedItemProperty().addListener((obs, oldTab, newTab) -> {
            inventoryList.getSelectionModel().clearSelection();
            //clearMobileFields();
            //clearMP3Fields();
            clearFields();
            if(newTab == mobileTab){
                mobileBox.setVisible(true);
                mobileBox.setManaged(true);
                
                callCard.setVisible(true);
                callCard.setManaged(true);
        
                mp3Box.setVisible(false);
                mp3Box.setManaged(false);
                
                downloadCard.setVisible(false);
                downloadCard.setManaged(false);
            }
        
            if(newTab == mp3Tab){
                mp3Box.setVisible(true);
                mp3Box.setManaged(true);
        
                mobileBox.setVisible(false);
                mobileBox.setManaged(false);
                
                downloadCard.setVisible(true);
                downloadCard.setManaged(true);
                
                callCard.setVisible(false);
                callCard.setManaged(false);
            }
        
        });
  
        mobileBox.setVisible(true);
        mp3Box.setVisible(false);
        
        mobileBox.setManaged(true);
        mp3Box.setManaged(false);
        
        downloadCard.setVisible(false);
        downloadCard.setManaged(false);
        
        
        formCard.getChildren().addAll(
        new Label("Model:"), modelField,
        new Label("Price (£):"), priceField,
        new Label("Weight (g):"), weightField,
        new Label("Size (sm):"), sizeField

        );
         
        formCard.getChildren().addAll(mobileBox, mp3Box);
        
        root.add(tabPane, 0, 1);
        
        root.add(formCard, 0, 2);

        // ===== RIGHT CARD =====
        VBox inventoryCard = new VBox(10);
        inventoryCard.setPadding(new Insets(15));
             
        inventoryCard.setStyle(
                  "-fx-background-color: white;" +
                  "-fx-background-radius: 15;" +
                  "-fx-border-radius: 15;" +
                  "-fx-border-color: #dddddd;" +
                  "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1), 10,0,0,3);"

        );
        
        Label callTitle = new Label("📞 Make Call");
        
        callCard.getChildren().addAll(
                callTitle,
                new Label("Phone Number:"), phoneNumberField,
                new Label("Call Duration:"), durationField,
                callButton
        );
        
        Label downloadTitle = new Label("🎧 Download Music");
        
        downloadCard.getChildren().addAll(
                downloadTitle,
                new Label("Download Size:"), downloadSizeField,
                downloadButton
        );
        
        VBox actionColumn = new VBox(20, callCard, downloadCard);
    
        inventoryList = new ListView<>();
        
        inventoryList.setPrefHeight(250);
        inventoryList.setPrefWidth(350);

        inventoryList.setStyle(
        "-fx-background-radius: 10;"
        );
        
            inventoryList.getSelectionModel().selectedIndexProperty().addListener((obs, oldVal, newVal) -> {
            int index = newVal.intValue();
            if(index >= 0 && index < gadgets.size()){
                Gadget g = gadgets.get(index);
        
                modelField.setText(g.getModel());
                priceField.setText(String.valueOf(g.getPrice()));
                weightField.setText(String.valueOf(g.getWeight()));
                sizeField.setText(g.getSize());
                
                clearMobileFields();
                clearMP3Fields();
                if(g instanceof Mobile){
                    Mobile m = (Mobile) g;
                    creditField.setText(String.valueOf(m.getCreditMinutes()));
                }
        
                if(g instanceof MP3){
                    MP3 mp3 = (MP3) g;
                    memoryField.setText(String.valueOf(mp3.getAvailableMemory()));//
                }
            }
        });

        //Button displayAllButton = new Button("📋 Display All");
        Button clearButton = new Button("🧹 Clear");
        //добавила кнопку
        Button deleteButton = new Button("🗑 Delete Gadget");
        Button exitButton = new Button("Exit");

        //HBox bottomButtons = new HBox(10, displayAllButton, clearButton, deleteButton, exitButton);
        HBox bottomButtons = new HBox(10, clearButton, deleteButton, exitButton);
        
        addMobileButton.setStyle("-fx-background-color: green; -fx-text-fill: white;");
        addMP3Button.setStyle("-fx-background-color: blue; -fx-text-fill: white;");
        downloadButton.setStyle("-fx-background-color: brown; -fx-text-fill: white;");
        callButton.setStyle("-fx-background-color: purple; -fx-text-fill: white;");
        
        //displayAllButton.setStyle("-fx-background-color: #607D8B; -fx-text-fill: white;");
        clearButton.setStyle("-fx-background-color: orange; -fx-text-fill: white;");
        deleteButton.setStyle("-fx-background-color: black; -fx-text-fill: white;");
        exitButton.setStyle("-fx-background-color: red; -fx-text-fill:white;");

        inventoryCard.getChildren().addAll(
                new Label("Store Inventory"),
                inventoryList,
                bottomButtons
        );

        root.add(inventoryCard, 1, 2);
        root.add(actionColumn, 2, 2);
        
        // ===== BUTTON LOGIC =====

        addMobileButton.setOnAction(e -> handleAddMobile());
        addMP3Button.setOnAction(e -> handleAddMP3());
        callButton.setOnAction(e -> handleCall());
        downloadButton.setOnAction(e -> handleDownload());

        //displayAllButton.setOnAction(e -> refreshInventory()); I don't need this button
        clearButton.setOnAction(e -> clearFields());
        deleteButton.setOnAction(e -> handleDelete());
        
        //Add an Exit button handler Save shop
        
        exitButton.setOnAction(e -> {    
        
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Exit Application");
            alert.setHeaderText("Are you sure you want to exit?");
            alert.setContentText("Click OK to exit or Cancel to continue.");
        
            if(alert.showAndWait().get() == ButtonType.OK){
        
                saveGadgets();   
        
                Platform.exit();
        
            }
        });

        //upload store on startup
        loadGadgets();
        refreshInventory();

        Scene scene = new Scene(root, 900, 550);
        stage.setScene(scene);
        stage.setTitle("Gadget Shop Mini Store");
        stage.show();
            
        //Save when exiting
        stage.setOnCloseRequest(e -> {
        saveGadgets();
        System.exit(0);
        });
    }

    private void handleAddMobile() {

    try {

        Mobile mobile = new Mobile(
                modelField.getText(),
                Double.parseDouble(priceField.getText()),
                Integer.parseInt(weightField.getText()),
                sizeField.getText(),
                Integer.parseInt(creditField.getText())
        );
        gadgets.add(mobile);

        refreshInventory();
        clearFields();

    } catch (Exception ex) {
        showError("Invalid Mobile input");
    }
    }

    private void handleAddMP3() {

    try {

        MP3 mp3 = new MP3(
                modelField.getText(),
                Double.parseDouble(priceField.getText()),
                Integer.parseInt(weightField.getText()),
                sizeField.getText(),
                Integer.parseInt(memoryField.getText())
        );

        gadgets.add(mp3);

        refreshInventory();
        clearFields();

    } catch (Exception ex) {
        showError("Invalid MP3 input");
    }
    }

    private void handleCall() {  

        try {
            int index = getSelectedIndex();
            if(index < 0){
                showError("Please select a gadget first.");
                return;
            }
            Gadget g = gadgets.get(index);
            if (g instanceof Mobile) {
                Mobile mobile = (Mobile) g;
                int duration = Integer.parseInt(durationField.getText());
                showInfo(mobile.makeCall(phoneNumberField.getText(), duration));
            } else {
                showError("Selected gadget is not a Mobile");
            }
        } catch (NumberFormatException ex) {
            showError("Duration must be a number.");
        }
    }
    
    private void handleDownload() {  

        try {
    
            int index = getSelectedIndex();
    
            if(index < 0){
                showError("Please select a gadget from the list.");
                return;
            }
    
            Gadget g = gadgets.get(index);
    
            if (g instanceof MP3) {
    
                MP3 mp3 = (MP3) g;
    
                int size = Integer.parseInt(downloadSizeField.getText());
    
                showInfo(mp3.downloadMusic(size));
    
            } else {
    
                showError("Selected gadget is not an MP3");
    
            }
    
        } catch (NumberFormatException ex) {
    
            showError("Download size must be a number.");
    
        }
    }
    
    private void handleDelete() { 

    int index = inventoryList.getSelectionModel().getSelectedIndex();

    if(index < 0){
        showError("Please select a gadget to delete.");
        return;
    }

    gadgets.remove(index);

    refreshInventory();
    }

    private void refreshInventory() {
        inventoryList.getItems().clear();
        for (int i = 0; i < gadgets.size(); i++) {
            inventoryList.getItems().add(i + " - " + gadgets.get(i).toString());
        }
    }
    
    private void clearFields() {
        modelField.clear();
        priceField.clear();
        weightField.clear();
        sizeField.clear();
        creditField.clear();
        phoneNumberField.clear();
        durationField.clear();
        memoryField.clear();
        downloadSizeField.clear();
    }
    
    //a method that clearing fields when switching TabPane
    private void clearMobileFields(){
            creditField.clear();
            phoneNumberField.clear();
            durationField.clear();
        }
        
        private void clearMP3Fields(){
            memoryField.clear();
            downloadSizeField.clear();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
    
    private int getSelectedIndex() {  
    return inventoryList.getSelectionModel().getSelectedIndex();
    }
    
    //store saving method
        private void saveGadgets() {
        try (PrintWriter writer = new PrintWriter(new FileWriter("gadgets.txt"))) {
            for (Gadget g : gadgets) {
                if (g instanceof Mobile) {
                    Mobile m = (Mobile) g;
                    writer.println("M," +
                            m.getModel() + "," +
                            m.getPrice() + "," +
                            m.getWeight() + "," +
                            m.getSize() + "," +
                            m.getCreditMinutes());    
                } else if (g instanceof MP3) {
                    MP3 mp3 = (MP3) g;
                    writer.println("P," +
                            mp3.getModel() + "," +
                            mp3.getPrice() + "," +
                            mp3.getWeight() + "," +
                            mp3.getSize() + "," +
                            mp3.getAvailableMemory());
                }
            }
        } catch (IOException e) {
            showError("Error saving gadgets.");
        }
    }
    
    //store loading method
        private void loadGadgets() {   
            
        gadgets.clear(); //Clear list before loading
        
        File file = new File("gadgets.txt");
    
        if (!file.exists()) return;
    
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
    
            String line;
    
            while ((line = reader.readLine()) != null) {
    
                String[] parts = line.split(",");
    
                if (parts[0].equals("M")) {
    
                    gadgets.add(new Mobile(
                            parts[1],
                            Double.parseDouble(parts[2]),
                            Integer.parseInt(parts[3]),
                            parts[4],
                            Integer.parseInt(parts[5])
                    ));
    
                } else if (parts[0].equals("P")) {
    
                    gadgets.add(new MP3(
                            parts[1],
                            Double.parseDouble(parts[2]),
                            Integer.parseInt(parts[3]),
                            parts[4],
                            Integer.parseInt(parts[5])
                    ));
                }
            }
    
        } catch (Exception e) {
            showError("Error loading gadgets.");
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
*/




/* 
//N3
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.util.ArrayList;

public class GadgetShop extends Application {

    private final TextField modelField = new TextField();
    private final TextField priceField = new TextField();
    private final TextField weightField = new TextField();
    private final TextField sizeField = new TextField();
    private final TextField creditField = new TextField();
    private final TextField memoryField = new TextField();
    private final TextField phoneNumberField = new TextField();
    private final TextField durationField = new TextField();
    private final TextField downloadSizeField = new TextField();
    private final TextField displayNumberField = new TextField();

    private final TextArea logArea = new TextArea();

    private final ArrayList<Gadget> gadgets = new ArrayList<>();

    @Override
    public void start(Stage stage) {

        Pane root = new Pane();
        
        Label modelLabel = new Label("Model:");
        modelLabel.setLayoutX(20);
        modelLabel.setLayoutY(20);
        modelField.setLayoutX(180);
        modelField.setLayoutY(20);

        Label priceLabel = new Label("Price (£):");
        priceLabel.setLayoutX(20);
        priceLabel.setLayoutY(45);
        priceField.setLayoutX(180);
        priceField.setLayoutY(45);

        Label weightLabel = new Label("Weight (g):");
        weightLabel.setLayoutX(20);
        weightLabel.setLayoutY(70);
        weightField.setLayoutX(180);
        weightField.setLayoutY(70);

        Label sizeLabel = new Label("Size:");
        sizeLabel.setLayoutX(20);
        sizeLabel.setLayoutY(95);
        sizeField.setLayoutX(180);
        sizeField.setLayoutY(95);
        
        Label indexLabel = new Label("Display Number:");
        indexLabel.setLayoutX(20);
        indexLabel.setLayoutY(120);
        displayNumberField.setLayoutX(180);
        displayNumberField.setLayoutY(120);
        
        Label phoneLabel = new Label("Phone Number:");
        phoneLabel.setLayoutX(20);
        phoneLabel.setLayoutY(160);
        phoneNumberField.setLayoutX(180);
        phoneNumberField.setLayoutY(160);
        
        Label creditLabel = new Label("Initial Credit (min):");
        creditLabel.setLayoutX(20);
        creditLabel.setLayoutY(185);
        creditField.setLayoutX(180);
        creditField.setLayoutY(185);
        
        Label durationLabel = new Label("Call Duration (min):");
        durationLabel.setLayoutX(20);
        durationLabel.setLayoutY(210);
        durationField.setLayoutX(180);
        durationField.setLayoutY(210);

        Label downloadLabel = new Label("Download Size (MB):");
        downloadLabel.setLayoutX(20);
        downloadLabel.setLayoutY(250);
        downloadSizeField.setLayoutX(180);
        downloadSizeField.setLayoutY(250);
        
        Label memoryLabel = new Label("Initial Memory (MB):");
        memoryLabel.setLayoutX(20);
        memoryLabel.setLayoutY(275);
        memoryField.setLayoutX(180);
        memoryField.setLayoutY(275);

        // ===== Buttons =====
 
        Button clearButton = new Button("Clear");
        clearButton.setLayoutX(400);
        clearButton.setLayoutY(20);
        clearButton.setPrefWidth(150);
        
        Button displayAllButton = new Button("Display All Gadgets");
        displayAllButton.setLayoutX(400);
        displayAllButton.setLayoutY(45);
        displayAllButton.setPrefWidth(150);
        
        Button callButton = new Button("Make a Call");
        callButton.setLayoutX(400);
        callButton.setLayoutY(200);
        callButton.setPrefWidth(150);

        Button addMobileButton = new Button("Add Mobile");
        addMobileButton.setLayoutX(400);
        addMobileButton.setLayoutY(165);
        addMobileButton.setPrefWidth(150);
        
        Button addMP3Button = new Button("Add MP3");
        addMP3Button.setLayoutX(400);
        addMP3Button.setLayoutY(275);
        addMP3Button.setPrefWidth(150);

        Button downloadButton = new Button("Download Music");
        downloadButton.setLayoutX(400);
        downloadButton.setLayoutY(250);
        downloadButton.setPrefWidth(150);

        // ===== Output =====

        Label outputLabel = new Label("Output:");
        outputLabel.setLayoutX(20);
        outputLabel.setLayoutY(320);

        logArea.setLayoutX(20);
        logArea.setLayoutY(340);
        logArea.setPrefSize(530, 200);

        // ===== Button Logic =====

        clearButton.setOnAction(e -> handleClear());

        addMP3Button.setOnAction(e -> handleAddMP3());

        addMobileButton.setOnAction(e -> handleAddMobile());

        downloadButton.setOnAction(e -> handleDownload());

        callButton.setOnAction(e -> handleCall());

        displayAllButton.setOnAction(e -> handleDisplayAll());

        // ===== Add to Pane =====

        root.getChildren().addAll(
                modelLabel, modelField,
                priceLabel, priceField,
                weightLabel, weightField,
                sizeLabel, sizeField,
                creditLabel, creditField,
                memoryLabel, memoryField,
                phoneLabel, phoneNumberField,
                durationLabel, durationField,
                downloadLabel, downloadSizeField,
                indexLabel, displayNumberField,
                clearButton, addMP3Button, addMobileButton,
                downloadButton, displayAllButton, callButton,
                outputLabel, logArea
        );

        stage.setScene(new Scene(root, 600, 600));
        stage.setTitle("Gadget Shop");
        stage.show();
        stage.setOnCloseRequest(e ->
        {
        //Platform.exit();
        System.exit(0);
        }
        );
    
    }
    // ===== METHODS =====

    private void handleAddMP3() {
        try {
            MP3 mp3 = new MP3(
                    modelField.getText(),
                    Double.parseDouble(priceField.getText().trim()),
                    Integer.parseInt(weightField.getText().trim()),
                    sizeField.getText(),
                    Integer.parseInt(memoryField.getText().trim())
            );
            gadgets.add(mp3);
            logArea.appendText("Added MP3: " + mp3 + "\n");
        } catch (NumberFormatException ex) {
            showError("Input Error", "Check that initial number of MP3 is a valid number.");
        }
    }
    private void handleAddMobile() {
        try {
            Mobile mobile = new Mobile(
                    modelField.getText(),
                    Double.parseDouble(priceField.getText().trim()),
                    Integer.parseInt(weightField.getText().trim()),
                    sizeField.getText(),
                    Integer.parseInt(creditField.getText().trim())
            );
            gadgets.add(mobile);
            logArea.appendText("Added Mobile: " + mobile + "\n");
        } catch (NumberFormatException ex) {
            showError("Input Error", "Check that initial number of Mobile is a valid number.");
        }
    }

    private void handleDownload() {
        try {
            int index = Integer.parseInt(displayNumberField.getText().trim());
            Gadget g = gadgets.get(index);

            if (g instanceof MP3) {
                MP3 mp3 = (MP3) g;
                int size = Integer.parseInt(downloadSizeField.getText().trim());
                mp3.downloadMusic(size);
            } else {
                showError("Type Error", "Please enter valid number");
            }

        } catch (NumberFormatException ex) {
            showError("Input Error", "Display number and download size must be numbers.");
        } catch (IndexOutOfBoundsException ex) {
            showError("Index Error", "Not enough gadget available.");
        }
    }

    private void handleCall() {
        try {
            int index = Integer.parseInt(displayNumberField.getText().trim());
            Gadget g = gadgets.get(index);

            if (g instanceof Mobile) {
                Mobile mobile = (Mobile) g;
                int duration = Integer.parseInt(durationField.getText().trim());
                mobile.makeCall(phoneNumberField.getText(), duration);
            } else {
                showError("Type Error", "Selected gadget is not a Mobile.");
            }

        } catch (NumberFormatException ex) {
            showError("Input Error", "Please enter valid number.");
        } catch (IndexOutOfBoundsException ex) {
            showError("Index Error", "Not enough gadget available.");
        }
    }

    private void handleDisplayAll() {

        logArea.appendText("=== Display All Gadgets" + System.lineSeparator());

        for (int i = 0; i < gadgets.size(); i++) {

            logArea.appendText("Display Number: " + i + System.lineSeparator());

            Gadget g = gadgets.get(i);

            logArea.appendText(g.toString());
        
        }
        logArea.appendText(System.lineSeparator()+"------------------------"+
        System.lineSeparator());
    }

    private void handleClear() {

        modelField.clear();
        priceField.clear();
        weightField.clear();
        sizeField.clear();
        creditField.clear();
        memoryField.clear();
        phoneNumberField.clear();
        durationField.clear();
        downloadSizeField.clear();
        displayNumberField.clear();
        logArea.clear();
    }

    private void showError(String title, String comment) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(comment);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}
*/



/*
//N4
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.util.ArrayList;

public class GadgetShop extends Application {

    private final TextField modelField = new TextField();
    private final TextField priceField = new TextField();
    private final TextField weightField = new TextField();
    private final TextField sizeField = new TextField();
    private final TextField creditField = new TextField();
    private final TextField memoryField = new TextField();
    private final TextField phoneNumberField = new TextField();
    private final TextField durationField = new TextField();
    private final TextField downloadSizeField = new TextField();
    private final TextField displayNumberField = new TextField();

    private final TextArea logArea = new TextArea();

    private final ArrayList<Gadget> gadgets = new ArrayList<>();

@Override
public void start(Stage stage) {

    Pane root = new Pane();

    int leftLabelX = 20;
    int leftFieldX = 180;

    int rightLabelX = 380;
    int rightFieldX = 550;

    int y = 20;
    int gap = 30;

    // ===== LEFT COLUMN =====

    Label modelLabel = new Label("Model:");
    modelLabel.setLayoutX(leftLabelX);
    modelLabel.setLayoutY(y);
    modelField.setLayoutX(leftFieldX);
    modelField.setLayoutY(y);

    y += gap;
    Label priceLabel = new Label("Price (£):");
    priceLabel.setLayoutX(leftLabelX);
    priceLabel.setLayoutY(y);
    priceField.setLayoutX(leftFieldX);
    priceField.setLayoutY(y);

    y += gap;
    Label weightLabel = new Label("Weight (g):");
    weightLabel.setLayoutX(leftLabelX);
    weightLabel.setLayoutY(y);
    weightField.setLayoutX(leftFieldX);
    weightField.setLayoutY(y);

    y += gap;
    Label sizeLabel = new Label("Size:");
    sizeLabel.setLayoutX(leftLabelX);
    sizeLabel.setLayoutY(y);
    sizeField.setLayoutX(leftFieldX);
    sizeField.setLayoutY(y);

    y += gap;
    Label indexLabel = new Label("Display Number:");
    indexLabel.setLayoutX(leftLabelX);
    indexLabel.setLayoutY(y);
    displayNumberField.setLayoutX(leftFieldX);
    displayNumberField.setLayoutY(y);

    // ===== RIGHT COLUMN (Mobile) =====

    y = 20;

    Label phoneLabel = new Label("Phone Number:");
    phoneLabel.setLayoutX(rightLabelX);
    phoneLabel.setLayoutY(y);
    phoneNumberField.setLayoutX(rightFieldX);
    phoneNumberField.setLayoutY(y);

    y += gap;
    Label creditLabel = new Label("Initial Credit (min):");
    creditLabel.setLayoutX(rightLabelX);
    creditLabel.setLayoutY(y);
    creditField.setLayoutX(rightFieldX);
    creditField.setLayoutY(y);

    y += gap;
    Label durationLabel = new Label("Call Duration (min):");
    durationLabel.setLayoutX(rightLabelX);
    durationLabel.setLayoutY(y);
    durationField.setLayoutX(rightFieldX);
    durationField.setLayoutY(y);

    y += 40;

    Button addMobileButton = new Button("Add Mobile");
    addMobileButton.setLayoutX(rightLabelX);
    addMobileButton.setLayoutY(y);
    addMobileButton.setPrefWidth(150);
    
    addMobileButton.setStyle(
    "-fx-background-color: #C8E6C9;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    );

    Button callButton = new Button("Make a Call");
    callButton.setLayoutX(rightFieldX);
    callButton.setLayoutY(y);
    callButton.setPrefWidth(150);
    
    callButton.setStyle(
    "-fx-background-color: #C8E6C9;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    );

    // ===== RIGHT COLUMN (MP3) =====

    y += 60;

    Label memoryLabel = new Label("Initial Memory (MB):");
    memoryLabel.setLayoutX(rightLabelX);
    memoryLabel.setLayoutY(y);
    memoryField.setLayoutX(rightFieldX);
    memoryField.setLayoutY(y);

    y += gap;
    Label downloadLabel = new Label("Download Size (MB):");
    downloadLabel.setLayoutX(rightLabelX);
    downloadLabel.setLayoutY(y);
    downloadSizeField.setLayoutX(rightFieldX);
    downloadSizeField.setLayoutY(y);

    y += 40;

    Button downloadButton = new Button("Download Music");
    downloadButton.setLayoutX(rightLabelX);
    downloadButton.setLayoutY(y);
    downloadButton.setPrefWidth(150);
    
    downloadButton.setStyle(
    "-fx-background-color: #FFF9C4;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    );

    Button addMP3Button = new Button("Add MP3");
    addMP3Button.setLayoutX(rightFieldX);
    addMP3Button.setLayoutY(y);
    addMP3Button.setPrefWidth(150);
    
    
    addMP3Button.setStyle(
    "-fx-background-color: #FFF9C4;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    ); 

    // ===== LEFT BUTTONS =====

    Button clearButton = new Button("Clear");
    clearButton.setLayoutX(leftLabelX);
    clearButton.setLayoutY(200);
    clearButton.setPrefWidth(150);
    
    clearButton.setStyle(
    "-fx-background-color: #BBDEFB;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    );

    Button displayAllButton = new Button("Display All Gadgets");
    displayAllButton.setLayoutX(leftFieldX);
    displayAllButton.setLayoutY(200);
    displayAllButton.setPrefWidth(150);
    
    displayAllButton.setStyle(
    "-fx-background-color: #BBDEFB;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    );

    // ===== OUTPUT =====

    Label outputLabel = new Label("Output:");
    outputLabel.setLayoutX(20);
    outputLabel.setLayoutY(320);

    logArea.setLayoutX(20);
    logArea.setLayoutY(340);
    logArea.setPrefSize(720, 220);

    // ===== Button Logic =====

    clearButton.setOnAction(e -> handleClear());
    addMP3Button.setOnAction(e -> handleAddMP3());
    addMobileButton.setOnAction(e -> handleAddMobile());
    downloadButton.setOnAction(e -> handleDownload());
    callButton.setOnAction(e -> handleCall());
    displayAllButton.setOnAction(e -> handleDisplayAll());

    // ===== Add to Pane =====

    root.getChildren().addAll(
            modelLabel, modelField,
            priceLabel, priceField,
            weightLabel, weightField,
            sizeLabel, sizeField,
            indexLabel, displayNumberField,
            phoneLabel, phoneNumberField,
            creditLabel, creditField,
            durationLabel, durationField,
            memoryLabel, memoryField,
            downloadLabel, downloadSizeField,
            clearButton, displayAllButton,
            addMobileButton, callButton,
            downloadButton, addMP3Button,
            outputLabel, logArea
    );

    stage.setScene(new Scene(root, 800, 620));
    stage.setTitle("Gadget Shop");
    stage.show();

    stage.setOnCloseRequest(e -> System.exit(0));
}
// ===== METHODS =====

    private void handleAddMP3() {
        try {
            MP3 mp3 = new MP3(
                    modelField.getText(),
                    Double.parseDouble(priceField.getText().trim()),
                    Integer.parseInt(weightField.getText().trim()),
                    sizeField.getText(),
                    Integer.parseInt(memoryField.getText().trim())
            );
            gadgets.add(mp3);
            logArea.appendText("Added MP3: " + mp3 + "\n");
        } catch (NumberFormatException ex) {
            showError("Input Error", "Invalid number format. Check price, weight and memory fields.");
        }
    }

    private void handleAddMobile() {
        try {
            Mobile mobile = new Mobile(
                    modelField.getText(),
                    Double.parseDouble(priceField.getText().trim()),
                    Integer.parseInt(weightField.getText().trim()),
                    sizeField.getText(),
                    Integer.parseInt(creditField.getText().trim())
            );
            gadgets.add(mobile);
            logArea.appendText("Added Mobile: " + mobile + "\n");
        } catch (NumberFormatException ex) {
            showError("Input Error", "Invalid number format. Check price, weight and memory fields.");
        }
    }
    private void handleDownload() {
        try {
            int index = Integer.parseInt(displayNumberField.getText().trim());
            Gadget g = gadgets.get(index);

            if (g instanceof MP3) {
                MP3 mp3 = (MP3) g;
                int size = Integer.parseInt(downloadSizeField.getText().trim());
                mp3.downloadMusic(size);
            } else {
                showError("Type Error", "Selected gadget is not an MP3 player");
            }

        } catch (NumberFormatException ex) {
            showError("Input Error", "Display number and download size must be numbers.");
        } catch (IndexOutOfBoundsException ex) {
            showError("Index Error", "Invalid display number.");
        }
    }

    private void handleCall() {
        try {
            int index = Integer.parseInt(displayNumberField.getText().trim());
            Gadget g = gadgets.get(index);

            if (g instanceof Mobile) {
                Mobile mobile = (Mobile) g;
                int duration = Integer.parseInt(durationField.getText().trim());
                mobile.makeCall(phoneNumberField.getText(), duration);
            } else {
                showError("Type Error", "Selected gadget is not a Mobile.");
            }

        } catch (NumberFormatException ex) {
            showError("Input Error", "Please enter valid number.");
        } catch (IndexOutOfBoundsException ex) {
            showError("Index Error", "Invalid display number.");
        }
    }

    private void handleDisplayAll() {

        logArea.appendText("=== Display All Gadgets" + System.lineSeparator());

        for (int i = 0; i < gadgets.size(); i++) {

            logArea.appendText("Display Number: " + i + System.lineSeparator());

            Gadget g = gadgets.get(i);

            logArea.appendText(g.toString());
        
        }
        logArea.appendText(System.lineSeparator()+"------------------------"+
        System.lineSeparator());
    }

    private void handleClear() {

        modelField.clear();
        priceField.clear();
        weightField.clear();
        sizeField.clear();
        creditField.clear();
        memoryField.clear();
        phoneNumberField.clear();
        durationField.clear();
        downloadSizeField.clear();
        displayNumberField.clear();
        logArea.clear();
    }

    private void showError(String title, String comment) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(comment);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}
*/





/*
//N5
import javafx.scene.Node;  
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.util.ArrayList;

public class GadgetShop extends Application {

    private final TextField modelField = new TextField();
    private final TextField priceField = new TextField();
    private final TextField weightField = new TextField();
    private final TextField sizeField = new TextField();
    private final TextField creditField = new TextField();
    private final TextField memoryField = new TextField();
    private final TextField phoneNumberField = new TextField();
    private final TextField durationField = new TextField();
    private final TextField downloadSizeField = new TextField();
    private final TextField displayNumberField = new TextField();

    private final TextArea logArea = new TextArea();

    private final ArrayList<Gadget> gadgets = new ArrayList<>();

    @Override
    public void start(Stage stage) {

    Pane root = new Pane();
    // ===== Gadget Type Selection =====

    ToggleGroup group = new ToggleGroup();

    RadioButton mobileRadio = new RadioButton("Mobile");
    mobileRadio.setLayoutX(20);
    mobileRadio.setLayoutY(10);
    mobileRadio.setToggleGroup(group);

    RadioButton mp3Radio = new RadioButton("MP3");
    mp3Radio.setLayoutX(120);
    mp3Radio.setLayoutY(10);
    mp3Radio.setToggleGroup(group);

    int leftLabelX = 20;
    int leftFieldX = 180;

    int rightLabelX = 380;
    int rightFieldX = 550;

    int y = 20;
    int gap = 30;

    // ===== LEFT COLUMN =====

    Label modelLabel = new Label("Model:");
    modelLabel.setLayoutX(leftLabelX);
    modelLabel.setLayoutY(y);
    modelField.setLayoutX(leftFieldX);
    modelField.setLayoutY(y);

    y += gap;
    Label priceLabel = new Label("Price (£):");
    priceLabel.setLayoutX(leftLabelX);
    priceLabel.setLayoutY(y);
    priceField.setLayoutX(leftFieldX);
    priceField.setLayoutY(y);

    y += gap;
    Label weightLabel = new Label("Weight (g):");
    weightLabel.setLayoutX(leftLabelX);
    weightLabel.setLayoutY(y);
    weightField.setLayoutX(leftFieldX);
    weightField.setLayoutY(y);

    y += gap;
    Label sizeLabel = new Label("Size:");
    sizeLabel.setLayoutX(leftLabelX);
    sizeLabel.setLayoutY(y);
    sizeField.setLayoutX(leftFieldX);
    sizeField.setLayoutY(y);

    y += gap;
    Label indexLabel = new Label("Display Number:");
    indexLabel.setLayoutX(leftLabelX);
    indexLabel.setLayoutY(y);
    displayNumberField.setLayoutX(leftFieldX);
    displayNumberField.setLayoutY(y);

    // ===== RIGHT COLUMN (Mobile) =====

    y = 20;

    Label phoneLabel = new Label("Phone Number:");
    phoneLabel.setLayoutX(rightLabelX);
    phoneLabel.setLayoutY(y);
    phoneNumberField.setLayoutX(rightFieldX);
    phoneNumberField.setLayoutY(y);

    y += gap;
    Label creditLabel = new Label("Initial Credit (min):");
    creditLabel.setLayoutX(rightLabelX);
    creditLabel.setLayoutY(y);
    creditField.setLayoutX(rightFieldX);
    creditField.setLayoutY(y);

    y += gap;
    Label durationLabel = new Label("Call Duration (min):");
    durationLabel.setLayoutX(rightLabelX);
    durationLabel.setLayoutY(y);
    durationField.setLayoutX(rightFieldX);
    durationField.setLayoutY(y);

    y += 40;

    Button addMobileButton = new Button("Add Mobile");
    addMobileButton.setLayoutX(rightLabelX);
    addMobileButton.setLayoutY(y);
    addMobileButton.setPrefWidth(150);
    
    addMobileButton.setStyle(
    "-fx-background-color: #C8E6C9;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    );

    Button callButton = new Button("Make a Call");
    callButton.setLayoutX(rightFieldX);
    callButton.setLayoutY(y);
    callButton.setPrefWidth(150);
    
    callButton.setStyle(
    "-fx-background-color: #C8E6C9;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    );

    // ===== RIGHT COLUMN (MP3) =====

    y += 60;

    Label memoryLabel = new Label("Initial Memory (MB):");
    memoryLabel.setLayoutX(rightLabelX);
    memoryLabel.setLayoutY(y);
    memoryField.setLayoutX(rightFieldX);
    memoryField.setLayoutY(y);

    y += gap;
    Label downloadLabel = new Label("Download Size (MB):");
    downloadLabel.setLayoutX(rightLabelX);
    downloadLabel.setLayoutY(y);
    downloadSizeField.setLayoutX(rightFieldX);
    downloadSizeField.setLayoutY(y);

    y += 40;

    Button downloadButton = new Button("Download Music");
    downloadButton.setLayoutX(rightLabelX);
    downloadButton.setLayoutY(y);
    downloadButton.setPrefWidth(150);
    
    downloadButton.setStyle(
    "-fx-background-color: #FFF9C4;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    );

    Button addMP3Button = new Button("Add MP3");
    addMP3Button.setLayoutX(rightFieldX);
    addMP3Button.setLayoutY(y);
    addMP3Button.setPrefWidth(150);
    
    
    addMP3Button.setStyle(
    "-fx-background-color: #FFF9C4;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    ); 

    // ===== LEFT BUTTONS =====

    Button clearButton = new Button("Clear");
    clearButton.setLayoutX(leftLabelX);
    clearButton.setLayoutY(200);
    clearButton.setPrefWidth(150);
    
    clearButton.setStyle(
    "-fx-background-color: #BBDEFB;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    );

    Button displayAllButton = new Button("Display All Gadgets");
    displayAllButton.setLayoutX(leftFieldX);
    displayAllButton.setLayoutY(200);
    displayAllButton.setPrefWidth(150);
    
    displayAllButton.setStyle(
    "-fx-background-color: #BBDEFB;" +
    "-fx-background-radius: 10;" +
    "-fx-border-radius: 10;"
    );

    // ===== OUTPUT =====

    Label outputLabel = new Label("Output:");
    outputLabel.setLayoutX(20);
    outputLabel.setLayoutY(320);

    logArea.setLayoutX(20);
    logArea.setLayoutY(340);
    logArea.setPrefSize(720, 220);

    // ===== Button Logic =====
    
    ArrayList<Node> mobileNodes = new ArrayList<>();
    ArrayList<Node> mp3Nodes = new ArrayList<>();
    
    mp3Nodes.add(downloadLabel); 
    mp3Nodes.add(downloadSizeField);
    mp3Nodes.add(memoryLabel);
    mp3Nodes.add(memoryField);
    mp3Nodes.add(addMP3Button);
    mp3Nodes.add(downloadButton);
    
    mobileNodes.add(phoneLabel);  
    mobileNodes.add(phoneNumberField);
    mobileNodes.add(creditLabel);
    mobileNodes.add(creditField);
    mobileNodes.add(durationLabel);
    mobileNodes.add(durationField);
    mobileNodes.add(addMobileButton);
    mobileNodes.add(callButton);
    
    for (Node n : mobileNodes) { 
    n.setVisible(false);
    }

    for (Node n : mp3Nodes) {
    n.setVisible(false);
    }
    
    mobileRadio.setOnAction(e -> {  
    for (Node n : mobileNodes) n.setVisible(true);
    for (Node n : mp3Nodes) n.setVisible(false);
    });

    mp3Radio.setOnAction(e -> {
    for (Node n : mobileNodes) n.setVisible(false);
    for (Node n : mp3Nodes) n.setVisible(true);
    });

    clearButton.setOnAction(e -> handleClear());
    addMP3Button.setOnAction(e -> handleAddMP3());
    addMobileButton.setOnAction(e -> handleAddMobile());
    downloadButton.setOnAction(e -> handleDownload());
    callButton.setOnAction(e -> handleCall());
    displayAllButton.setOnAction(e -> handleDisplayAll());

    // ===== Add to Pane =====

    root.getChildren().addAll(
            mobileRadio, mp3Radio,
            modelLabel, modelField,
            priceLabel, priceField,
            weightLabel, weightField,
            sizeLabel, sizeField,
            indexLabel, displayNumberField,
            phoneLabel, phoneNumberField,
            creditLabel, creditField,
            durationLabel, durationField,
            memoryLabel, memoryField,
            downloadLabel, downloadSizeField,
            clearButton, displayAllButton,
            addMobileButton, callButton,
            downloadButton, addMP3Button,
            outputLabel, logArea
    );

    stage.setScene(new Scene(root, 800, 620));
    stage.setTitle("Gadget Shop");
    stage.show();

    stage.setOnCloseRequest(e -> System.exit(0));
}
// ===== METHODS =====

    private void handleAddMP3() {
        try {
            MP3 mp3 = new MP3(
                    modelField.getText(),
                    Double.parseDouble(priceField.getText().trim()),
                    Integer.parseInt(weightField.getText().trim()),
                    sizeField.getText(),
                    Integer.parseInt(memoryField.getText().trim())
            );
            gadgets.add(mp3);
            logArea.appendText("Added MP3: " + mp3 + "\n");
        } catch (NumberFormatException ex) {
            showError("Input Error", "Invalid number format. Check price, weight and memory fields.");
        }
    }

    private void handleAddMobile() {
        try {
            Mobile mobile = new Mobile(
                    modelField.getText(),
                    Double.parseDouble(priceField.getText().trim()),
                    Integer.parseInt(weightField.getText().trim()),
                    sizeField.getText(),
                    Integer.parseInt(creditField.getText().trim())
            );
            gadgets.add(mobile);
            logArea.appendText("Added Mobile: " + mobile + "\n");
        } catch (NumberFormatException ex) {
            showError("Input Error", "Invalid number format. Check price, weight and memory fields.");
        }
    }

    private void handleDownload() {
        try {
            int index = Integer.parseInt(displayNumberField.getText().trim());
            Gadget g = gadgets.get(index);

            if (g instanceof MP3) {
                MP3 mp3 = (MP3) g;
                int size = Integer.parseInt(downloadSizeField.getText().trim());
                mp3.downloadMusic(size);
            } else {
                showError("Type Error", "Selected gadget is not an MP3 player");
            }

        } catch (NumberFormatException ex) {
            showError("Input Error", "Display number and download size must be numbers.");
        } catch (IndexOutOfBoundsException ex) {
            showError("Index Error", "Invalid display number.");
        }
    }

    private void handleCall() {
        try {
            int index = Integer.parseInt(displayNumberField.getText().trim());
            Gadget g = gadgets.get(index);

            if (g instanceof Mobile) {
                Mobile mobile = (Mobile) g;
                int duration = Integer.parseInt(durationField.getText().trim());
                mobile.makeCall(phoneNumberField.getText(), duration);
            } else {
                showError("Type Error", "Selected gadget is not a Mobile.");
            }

        } catch (NumberFormatException ex) {
            showError("Input Error", "Please enter valid number.");
        } catch (IndexOutOfBoundsException ex) {
            showError("Index Error", "Invalid display number.");
        }
    }

    private void handleDisplayAll() {

        logArea.appendText("=== Display All Gadgets" + System.lineSeparator());

        for (int i = 0; i < gadgets.size(); i++) {

            logArea.appendText("Display Number: " + i + System.lineSeparator());

            Gadget g = gadgets.get(i);

            logArea.appendText(g.toString());
        
        }
        logArea.appendText(System.lineSeparator()+"------------------------"+
        System.lineSeparator());
    }

    private void handleClear() {

        modelField.clear();
        priceField.clear();
        weightField.clear();
        sizeField.clear();
        creditField.clear();
        memoryField.clear();
        phoneNumberField.clear();
        durationField.clear();
        downloadSizeField.clear();
        displayNumberField.clear();
        logArea.clear();
    }

    private void showError(String title, String comment) {

        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(comment);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch();
    }
}

*/





//-------------------------------------------------------------------
//--------------------------------------------------------------------
//----------------------------------------------------------------
//N6
/*
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.util.ArrayList;

public class GadgetShop extends Application {

    private ArrayList<Gadget> gadgets = new ArrayList<>();

    // ===== Fields =====
    private TextField modelField = new TextField();
    private TextField priceField = new TextField();
    private TextField weightField = new TextField();
    private TextField sizeField = new TextField();
    private TextField displayNumberField = new TextField();

    private TextField phoneField = new TextField();
    private TextField creditField = new TextField();
    private TextField durationField = new TextField();

    private TextField memoryField = new TextField();
    private TextField downloadField = new TextField();

    private TextArea logArea = new TextArea();

    @Override
    public void start(Stage stage) {

        GridPane root = new GridPane();
        root.setHgap(20);
        root.setVgap(20);
        root.setPadding(new Insets(20));

        // ================= GENERAL =================
        VBox generalBox = new VBox(8);
        generalBox.setPadding(new Insets(15));
        generalBox.setStyle("-fx-border-color: black; -fx-border-radius: 10;");

        generalBox.getChildren().addAll(
                new Label("General Information"),
                new Label("Model:"), modelField,
                new Label("Price:"), priceField,
                new Label("Weight (g):"), weightField,
                new Label("Size:"), sizeField,
                new Label("Display Number:"), displayNumberField
        );

        Button clearButton = new Button("Clear");
        Button displayButton = new Button("Display All Gadgets");

        HBox generalButtons = new HBox(10, clearButton, displayButton);
        generalBox.getChildren().add(generalButtons);

        // ================= MOBILE =================
        VBox mobileBox = new VBox(8);
        mobileBox.setPadding(new Insets(15));
        mobileBox.setStyle("-fx-border-color: black; -fx-border-radius: 10;");

        mobileBox.getChildren().addAll(
                new Label("Mobile Functions"),
                new Label("Phone Number:"), phoneField,
                new Label("Initial Credit (min):"), creditField,
                new Label("Call Duration (min):"), durationField
        );

        Button addMobileButton = new Button("Add Mobile");
        Button callButton = new Button("Make a Call");

        HBox mobileButtons = new HBox(10, addMobileButton, callButton);
        mobileBox.getChildren().add(mobileButtons);

        // ================= MP3 =================
        VBox mp3Box = new VBox(8);
        mp3Box.setPadding(new Insets(15));
        mp3Box.setStyle("-fx-border-color: black; -fx-border-radius: 10;");

        mp3Box.getChildren().addAll(
                new Label("MP3 Functions"),
                new Label("Initial Memory (MB):"), memoryField,
                new Label("Download Size (MB):"), downloadField
        );

        Button addMP3Button = new Button("Add MP3");
        Button downloadButton = new Button("Download Music");

        HBox mp3Buttons = new HBox(10, addMP3Button, downloadButton);
        mp3Box.getChildren().add(mp3Buttons);

        // ================= OUTPUT =================
        VBox outputBox = new VBox(8);
        outputBox.setPadding(new Insets(15));
        outputBox.setStyle("-fx-border-color: black; -fx-border-radius: 10;");

        logArea.setPrefSize(300, 250);
        outputBox.getChildren().addAll(new Label("Output:"), logArea);

        // ================= ADD TO GRID =================
        root.add(generalBox, 0, 0);
        root.add(mobileBox, 1, 0);
        root.add(mp3Box, 0, 1);
        root.add(outputBox, 1, 1);

        // ==================================================
        // ================= BUTTON LOGIC ===================
        // ==================================================

        clearButton.setOnAction(e -> {
            modelField.clear();
            priceField.clear();
            weightField.clear();
            sizeField.clear();
            displayNumberField.clear();
            phoneField.clear();
            creditField.clear();
            durationField.clear();
            memoryField.clear();
            downloadField.clear();
            logArea.clear();
        });

        displayButton.setOnAction(e -> {
            if (gadgets.size() == 0) {
                logArea.appendText("No gadgets available\n");
                return;
            }

            logArea.clear();
            for (int i = 0; i < gadgets.size(); i++) {
                logArea.appendText("Index " + i + ": " + gadgets.get(i) + "\n");
            }
        });

        addMobileButton.setOnAction(e -> {
            try {
                Mobile mobile = new Mobile(
                        modelField.getText(),
                        Double.parseDouble(priceField.getText()),
                        Integer.parseInt(weightField.getText()),
                        sizeField.getText(),
                        phoneField.getText(),
                        Integer.parseInt(creditField.getText())
                );

                gadgets.add(mobile);
                logArea.appendText("Mobile added successfully\n");

            } catch (Exception ex) {
                logArea.appendText("Error adding mobile\n");
            }
        });

        addMP3Button.setOnAction(e -> {
            try {
                MP3 mp3 = new MP3(
                        modelField.getText(),
                        Double.parseDouble(priceField.getText()),
                        Integer.parseInt(weightField.getText()),
                        sizeField.getText(),
                        Integer.parseInt(memoryField.getText())
                );

                gadgets.add(mp3);
                logArea.appendText("MP3 added successfully\n");

            } catch (Exception ex) {
                logArea.appendText("Error adding MP3\n");
            }
        });

        callButton.setOnAction(e -> {
            try {
                int index = Integer.parseInt(displayNumberField.getText());

                if (index < 0 || index >= gadgets.size()) {
                    logArea.appendText("Invalid gadget index\n");
                    return;
                }

                if (gadgets.get(index) instanceof Mobile) {
                    Mobile mobile = (Mobile) gadgets.get(index);
                    int duration = Integer.parseInt(durationField.getText());
                    mobile.makeCall(duration);
                    logArea.appendText("Call made successfully\n");
                } else {
                    logArea.appendText("Selected gadget is not a Mobile\n");
                }

            } catch (Exception ex) {
                logArea.appendText("Error making call\n");
            }
        });

        downloadButton.setOnAction(e -> {
            try {
                int index = Integer.parseInt(displayNumberField.getText());

                if (index < 0 || index >= gadgets.size()) {
                    logArea.appendText("Invalid gadget index\n");
                    return;
                }

                if (gadgets.get(index) instanceof MP3) {
                    MP3 mp3 = (MP3) gadgets.get(index);
                    int size = Integer.parseInt(downloadField.getText());
                    mp3.downloadMusic(size);
                    logArea.appendText("Music downloaded\n");
                } else {
                    logArea.appendText("Selected gadget is not an MP3\n");
                }

            } catch (Exception ex) {
                logArea.appendText("Error downloading music\n");
            }
        });

        stage.setScene(new Scene(root, 750, 600));
        stage.setTitle("Gadget Shop");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}

// ==========================================================
// ===================== CLASSES ============================
// ==========================================================

class Gadget {
    protected String model;
    protected double price;
    protected int weight;
    protected String size;

    public Gadget(String model, double price, int weight, String size) {
        this.model = model;
        this.price = price;
        this.weight = weight;
        this.size = size;
    }

    public String toString() {
        return model + " | £" + price + " | " + weight + "g | " + size;
    }
}

class Mobile extends Gadget {

    private String phoneNumber;
    private int credit;

    public Mobile(String model, double price, int weight, String size,
                  String phoneNumber, int credit) {
        super(model, price, weight, size);
        this.phoneNumber = phoneNumber;
        this.credit = credit;
    }

    public void makeCall(int duration) {
        if (duration <= credit) {
            credit -= duration;
        }
    }

    public String toString() {
        return super.toString() +
                " | Phone: " + phoneNumber +
                " | Credit: " + credit + "min";
    }
}

class MP3 extends Gadget {

    private int memory;

    public MP3(String model, double price, int weight, String size,
               int memory) {
        super(model, price, weight, size);
        this.memory = memory;
    }

    public void downloadMusic(int size) {
        if (size <= memory) {
            memory -= size;
        }
    }

    public String toString() {
        return super.toString() +
                " | Memory left: " + memory + "MB";
    }
}

*/




