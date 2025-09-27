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

//package declaration
package booksystem;

//imports
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import booksystem.Book.Genre;
import booksystem.Book.Subject;
import java.io.File;
import java.text.SimpleDateFormat;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Optional;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.text.*;
import javafx.scene.shape.Line;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;

//extends Application class
public class MainPage extends Application {

    //creating private instance of BookList using its file constructor
    private File file = new File("booksystem/data.txt");
    private BookList bookList = new BookList(file);
    //override the start method in the Application class
    public void start(Stage primaryStage) throws Exception {

        //Root Pane - BorderPane 
        //creating an instance of BorderPane
        BorderPane mainPane = new BorderPane();

        //HBox for Title - setTop() in BorderPane Section
        //creating an instance of HBox
        HBox hboxTitle = new HBox(0);
        //seting margins and padding for HBox title
        hboxTitle.setPadding(new Insets(15, 3, 0, 30));

        //text for the title and style using font, fontweight and size.
        Text titleText = new Text(0, 0, "Edit Entries");
        titleText.setFont(Font.font("Times New Roman", FontWeight.BOLD, 25));

        //add the text to hbox, add hbox to the mainPane set to the top
        hboxTitle.getChildren().addAll(titleText);
        mainPane.setTop(hboxTitle);

        //Book Input Section - will be setLeft in the BorderPane instance
        GridPane pane = new GridPane();
        //assign padding, horizontal and veritcal gap to the GridPane instance
        pane.setHgap(10);
        pane.setVgap(8);
        pane.setPadding(new Insets(5, 25, 5, 30));
        //adds the GridPane pane to the BorderPane mainPane
        mainPane.setLeft(pane);

        //Input Field (Textfield/Dropdowns) -To be Placed in the GridPane
        //Drop down box for Genre
        ComboBox<Book.Genre> genredropDown = new ComboBox<>(); 
        genredropDown.getItems().setAll(Arrays.asList(Genre.values()));
        genredropDown.setPromptText("Select Genre");

        //Drop down box for subject
        ComboBox<Book.Subject> subjectdropDown = new ComboBox<>(); 
        subjectdropDown.getItems().setAll(Arrays.asList(Subject.values()));
        subjectdropDown.setPromptText("Select Subject");

        //create text labels 
        //add labels to specifc columns and rows to the GridPane pane
        pane.add(new Label("Book Title"), 0, 1);
        pane.add(new Label("Author Name"), 0, 2);
        pane.add(new Label("Publisher"), 0, 3);
        pane.add(new Label("Publishing Date"), 0, 4);
        pane.add(new Label("Page Number"), 0, 5);
        pane.add(new Label("Editor Name"), 0, 6);
        pane.add(new Label("Price"), 0, 7);
        pane.add(new Label("Cover Type"), 0, 8);
        pane.add(new Label("ISBN"), 0, 9);
        pane.add(new Label("Genre"), 0, 10);
        pane.add(new Label("Rating"), 0, 11);
        pane.add(new Label("Subject"), 0, 12);
        pane.add(new Label("Awards"), 0, 13);
        pane.add(new Label("E-Book"), 0, 14);
        pane.add(new Label("Reading Grade"), 0, 15);

        //creates a set of text fields along with prompt text to go with and
        //add to the GridPane pane
        TextField tfBookTitle = new TextField();
        tfBookTitle.setPromptText("Insert Book Title");
        pane.add(tfBookTitle, 1, 1);
        TextField tfAuthorName = new TextField();
        tfAuthorName.setPromptText("Insert Author Name");
        pane.add(tfAuthorName, 1, 2);
        TextField tfPublisher = new TextField();
        tfPublisher.setPromptText("Insert Publisher");
        pane.add(tfPublisher, 1, 3);
        DatePicker tfPublisherDate = new DatePicker();
        tfPublisherDate.setPromptText("Insert Publishing Date");
        pane.add(tfPublisherDate, 1, 4);
        TextField tfPageNumber = new TextField();
        tfPageNumber.setPromptText("Insert Page Number");
        pane.add(tfPageNumber, 1, 5);
        TextField tfEditor = new TextField();
        tfEditor.setPromptText("Insert Editor Name");
        pane.add(tfEditor, 1, 6);
        TextField tfPrice = new TextField();
        tfPrice.setPromptText("Insert Price");
        pane.add(tfPrice, 1, 7);
        TextField tfCover = new TextField();
        tfCover.setPromptText("Insert Cover Type (H/S)");
        pane.add(tfCover, 1, 8);
        TextField tfISBN = new TextField();
        tfISBN.setPromptText("Insert ISBN");
        pane.add(tfISBN, 1, 9);
        TextField tfGenre = new TextField();
        tfGenre.setPromptText("Insert Genre");
        pane.add(genredropDown, 1, 10);
        TextField tfRating = new TextField();
        tfRating.setPromptText("Insert Rating");
        pane.add(tfRating, 1, 11);
        TextField tfSubject = new TextField();
        tfSubject.setPromptText("Select Subject Type");
        pane.add(subjectdropDown, 1, 12);
        TextField tfAwards = new TextField();
        tfAwards.setPromptText("Insert Awards");
        pane.add(tfAwards, 1, 13);
        //create a checkbox for boolean isEBook value
        CheckBox cb = new CheckBox();
        pane.add(cb, 1, 14);
        TextField tfReadingLevel = new TextField();
        tfReadingLevel.setPromptText("Insert Reading Level (0-18)");
        pane.add(tfReadingLevel, 1, 15);

        //hboxButtons instance of HBox is used to place cancel, add
        // and update buttons and will be placed at the very end of grid pane
        //create a new HBox for buttons - reset, add and update
        HBox hboxButtons = new HBox(35);
        //set margins, padding, alignment for hboxButtons
        HBox.setMargin(hboxButtons, new Insets(39));

        //create table (instance is created before the buttons as 
        //the buttons will need to utilize the instance of table)
        TableView<Book> table = new TableView<>();

        //ADD BUTTON
        Button addBookButton = new Button("Add Book");
        //add Button event
        addBookButton.setOnAction(e -> {
            //checks to see if input is valid
            try {
                //if input isn't entered, will throw exception
                if (tfBookTitle.getText().isEmpty() || 
                        tfAuthorName.getText().isEmpty() || 
                        tfPublisher.getText().isEmpty() ||
                        tfPublisherDate.getValue() == null || 
                        tfEditor.getText().isEmpty() || 
                        tfAwards.getText().isEmpty()
                        ||tfCover.getText().isEmpty() ||genredropDown.getValue()
                        == null || subjectdropDown.getValue() == null ||
                        tfRating.getText().isEmpty() ||
                        tfPageNumber.getText().isEmpty()
                        || tfISBN.getText().isEmpty() || 
                        tfReadingLevel.getText().isEmpty() ||
                        tfPrice.getText().isEmpty()) {

                    Alert a = new Alert(AlertType.ERROR);
                    a.setHeaderText("Input Error");
                    a.setContentText("One or more fields are empty!");
                    a.show();

                } else {
                    try {
                        //checks to see if the isbn of a book has already been
                        //entered, if so throws exception
                        for(int i = 0; i < bookList.size(); i++){
                            if (Integer.parseInt(tfISBN.getText()) == 
                                (bookList.get(i).getIsbn())){
                                    throw new Exception();
                            };
                        }
                        if (tfCover.getText().charAt(0) != 'H' &&
                            tfCover.getText().charAt(0) != 'h' &&
                            tfCover.getText().charAt(0) != 'S' && 
                            tfCover.getText().charAt(0) != 's' ||
                            Integer.parseInt(tfReadingLevel.getText()) < 0 ||
                            Integer.parseInt(tfReadingLevel.getText()) > 18){
                                throw new InputMismatchException();
                        }
                        //will parse the string to an integer/double, if it
                        // can't it will throw an exception
                        Integer.parseInt(tfPageNumber.getText()); 
                        Integer.parseInt(tfISBN.getText());
                        Double.parseDouble(tfRating.getText());
                        Double.parseDouble(tfPrice.getText());
                        Integer.parseInt(tfReadingLevel.getText());

                        //constructing a book, using the provided input field
                        //text from the user (parsing the String to char, int or
                        //double if needed)
                        Book book = new Book(tfBookTitle.getText(), 
                            tfAuthorName.getText(), tfPublisher.getText(),
                            new SimpleDateFormat("yyyy-MM-dd").parse(
                            tfPublisherDate.getValue().toString()),
                            tfEditor.getText(), tfAwards.getText(), 
                            tfCover.getText().charAt(0),
                            genredropDown.getValue(), subjectdropDown.getValue(), 
                            Double.parseDouble(tfRating.getText()), 
                            Integer.parseInt(tfPageNumber.getText()), 
                            Integer.parseInt(tfISBN.getText()), cb.isSelected(), 
                            Integer.parseInt(tfReadingLevel.getText()), 
                            Double.parseDouble(tfPrice.getText()));

                        //adds book to table
                        table.getItems().add(book);

                        //prints the bookList to file
                        bookList.writeToFile(file);

                        //refreshes the table to show the book
                        table.refresh();

                        //clears previous entry in the text fields
                        tfISBN.clear();
                        tfBookTitle.clear();
                        tfAuthorName.clear();
                        tfPublisher.clear();
                        genredropDown.setValue(null);
                        tfEditor.clear();
                        tfRating.clear();
                        tfPublisherDate.setValue(null);
                        tfCover.clear();
                        tfPrice.clear();
                        tfAwards.clear();
                        subjectdropDown.setValue(null);
                        cb.setSelected(false);
                        tfPageNumber.clear();
                        tfReadingLevel.clear();

                        //Pop up - confirms the book being added
                        Alert a = new Alert(AlertType.INFORMATION);
                        a.setHeaderText("Confirmed");
                        // set content text and showing
                        a.setContentText("Book Added!");
                        a.show();

                    //catches number format exception if the wrong input values
                    //are entered (ex.string instead of int etc.)
                    } catch (NumberFormatException ex) {
                        Alert a = new Alert(AlertType.ERROR);
                        a.setHeaderText("Input Error");
                        a.setContentText("One or more fields have an invalid" 
                            + "format!");
                        a.show();

                    } catch (InputMismatchException e1){
                        Alert a = new Alert(AlertType.ERROR);
                        a.setHeaderText("Input Error");
                        a.setContentText("One or more fields have an invalid"
                            + "format!");
                        a.show();
                    
                    //catches exception if the book has already been added
                    } catch(Exception e3){
                        Alert ab = new Alert(AlertType.ERROR);
                        ab.setHeaderText("Input Error");
                        ab.setContentText("The book is already added!");
                        ab.show();
                    }
                }
            } catch(Exception ey){
                ey.printStackTrace();
            }
        });

        //reset button: to clear input in text fields while adding or editing
        Button resetButton = new Button("Reset");
        //reset event
        resetButton.setOnAction(e -> {
            //sets add book button to its enabled state
            addBookButton.setDisable(false);

            //clears text fields of user's input
            tfISBN.clear();
            tfBookTitle.clear();
            tfAuthorName.clear();
            tfPublisher.clear();
            genredropDown.setValue(null);
            tfEditor.clear();
            tfRating.clear();
            tfPublisherDate.setValue(null);
            tfCover.clear();
            tfPrice.clear();
            tfAwards.clear();
            subjectdropDown.setValue(null);
            cb.setSelected(false);
            tfPageNumber.clear();
            tfReadingLevel.clear();
            table.getSelectionModel().clearSelection();
        });

        //creates update button
        Button updateBookButton = new Button("Update Book");

        // update button is disabled by default
        updateBookButton.setDisable(true);
        //update button event
        updateBookButton.setOnAction(e -> {
            try {
                //if input isn't entered, will throw exception
                if (tfBookTitle.getText().isEmpty() || 
                    tfAuthorName.getText().isEmpty() || 
                    tfPublisher.getText().isEmpty() ||
                    tfPublisherDate.getValue() == null || 
                    tfEditor.getText().isEmpty() || tfAwards.getText().isEmpty()
                    ||tfCover.getText().isEmpty() || genredropDown.getValue() 
                    == null || subjectdropDown.getValue() == null ||
                    tfRating.getText().isEmpty() || 
                    tfPageNumber.getText().isEmpty()|| 
                    tfISBN.getText().isEmpty() || 
                    tfReadingLevel.getText().isEmpty() || 
                    tfPrice.getText().isEmpty()) {

                        Alert a = new Alert(AlertType.ERROR);
                        a.setHeaderText("Input Error");
                        a.setContentText("One or more fields are empty!");
                        a.show();

                } else {
                    try {
                        //gets selected book
                        Book bookSelected = table.getSelectionModel().
                            getSelectedItem();

                        //checks to see if the isbn of a book has already been
                        //entered, if the book name isnt the same it will throw
                        //an exception
                        if ((Integer.parseInt(tfISBN.getText())==(bookSelected.
                            getIsbn())) && (tfBookTitle.getText().compareTo
                            (bookSelected.getBookName()) != 0)){
                                throw new Exception();
                        }
                        //validates coverType input
                        if (tfCover.getText().charAt(0) != 'H' && 
                            tfCover.getText().charAt(0) != 'h' &&
                            tfCover.getText().charAt(0) != 'S' && 
                            tfCover.getText().charAt(0) != 's' ||
                            Integer.parseInt(tfReadingLevel.getText()) < 0 ||
                            Integer.parseInt(tfReadingLevel.getText()) > 18){

                                throw new InputMismatchException();
                        }

                        //will parse the string to an integer/double, if it 
                        //can't it will throw an exception
                        Integer.parseInt(tfPageNumber.getText());
                        Integer.parseInt(tfISBN.getText());
                        Double.parseDouble(tfRating.getText());
                        Double.parseDouble(tfPrice.getText());
                        Integer.parseInt(tfReadingLevel.getText());

                        //gets the selected book from the table
                        //sets the data fields in the appropriate input section
                        bookSelected.setBookName(tfBookTitle.getText());
                        bookSelected.setAuthor(tfAuthorName.getText());
                        bookSelected.setPublisher(tfPublisher.getText());
                        bookSelected.setDatePublished(new SimpleDateFormat
                            ("yyyy-MM-dd").parse(tfPublisherDate.
                            getValue().toString()));
                        bookSelected.setEditor(tfEditor.getText());
                        bookSelected.setAwards(tfAwards.getText());
                        bookSelected.setCoverType(tfCover.getText().
                            charAt(0));
                        bookSelected.setGenre(genredropDown.getValue());
                        bookSelected.setSubject(subjectdropDown.getValue());
                        bookSelected.setRating(Double.parseDouble(tfRating.
                            getText()));
                        bookSelected.setPageNumber(Integer.parseInt(tfPageNumber
                            .getText()));
                        bookSelected.setIsbn(Integer.parseInt(tfISBN.getText()));
                        bookSelected.setIsEbook(cb.isSelected());
                        bookSelected.setReadingLevel(Integer.parseInt
                            (tfReadingLevel.getText()));
                        bookSelected.setPrice(Double.parseDouble
                            (tfPrice.getText()));
                        table.getSelectionModel().clearSelection();

                        //update button will be set disabled again after user's 
                        //update the book 
                        updateBookButton.setDisable(true);

                        //refresh table to show the change
                        table.refresh();

                        //pop-up to show confirmation of the book being updated
                        Alert a = new Alert(AlertType.INFORMATION);
                        a.setHeaderText("Confirmed");
                        // set content text and showing
                        a.setContentText("Book Updated!");
                        a.show();

                        //writes bookList to a file
                        bookList.writeToFile(file);

                        //clears text fields of user's input
                        tfISBN.clear();
                        tfBookTitle.clear();
                        tfAuthorName.clear();
                        tfPublisher.clear();
                        genredropDown.setValue(null);
                        tfEditor.clear();
                        tfRating.clear();
                        tfPublisherDate.setValue(null);
                        tfCover.clear();
                        tfPrice.clear();
                        tfAwards.clear();
                        subjectdropDown.setValue(null);
                        cb.setSelected(false);
                        tfPageNumber.clear();
                        tfReadingLevel.clear(); 
                        //clears the selected book
                        table.getSelectionModel().clearSelection();

                    //if any field is empty, it will show a pop up
                    } catch (NumberFormatException ex) {
                        Alert a = new Alert(AlertType.ERROR);
                        a.setHeaderText("Input Error");
                        a.setContentText("One or more fields have an invalid"
                            +"format!");
                        a.show();
                        return;
                    } catch (InputMismatchException e1){
                        Alert a = new Alert(AlertType.ERROR);
                        a.setHeaderText("Input Error");
                        a.setContentText("One or more fields have an invalid"
                            + "format!");
                        a.show();
                    
                    }
                    //if the same book has been added, a pop-up will show
                    catch(Exception e2){
                        Alert alert2 = new Alert(AlertType.ERROR);
                        alert2.setHeaderText("Input Error");
                        alert2.setContentText("The book is already added!");
                        alert2.show();
                    }
                }
            } catch(Exception ey){
                ey.printStackTrace();
            }
        });

        //add the add and update buttons to the hboxButtons HBox 
        hboxButtons.getChildren().addAll(addBookButton, updateBookButton);
        //add hboxButtons and cancelButton to the end of the GridPane instance
        pane.add(hboxButtons, 1, 17);
        pane.add(resetButton, 0, 17);

        //Table and Buttons Section - will be placed in an HBox that will 
        //be placed setRight() in BorderPane----Section
        //create Hbox for buttons
        HBox hboxFunctions = new HBox(30);

        //set margins and padding 
        HBox.setMargin(hboxFunctions , new Insets(7));
        hboxFunctions.setPadding(new Insets(44, 550, 0, 58));

        //create vbox for line and set padding
        VBox lineBox = new VBox(5);
        lineBox.setPadding(new Insets(55, 0, 20, 0));
        //create red line for style and set it's stroke width and color
        Line line = new Line(50, 30, 50, 500);
        line.setStrokeWidth(2.0);
        line.setStroke(Color.rgb(165, 0, 0));
        //add the line to the linebox
        lineBox.getChildren().add(line);
        //add lineBox to mainPane
        mainPane.setCenter(lineBox);

        //create delete button
        Button deleteButton = new Button("Delete");
        //set as disabled as default
        deleteButton.setDisable(true);
        //delete button event
        deleteButton.setOnAction(e -> {

            // Create an Alert to confirm the deletion
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText("Are you sure you want to delete this book?");
            alert.setContentText("This action cannot be undone.");
            // Get the user's response
            Optional<ButtonType> result = alert.showAndWait();

            // If the user clicked OK, delete the row
            if (result.isPresent() && result.get() == ButtonType.OK) {
                //get the selected row
                int selected = table.getSelectionModel().getSelectedIndex();
                //table removed selected row using it's index
                table.getItems().remove(selected);
                //clears selected
                table.getSelectionModel().clearSelection();            
                //write bookList to a file
                bookList.writeToFile(file);
                // Clear form fields
                tfISBN.clear();
                tfBookTitle.clear();
                tfAuthorName.clear();
                tfPublisher.clear();
                genredropDown.setValue(null);
                tfEditor.clear();
                tfRating.clear();
                tfPublisherDate.setValue(null);
                tfCover.clear();
                tfPrice.clear();
                tfAwards.clear();
                subjectdropDown.setValue(null);
                cb.setSelected(false);
                tfPageNumber.clear();
                tfReadingLevel.clear();

                //pop-up to show confirmation of the book being deleted
                Alert a = new Alert(AlertType.INFORMATION);
                a.setHeaderText("Confirmed");
                // set content text and showing
                a.setContentText("Book Deleted!");
                a.show();

                //set delete button as disabled again 
                deleteButton.setDisable(true);
            }
        });

        //event when user selects table using mouse event
        table.setOnMouseClicked((MouseEvent event) -> {

            //if the mouse gets clicked in the table area
            if(event.getButton().equals(MouseButton.PRIMARY)){

                //refreshes table
                 table.refresh();
                 //get the selected book
                 Book bookSelected =table.getSelectionModel().getSelectedItem();
                 //sets add button as disabled
                 addBookButton.setDisable(true);
                 //sets update and delete button as enabled
                 updateBookButton.setDisable(false);
                 deleteButton.setDisable(false);

                //if the book selected is not null
                if (bookSelected != null) {
                    //sets the user input fields with the data of selected book
                    tfBookTitle.setText(bookSelected.getBookName());
                    tfAuthorName.setText(bookSelected.getAuthor());
                    tfPublisher.setText(bookSelected.getPublisher());
                    tfPublisherDate.setValue(bookSelected.getDatePublished().
                        toInstant().atZone(ZoneId.systemDefault()).
                        toLocalDate());
                    tfEditor.setText(bookSelected.getEditor());
                    tfAwards.setText(bookSelected.getAwards());
                    tfCover.setText(String.valueOf(bookSelected.getCoverType()));
                    genredropDown.setValue(bookSelected.getGenre());
                    subjectdropDown.setValue(bookSelected.getSubject());
                    tfRating.setText(String.valueOf(bookSelected.getRating()));
                    tfPageNumber.setText(String.valueOf(bookSelected.
                        getPageNumber()));
                    tfISBN.setText(String.valueOf(bookSelected.getIsbn()));
                    cb.setSelected(bookSelected.getIsEbook());
                    tfReadingLevel.setText(String.valueOf(bookSelected.
                        getReadingLevel()));
                    tfPrice.setText(String.valueOf(bookSelected.getPrice()));
                }
            }
        });

        //clear button
        Button clearButton = new Button("Clear All");
        //if the book list's size is less than or equal to 0, clear button will
        // be disabled 
        if(bookList.size() <= 0){
            clearButton.setDisable(true);
        }
        //clear button event
        clearButton.setOnAction(e -> {
            //pop-up to confirm a user wants to clear their list of books
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText("Are you sure you want to clear the list of "
                + "books?");
            alert.setContentText("This action cannot be undone.");
            // Get the user's response
            Optional<ButtonType> result = alert.showAndWait();

            // If the user clicked OK, delete the row
            if (result.isPresent() && result.get() == ButtonType.OK) {
                //clears all the data in the list
                bookList.clear(); 

                //writes bookList to the file
                bookList.writeToFile(file);

                //refreshes table
                table.refresh();

                //clears input field's text (if any)
                tfISBN.clear();
                tfBookTitle.clear();
                tfAuthorName.clear();
                tfPublisher.clear();
                genredropDown.setValue(null);
                tfEditor.clear();
                tfRating.clear();
                tfPublisherDate.setValue(null);
                tfCover.clear();
                tfPrice.clear();
                tfAwards.clear();
                subjectdropDown.setValue(null);
                cb.setSelected(false);
                tfPageNumber.clear();
                tfReadingLevel.clear(); 
                table.getSelectionModel().clearSelection();

                //clear button will be set as disabled afterwards
                clearButton.setDisable(true);

                //pop-up to confirm the books have been cleared
                Alert a = new Alert(AlertType.INFORMATION);
                a.setHeaderText("Confirmed");
                // set content text
                a.setContentText("Books Cleared!");
                a.show();
            }
        });

        //quit button to quit the application -> go to welcome page
        Button backButton = new Button("Back");
        //quit button event
        backButton.setOnAction(e -> { 
            //create an instance of the WelcomePage
            WelcomePage welcome = new WelcomePage(); 
            //open the new window and close the primary stage.
            try {
                welcome.start(new Stage());
                primaryStage.close();
            } catch (Exception e1) {
                e1.printStackTrace();
            }      
        });

        //add search, delete, clear and back button to hboxFunctions HBox.
        hboxFunctions.getChildren().addAll(deleteButton, clearButton,
            backButton);

        //create vbox (for the table and hboxFunctions) and set padding
        //vBox will be placed on setRight in BorderPane
        VBox vBox = new VBox(38);
        vBox.setPadding(new Insets(20, 50, 0, 30));

        //set table size, style and if editable
        table.setMaxSize(400, 600);
        table.setStyle("-fx-selection-bar: grey;");
        table.setEditable(true);

        //creates all the columns for the different data fields, associate with 
        //the data field to the correct column and sets a minimum cell width
        TableColumn<Book, String> bookNameCol = new TableColumn<>("Book Title");
        bookNameCol.setCellValueFactory(new PropertyValueFactory<>("bookName"));
        bookNameCol.setMinWidth(47);

        TableColumn<Book, String> authorCol = new TableColumn<>("Author");
        authorCol.setCellValueFactory(new PropertyValueFactory<>("author"));
        authorCol.setMinWidth(47);

        TableColumn<Book, String> publisherCol = new TableColumn<>("Publisher");
        publisherCol.setCellValueFactory(new PropertyValueFactory<>
            ("publisher"));
        publisherCol.setMinWidth(47);

        TableColumn<Book, String> publisherDateCol = new TableColumn<>
            ("Publisher Date");
        publisherDateCol.setCellValueFactory(new PropertyValueFactory<>
            ("datePublished"));
        publisherDateCol.setMinWidth(47);

        TableColumn<Book, Double> ratingCol = new TableColumn<>("Rating");
        ratingCol.setCellValueFactory(new PropertyValueFactory<>("rating"));
        ratingCol.setMinWidth(47);

        TableColumn<Book, String> editorCol = new TableColumn<>("Editor");
        editorCol.setCellValueFactory(new PropertyValueFactory<>("editor"));
        editorCol.setMinWidth(47);

        TableColumn<Book, Integer> pageNumCol = new TableColumn<>("Page #");
        pageNumCol.setCellValueFactory(new PropertyValueFactory<>
            ("pageNumber"));
        pageNumCol.setMinWidth(47);

        TableColumn<Book, Integer> isbnCol = new TableColumn<>("ISBN");
        isbnCol.setCellValueFactory(new PropertyValueFactory<>("isbn"));
        isbnCol.setMinWidth(47);

        TableColumn<Book, Boolean> isEbookCol = new TableColumn<>("E-Book");
        isEbookCol.setCellValueFactory(new PropertyValueFactory<>("isEbook"));
        isEbookCol.setMinWidth(47);

        TableColumn<Book, Integer> readingLevelCol = new TableColumn<>
            ("Reading Level");
        readingLevelCol.setCellValueFactory(new PropertyValueFactory<>
            ("readingLevel"));
        readingLevelCol.setMinWidth(47);

        TableColumn<Book, String> awardCol = new TableColumn<>("Award");
        awardCol.setCellValueFactory(new PropertyValueFactory<>("awards"));
        awardCol.setMinWidth(47);

        TableColumn<Book, Double> priceCol = new TableColumn<>("Price");
        priceCol.setCellValueFactory(new PropertyValueFactory<>("price"));
        priceCol.setMinWidth(47);

        TableColumn<Book, Character> coverTypeCol = new TableColumn<>
            ("Cover Type");
        coverTypeCol.setCellValueFactory(new PropertyValueFactory<>
            ("coverType"));
        coverTypeCol.setMinWidth(47);

        TableColumn<Book, Genre> genreCol = new TableColumn<>("Genre");
        genreCol.setCellValueFactory(new PropertyValueFactory<>("genre"));
        genreCol.setMinWidth(47);

        TableColumn<Book, Subject> subjectCol = new TableColumn<>("Subject");
        subjectCol.setCellValueFactory(new PropertyValueFactory<>("subject"));
        subjectCol.setMinWidth(47);
        //end of creating columns

        //table adds the columns
        table.getColumns().addAll(bookNameCol, authorCol, publisherCol,
            publisherDateCol, ratingCol, editorCol, pageNumCol, isbnCol,
            isEbookCol, readingLevelCol, awardCol, priceCol, coverTypeCol,
            genreCol, subjectCol);

        //creates ObservableList<Book> of the bookList to insert into table
        ObservableList<Book> books = FXCollections.observableList(bookList.
            getBooks());
        //set the table with the ObservableList<Book> instance books
        table.setItems(books);
        //refresh the table
        table.refresh();

        //Add table and the Hbox to the VBox
        vBox.getChildren().addAll(table, hboxFunctions);
        //Add vBox to BorderPane on the right
        mainPane.setRight(vBox);

        // Create a scene and place it in the stage
        Scene scene = new Scene(mainPane, 800, 600);
        primaryStage.setTitle("Book Inventory System"); // Set the stage title
        primaryStage.setScene(scene); // Place the scene in the stage
        primaryStage.show(); // Display the stage
        primaryStage.setResizable(false);//unresizable
    }
        //main method for ide support
    public static void main(String[] args) {
        launch(args);
    }
}