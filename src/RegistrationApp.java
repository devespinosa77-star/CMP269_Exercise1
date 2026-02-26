import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class RegistrationApp extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		GridPane grid = new GridPane();
		grid.setPadding(new Insets(20));
		grid.setVgap(10);
		grid.setHgap(10);
		
		// Create Labels
		Label nameLabel = new Label("Student Name: ");
		Label courseLabel = new Label("Course Code: ");
		Label statusLabel = new Label();
		
		// Create TextField
		TextField nameField = new TextField();
		
		// Create ComboBox for courses
		ComboBox<String> courseBox = new ComboBox<>();
		courseBox.getItems().addAll("CMP 269","CMP 167", "CMP 232", "CMP 334");
		courseBox.setPromptText("Select Course");
		
		// Create Register Button
		Button registerButton = new Button("Register");
		
		// Lambda expression for button click
		registerButton.setOnAction(e -> {
			String name = nameField.getText();
			String course = courseBox.getValue();
			
			if (name.isEmpty() || course == null) {
				statusLabel.setText("Please enter your name and select a course.");
			} else {
				statusLabel.setText("Registration Successfull for "
						+ name + " in " + course + "!");
			}
		});
		
		// Add components to GridPane
		grid.add(nameLabel, 0, 0);
		grid.add(nameField, 1, 0);
		
		grid.add(courseLabel, 0, 1);
		grid.add(courseBox, 1, 1);
		
		grid.add(registerButton, 1, 2);
		
		grid.add(statusLabel, 0, 3, 2, 1);
		
		Scene scene = new Scene(grid, 400, 250);
		primaryStage.setTitle("Lehman Course Registration");
		primaryStage.setScene(scene);
		primaryStage.centerOnScreen();
		primaryStage.toFront();
		primaryStage.show();
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
