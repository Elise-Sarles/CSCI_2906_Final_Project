package application;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Badge extends Object {
	String name = "player";
	boolean ison = false;
	
	public Badge() {
		
	}
	
	public Badge(String playername){
		this.name = playername;
	}
	
	public void entername(String playername){
		this.name = playername;
	}
	
	public void puton() {
		this.ison = true;
	}
	
}
