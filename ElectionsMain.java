package application;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class ElectionsMain extends Application  {
	
	@Override
	public void start(Stage primaryStage) {
		ModelElct theModel = new ModelElct();
		AbstractElectionsView theView1 = new ViewElctJavaFX(primaryStage);
		Controller controller1 = new Controller(theModel, theView1);
		AbstractElectionsView theView2 = new ViewElctJavaFX2((new Stage()));
		Controller controller2 = new Controller(theModel, theView2);
	}
	
	public static void main(String[] args) {
		launch(args);
	}
}
