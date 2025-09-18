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

public class Wearable extends Object {

	boolean ison = false;
	String name;
	
	public Wearable() {	
	}
	public Wearable(String name) {
		this.name = name;
	}
	public void puton() {
		this.ison = true;
	}
	public String objectname() {
		return name;
	}
}
