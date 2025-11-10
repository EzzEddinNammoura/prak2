package main;

import gui.HaushaltsroboterAnwendungssystem;
import gui.HaushaltsroboterControll;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
	
	@Override
	public void start(Stage primaryStage) {
		new HaushaltsroboterControll(primaryStage);
	}	
	
	public static void main(String[] args){
		launch(args);
	}
}
