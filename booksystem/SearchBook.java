/*
 * @author Sattar, Farzana
 * @author Do, Anh
 * @author Dubicki, Damian
 * 
 * Application: Book Inventory System
 * Object Oriented Programming 2 - Java Final Project
 * Professor: Hosein Marzi
 * Course: PROG24178
 * Submission Date: March 31, 2023
 */

// package declaration
package booksystem;

//imports
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.RadioButton;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.text.*;
import javafx.scene.shape.Line;
import javafx.scene.paint.Color;

// extends Application class
public class SearchBook extends Application {

    // creating private instance of BooList
    private BookList bookList = new BookList("booksystem/data.txt");

    // override the start method in the Application
    public void start(Stage primaryStage) {

        // create VBox to layout the title and line
        // creating instance of the VBox
        VBox searchPane = new VBox();

        // create Title text and apply style using static font method
        Text searchTitleText = new Text(0, 0, "Search for Books");
        searchTitleText.setFont(Font.font("Times New Roman", 
        FontWeight.BOLD,25));

        // adding horizontal line for stylistic purposes
        Line searchLine = new Line(20, 100, 500, 100);
        searchLine.setStrokeWidth(2.0);
        searchLine.setStroke(Color.rgb(165, 0, 0));

        // add title to vbox and add vbox to grid
        searchPane.getChildren().addAll(searchTitleText, searchLine);

        // create box to hold text and radio buttons
        HBox hboxCriteria = new HBox(10);

        // apply margin and padding
        HBox.setMargin(hboxCriteria, new Insets(7));
        hboxCriteria.setPadding(new Insets(10, 12, 3, 0));

        // create text and apply font
        Text criteriaText = new Text(0, 0, "Search By: ");
        criteriaText.setFont(Font.font("Times New Roman", 18));

        // create radio buttons - ToggleGroup allows the selection of one radio
        ToggleGroup radioButton = new ToggleGroup();

        // creating buttons
        RadioButton r1 = new RadioButton();
        RadioButton r2 = new RadioButton();
        RadioButton r3 = new RadioButton();

        // set the radio button's toggle group
        r1.setToggleGroup(radioButton);
        r1.setSelected(true); // shows as selected as a default option
        r2.setToggleGroup(radioButton);
        r3.setToggleGroup(radioButton);

        // adding all the nodes - text, radio buttons, and labels to the HBox
        hboxCriteria.getChildren().addAll(criteriaText, r1, 
            new Label("Title"), r2, new Label("Author"), 
            r3, new Label("ISBN"));

        // adding hboxCriteria into the searchPane VBox
        searchPane.getChildren().add(hboxCriteria);

        // create new Hbox to hold the text field
        HBox hboxSearch = new HBox(20);

        // setting the margins and padding
        HBox.setMargin(hboxSearch, new Insets(7));
        hboxSearch.setPadding(new Insets(17, 12, 20, 0));

        // creating the text field
        TextField searchTf = new TextField();

        // setting the column count and the prompt text
        searchTf.setPrefColumnCount(30);
        searchTf.setPromptText("Search");

        // creating listview table to show books in the system using getBooks().
        ListView<Book> lv = new ListView<>();

        // creating button for searching purposes
        Button searchButton2 = new Button("Search");

        // setting event for the search button
        searchButton2.setOnAction(e -> {
            try {
                // if the search textfield or radio buttons are empty
                if (searchTf.getText().isEmpty() 
                    || radioButton.getSelectedToggle() == null) {
                        // alert message will pop up
                        Alert a = new Alert(AlertType.ERROR);
                        a.setHeaderText("Input Error");
                        a.setContentText("No Input Entered!");
                        a.show();
                        searchTf.clear();
                } else {
                    // if title button is selected
                    if (r1.isSelected()) {
                        // get title of the book from user's input in textfield
                        BookList bl = bookList.findBookByTitle(
                            searchTf.getText());
                        // clear the listview when searching for the book
                        lv.getItems().clear();
                        for (int i = 0; i < bl.size(); i++) {
                            // add the book into the listview
                            lv.getItems().add(bl.get(i));
                            // refreshes the listview to show the book
                            lv.refresh();
                        }
                        // check if there's no match
                        if (bl.size() <= 0) {
                            // pop-up shows if there's no book match the keyword
                            Alert a = new Alert(AlertType.ERROR);
                            a.setHeaderText("Input Error");
                            a.setContentText("No Books Match the Keyword: " + 
                                searchTf.getText());
                            a.show();
                            searchTf.clear(); // clear input field
                        }
                        // set the radio button to false
                        r1.setSelected(false);

                    } else if (r2.isSelected()) { // author button is selcected
                        // find book by author name
                        BookList bl = bookList.findBookByAuthor(
                            searchTf.getText());
                        //creates ObservableList<Book> to insert into table
                        lv.getItems().clear();
                        for (int i = 0; i < bl.size(); i++) {
                            // add the book into the listview
                            lv.getItems().add(bl.get(i));
                            // refreshes the listview to show the book
                            lv.refresh();
                        }
                        // check if there's no match
                        if (bl.size() <= 0) {
                            // an alert message will pop up
                            Alert a = new Alert(AlertType.ERROR);
                            a.setHeaderText("Input Error");
                            a.setContentText("No Books Match the Keyword: " + 
                                searchTf.getText());
                            a.show();
                            searchTf.clear(); // clear the textfield input
                        }
                        r2.setSelected(false); //set radio button to false

                        // if the ISBN radio button is selected
                    } else if (r3.isSelected()) {
                        // cast string input to integer to find the ISBN numbers
                        int index = Integer.parseInt(searchTf.getText());
                        Book book = bookList.findBookByISBN(index);
                        // clear the listview when searching for the book
                        lv.getItems().clear();
                        // check if the bookname is not null
                        if (book.getBookName() != null) {
                            lv.getItems().add(book); //add book to the listview
                        }
                        r3.setSelected(false); //set radio button to false

                        // if there's no match
                        if (book.getBookName() == null) {
                            // an alert message will pop
                            Alert a = new Alert(AlertType.ERROR);
                            a.setHeaderText("Input Error");
                            a.setContentText("No Books Match the Keyword: " + 
                                searchTf.getText());
                            a.show();
                            searchTf.clear(); //clear textfield inpuy
                        }
                        r3.setSelected(false); //set radio button to false
                    }
                }
                // //catch number format exception if wrong input values entered
                // (ex.string instead of int etc.)
            } catch (NumberFormatException ex) {
                Alert a = new Alert(AlertType.INFORMATION);
                a.setHeaderText("Input Error");
                a.setContentText("Please enter a valid input");
                a.show();
                searchTf.clear();// clear the textfield input from the user
            }

            // set size of the listview and enable users to select multiple rows
            lv.setPrefSize(250, 550);
            lv.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        });

        // create button to cancel the function
        Button searchCancelButton = new Button("Reset");
        searchCancelButton.setOnAction(e -> {
            searchTf.clear(); // clear input field if cancel button is clicked
        });

        // create button to return to the main page
        Button backButton = new Button("Back");
        backButton.setOnAction(e -> {
            WelcomePage welcomeProgram = new WelcomePage(); //send user to main
            primaryStage.close(); // close the searchPage
            try {
                welcomeProgram.start(new Stage());
            } catch (Exception e1) {
            }

        });

        // adding the text field to the search HBox and adding buttons
        hboxSearch.getChildren().addAll(searchTf, 
            searchButton2, searchCancelButton, backButton);
        searchPane.getChildren().add(hboxSearch);
        searchPane.getChildren().add(lv);
        searchPane.setPadding(new Insets(35, 35, 10, 35));

        // Create a scene and place it in the stage
        Scene scene = new Scene(searchPane, 800, 600);
        searchPane.setId("searchPage");
        primaryStage.setTitle("Book Inventory System"); // Set stage title
        primaryStage.setScene(scene); // Place the scene in the stage
        primaryStage.show(); // Display the stage
        primaryStage.setResizable(false);
    }

    public static void main(String[] args) {
        launch(args);
    }
}