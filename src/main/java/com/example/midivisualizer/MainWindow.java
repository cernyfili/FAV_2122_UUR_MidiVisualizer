package com.example.midivisualizer;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

import java.io.IOException;

public class MainWindow extends Application {


    @Override
    public void start(Stage stage) throws IOException {

        BorderPane bp = new BorderPane();

        bp.setTop(getTop());
        bp.setLeft(getLeft());
        bp.setRight(getRight());
        bp.setBottom(getBottom());
        bp.setCenter(getCenter());

        Scene scene = new Scene(bp, 700, 550);
        stage.setTitle("Filip Černý - A21B0100P");

        stage.setMinHeight(550);
        stage.setMinWidth(500);

        stage.setScene(scene);
        stage.show();
    }

    private Node getCenter() {
        VBox vb = new VBox(10);

        Button btnLeft = new Button("←");
        Button btnRight = new Button("→");
        Button btnTop = new Button("↑");
        Button btnBottom = new Button("↓");
        String fontSize = "-fx-font-size:30";
        btnLeft.setStyle(fontSize);
        btnRight.setStyle(fontSize);
        btnTop.setStyle(fontSize);
        btnBottom.setStyle(fontSize);

        HBox hbLeftRight = new HBox(70);
        hbLeftRight.getChildren().addAll(
                btnLeft,
                btnRight
        );
        hbLeftRight.setAlignment(Pos.CENTER);

        vb.getChildren().addAll(
                btnTop,
                hbLeftRight,
                btnBottom
        );
        vb.setAlignment(Pos.CENTER);

        return vb;
    }

    private Node getBottom() {
        VBox vbTextarea = new VBox(10);
        vbTextarea.setPadding(new Insets(15));

        Label label = new Label("Orientation of robot and speed:");
        double speed = 5.2;
        String[] orientation = {"NORTH","EAST","SOUTH","WEST"};
        TextArea taSpeedOrientation = new TextArea("orientation: "+orientation[0]+", speed: "+speed+" km/h");
        taSpeedOrientation.setEditable(false);
        taSpeedOrientation.setMaxHeight(50);

        TextArea taWarning = new TextArea("Robot is running");
        taWarning.setMaxHeight(50);
        taWarning.setEditable(false);

        vbTextarea.getChildren().addAll(label,taSpeedOrientation,taWarning);

        return vbTextarea;
    }

    private Node getRight() {
        VBox vb = new VBox(10);

        vb.getChildren().addAll(
                new Button("ON"),
                new Button("OFF"),
                new Button("RESTART")
        );

        vb.setPadding(new Insets(15));
        vb.setAlignment(Pos.CENTER);

        return vb;
    }

    private Node getLeft() {
        VBox vb = new VBox(10);

        VBox vbSensors = new VBox(10);
        vbSensors.getChildren().addAll(
                new Label("Sensors:"),
                new CheckBox("acoustic"),
                new CheckBox("optic"),
                new CheckBox("heat"),
                new CheckBox("pressure"),
                new CheckBox("radar")
        );

        VBox vbPower = new VBox(10);
        RadioButton rb1 = new RadioButton("solar");
        RadioButton rb2 = new RadioButton("battery");
        RadioButton rb3 = new RadioButton("RTG");
        ToggleGroup tg = new ToggleGroup();
        tg.getToggles().setAll(rb1,rb2,rb3);
        rb2.setSelected(true);
        vbPower.getChildren().addAll(new Label("Power source:"),rb1,rb2,rb3);

        vb.getChildren().addAll(vbSensors, vbPower);
        vb.setPadding(new Insets(15));
        vb.setAlignment(Pos.TOP_CENTER);
        vb.setSpacing(10);

        return vb;
    }

    private Node getTop() {
        VBox vb = new VBox(10);

        MenuBar mb1 = new MenuBar();
        MenuBar mb2 = new MenuBar();

        Menu m1 = new Menu("File");
        MenuItem mi1 = new MenuItem("Download data");
        MenuItem mi2 = new MenuItem("Upload data");
        MenuItem mi3 = new MenuItem("Update software");
        Menu m2 = new Menu("Start");
        Menu m3 = new Menu("Stop");
        m1.setOnAction(actionEvent -> Platform.exit());
        m1.getItems().addAll(mi1,mi2,mi3);

        mb1.getMenus().addAll(m1);
        mb2.getMenus().addAll(m2, m3);



        Region spacer = new Region();
        spacer.getStyleClass().add("menu-bar");
        HBox.setHgrow(spacer, Priority.SOMETIMES);
        HBox menubars = new HBox(mb1, spacer, mb2);




        HBox hb = new HBox(10);
        hb.setPadding(new Insets(0,0,0,15));

        int batteryState = 75;
        Label batteryLabel = new Label("Battery: " + batteryState + "%");
        batteryLabel.setWrapText(true);

        double mileage = 120.5;
        Label mileageLabel = new Label("Mileage: " + mileage + "m");
        mileageLabel.setWrapText(true);

        long currentTime = System.currentTimeMillis();
        long time_main = 90;
        int timeHours = (int)(time_main/3600);
        int timeMinutes = (int)(time_main%3600/60);
        int timeSeconds = (int)time_main%3600%60;

        Label timeLabel = new Label(
                String.format("Time ON: %1$02dh:%2$02dm:%3$02ds",timeHours,timeMinutes,timeSeconds)
        );
        timeLabel.setWrapText(true);

        Label stateLabel = new Label("State: ON");
        stateLabel.setWrapText(true);


        vb.setAlignment(Pos.TOP_LEFT);



        hb.getChildren().addAll(batteryLabel,mileageLabel,timeLabel,stateLabel);

        vb.getChildren().addAll(menubars,hb);

        return vb;
    }

    public static void main(String[] args) {
        launch();
    }
}
