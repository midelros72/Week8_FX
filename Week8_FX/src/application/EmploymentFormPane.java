package application;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

public class EmploymentFormPane extends GridPane {

    public EmploymentFormPane() {
        setAlignment(Pos.CENTER);
        setPadding(new Insets(15));
        setHgap(10);
        setVgap(10);
        setStyle("-fx-border-color: purple;");

        // Create form labels and fields
        Label lblName = new Label("Full Name:");
        TextField tfName = new TextField();

        Label lblEmail = new Label("Email:");
        TextField tfEmail = new TextField();

        Label lblPhone = new Label("Phone:");
        TextField tfPhone = new TextField();

        Label lblPosition = new Label("Position:");
        TextField tfPosition = new TextField();

        Label lblExperience = new Label("Experience (years):");
        TextField tfExperience = new TextField();

        Button btnSend = new Button("Send Application");

        // Add components to grid
        add(lblName, 0, 0);
        add(tfName, 1, 0);
        add(lblEmail, 0, 1);
        add(tfEmail, 1, 1);
        add(lblPhone, 0, 2);
        add(tfPhone, 1, 2);
        add(lblPosition, 0, 3);
        add(tfPosition, 1, 3);
        add(lblExperience, 0, 4);
        add(tfExperience, 1, 4);
        add(btnSend, 1, 5);

        // Button action
        btnSend.setOnAction(e -> System.out.println("Application Sent"));
    }
}
