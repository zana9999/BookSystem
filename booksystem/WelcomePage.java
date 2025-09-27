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
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.Stage;

//extends Application class
public class WelcomePage extends Application {
    // override the start method in the Application class
    public void start(Stage primaryStage) throws Exception {
        // title for the page
        Text title = new Text(30, 80, "Book Inventory System");
        Font font = Font.font("Times New Roman", FontWeight.BOLD, 
        FontPosture.ITALIC, 35);
        title.setFont(font);
        title.setFill(Color.BLACK);

        // button to go to add page
        Button mainPage = new Button("Edit Entries");

        // button to go to search page
        Button searchPage = new Button("Search");
        // button to quit the application
        Button quit = new Button("Exit System");

        // HBox for button - layout the buttons horizontally
        HBox layout2 = new HBox(10, mainPage, searchPage,quit);
        layout2.setAlignment(Pos.CENTER);

        // VBox for Button + Title, setting padding for the vbox
        VBox layout = new VBox(20, title, layout2);
        layout.setAlignment(Pos.CENTER);
        layout.setId("layout");

        // Create a scene and place it in the stage
        Scene scene = new Scene(layout, 550, 300);
        primaryStage.setScene(scene);
        primaryStage.show(); // Display the stage

        // create event for quit button.
        // Clicking exit system result to quit the application completely
        quit.setOnAction(e -> {
            // Pop-up confirming the user wants to quit the application
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Quit");
            alert.setHeaderText("You're about to quit the system");
            alert.setContentText("Press OK for confirmation");
            // If the user clicked OK, quit the application
            if (alert.showAndWait().get() == ButtonType.OK) {
                 primaryStage.setOnCloseRequest(event -> {
                    event.consume();
                });
                primaryStage.close(); // closing the stage
            }
        });

        // create event for add button.
        // Clicking "Edit Entries" button to direct to main page
        mainPage.setOnAction(e -> {
            // Direct user to the mainPage
            MainPage add = new MainPage();
            try {
                add.start(new Stage());
            } catch (Exception e1) {
                e1.printStackTrace();
            }
             primaryStage.close();

        });
        
        // create event for search button.
        // Clicking "Search Button" button to direct to search page
        searchPage.setOnAction(e -> {
            // Direct user to the mainPage
            SearchBook search = new SearchBook ();
            try {
                search.start(new Stage());
            } catch (Exception e1) {
                e1.printStackTrace();
            }
             primaryStage.close();

        });
    }

    // main method to launch the application
    public static void main(String[] args) {
        launch(args);
    }
}