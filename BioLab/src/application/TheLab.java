
package application;


import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.input.KeyCode;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;



public class TheLab extends Application{
	public static BorderPane pane = new BorderPane();
	public static TextArea ta = new TextArea();
	public static GridPane controls = new GridPane(); 
	public static GridPane buttons = new GridPane(); 
	public static Scene scene;
	public static int panenumber = 0;
	public static int passnumber = 0;
	public static int exit = 0;
	static player player = new player();
	static Badge Badge = new Badge();
	static Wearable Shoes = new Wearable("Shoes");
	static Wearable SafetyGlass = new Wearable("Safety Glasses");
	static Wearable LabCoat = new Wearable("Lab Coat");
	static Removable drinks = new Removable();
	static Removable food = new Removable();
	static Removable cigarettes = new Removable();
	static Removable makeup = new Removable();
	static int shelfnumber = 1;
	static boolean chem = false;
	static boolean bins = false;
	static boolean clean = false;
	static boolean desk = false; 
	static int onoff = 1;
	static boolean b = false;
	static boolean r = false;
	static boolean g = false;
	static boolean bl = false;
	static boolean y = false;
	static boolean w = false;
	
	public void start(Stage primaryStage) throws Exception {
		
		Image image = null;
		try {
			image = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Welcome.png"));
		} catch (FileNotFoundException ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		ImageView imageView = new ImageView(image);
		pane.setTop(imageView);
		ta.setStyle("-fx-background-color: #333333; -fx-control-inner-background: #333333; -fx-text-fill: #FFFFFF; -fx-font-family: 'Times New Roman'; -fx-font-size: 16px; -fx-font-weight: bold;");
		ta.setEditable(false);
		ta.setText("Place enter to play we will tell you what buttons to press. \n Remeber when ever you press enter to end up at the Lab Door");
		Button a = new Button("A");
		Button b = new Button("B");
		Button c = new Button("C");
		Button d = new Button("D");
		Button e = new Button("E");
		buttons.add(a, 0, 0);
		buttons.add(b, 0, 1);
		buttons.add(c, 0, 2);
		buttons.add(d, 0, 3);
		buttons.add(e, 0, 4);
		controls.add(ta, 0, 0);
		controls.add(buttons, 1, 0);
		buttons.setStyle("-fx-background-color: #333333;");
		controls.setStyle("-fx-background-color: #333333;");
		pane.setBottom(controls);
		scene = new Scene(pane, 700, 800);
		
		///Button controls
		scene.setOnKeyPressed(event -> {
			if (event.getCode() == KeyCode.ENTER) {
				System.out.println("Enter key pressed!");
		        player.putdown();
		        if(exit == 2) {
		        	removeNodeAt(controls, 1, 0);
					controls.add(buttons, 1, 0);
		        	inLab();
		        }else {
					try {
						gamestart();
					} catch (Exception ex) {
						ex.printStackTrace();
					}
		        }
			}
		      
		});
		a.setOnAction(event -> {
            System.out.println("A Button clicked!");
            if(panenumber == 1){
            	if(player.isdress()) {
    				inLab();
    			}else {
    				System.out.println("You are not ready to enter the Lab the door stays shut before you.");
    				passnumber = 1;
    				gamestart();
    			}
            }else if(panenumber == 2){
            	//cleaning
            	Cleaning();
            }else if(panenumber == 3) {
            	player.pickup(LabCoat);
            	ta.setText("You hold a Lab Coat Put on (E)\nAny other button will put it down");
            	panenumber = 4;
            	passnumber = 2;
            	
            }else if(panenumber == 4) {
            	player.putdown();
				dressing();
            }else if(panenumber == 5){
            	//Drinks
            	if(drinks.istrashed() == false) {
	            	player.pickup(drinks);
	            	ta.setText("You are holding some sort of drink. It doesnt matter as no drinks should be in the Lab. \nStep out if you need to. Throw Away? (E)");
	            	passnumber = 2;
            	}
            }else if(panenumber == 6){
            	inLab();
            	
        	}else if(panenumber == 7) {
            	
        }
        });
		b.setOnAction(event -> {
            System.out.println("B Button clicked!");
            if(panenumber == 1){
            	dressing();
            }else if(panenumber == 2){
            	//Chemical shelf
            	if(player.howfull()==4) {
            		Shelf();
            	}else {
            		inLab();
            		ta.appendText("\nCan not use the lab untill it is clean.");
            	}
            }else if(panenumber == 3) {
            	player.pickup(Shoes);
            	ta.setText("You hold a pair of Shoes Put on (E) \nAny other button will put it down");
            	panenumber = 4;
            	passnumber = 3;
            	
            }else if(panenumber == 4) {
            	player.putdown();
				dressing();
            }else if(panenumber == 5){
            	//Food
            	if(food.istrashed() == false) {
	            	player.pickup(food);
	            	ta.setText("You are holding some food item. \nIt doesnt matter what type none is allowed in the Lab Throw Away? (E)");
	            	passnumber = 3;
            	}
            }else if(panenumber == 6){
            	
        	}else if(panenumber == 7) {
            	
        }
        });
		c.setOnAction(event -> {
            System.out.println("C Button clicked!");
            // Add more logic here
            if(panenumber == 2){
            	//Desk
            	if(player.howfull()==4) {
            		Desk();
            	}else {
            		inLab();
            		ta.appendText("\nCan not use the lab untill it is clean.");
            	}
            }else if(panenumber == 3) {
            	player.pickup(SafetyGlass);
            	ta.setText("You hold a pair of Safety Glasses. Put on (E)\nAny other button will put it down");
            	panenumber = 4;
            	passnumber = 4;
            	
            }else if(panenumber == 4) {
            	player.putdown();
				dressing();
            }else if(panenumber == 5){
            	//Cigarettes
            	if(cigarettes.istrashed() == false) { 
	            	player.pickup(cigarettes);
	            	ta.setText("You are holding a pack of cigarettes. \nThis and no other tabcoo product are allowed in the Lab Throw Away? (E)");
	            	passnumber = 4;
            	}
            }else if(panenumber == 6){
            	
            }else if(panenumber == 7) {
            	
            }
            
          
        });
		d.setOnAction(event -> {
            System.out.println("D Button clicked!");
            if(panenumber == 2){
            	//Bins
            	if(player.howfull()==4) {
            		Bins();
            	}else {
            		inLab();
            		ta.appendText("\nCan not use the lab untill it is clean.");
            	}
            }else if(panenumber == 3) {
            	player.pickup(Badge);
            	ta.setText("You hold a ID Badge Put on (E)\nAny other button will put it down");
            	panenumber = 4;
            	passnumber = 5;
            	
            }else if(panenumber == 4) {
            	player.putdown();
				dressing();
            }else if(panenumber == 5){
            	//makeup
            	if(makeup.istrashed() == false) {
	            	player.pickup(makeup);
	            	ta.setText("You are holding some sort of make-up product. \nYou shouldn't apply make up will in the Lab Throw Away? (E)");
	            	passnumber = 5;
            	}
            }else if(panenumber == 6){
            	
            }else if(panenumber == 7) {
            	
            }
        });
		e.setOnAction(event -> {
            System.out.println("E Button clicked!");
            if(panenumber == 4) {
            	player.puton();
            	
            	if(passnumber == 2){ /// Lab Coat
            		LabCoat.puton();
            		dressing();
            		
            	}else if(passnumber == 3) {/// Shoes
            		Shoes.puton();
            		dressing();
            		
            	}else if(passnumber == 4) { /// Safety glasses
            		SafetyGlass.puton();
            		dressing();
            		
            	}else if(passnumber == 5) { ///badge
            		Badge.puton();
            		dressing();
            	}
            }else if(panenumber == 5){
            	
	            	if(passnumber == 2){ /// drinks
	            		player.throwaway();
	            		drinks.throwaway();
	            		Cleaning();
	            		
	            	}else if(passnumber == 3) {/// food
	            		player.throwaway();
	            		food.throwaway();
	            		Cleaning();
	            		
	            	}else if(passnumber == 4) { /// Cigarettes
	            		player.throwaway();
	            		cigarettes.throwaway();
	            		Cleaning();
	            		
	            	}else if(passnumber == 5) { ///makeup
	            		player.throwaway();
	            		makeup.throwaway();
	            		Cleaning();
	            	}
            	}else if(panenumber == 7) {
    		    	if( onoff == 1) {
    		    		onoff = 0;
    		    		desk = true;
    		    		ta.setText("Hotplate off!");
    		    	}else if(onoff == 0) {
    		    		onoff = 1;
    		    		desk = false;
    		    		ta.setText("Hotplate on!");
    		    	}
            }
        });
		///// https://www.flaticon.com/free-icons/chemistry%20Chemistry%20icons%20created%20by%20Bamicon
		Image Icon = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\laboratory.png"));
		primaryStage.getIcons().add(Icon);
		/// Stage set up.
		primaryStage.setTitle("Bio Lab"); 
		primaryStage.setScene(scene); //
		primaryStage.show();
	}
	
	public static void main(String[] args) {
	    launch(args);
	  }
	///First pane of the games
	public static void gamestart(){
		panenumber = 1;
		exit = 1;
		pane.setTop(null);
		Image image = null;
		try {
			image = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Door.png"));
		} catch (FileNotFoundException ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		ImageView imageView = new ImageView(image);
		pane.setTop(imageView);
		ta.setText("There is a door to you right and a table by it. \n Inspect the door? (A) \n Inspect the Table? (B)");
		if (passnumber == 1) {
			ta.appendText("\nYou are not ready to enter the Lab the door stays shut before you.");
			passnumber = 0;
		}
	}
	// Third pane of the game. 
	public static void inLab() {
		exit = 0;
		panenumber = 2;
		pane.setTop(null);
		Image image = null;
		try {
			image = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\lab.png"));
		} catch (FileNotFoundException ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		ImageView imageView = new ImageView(image);
		pane.setTop(imageView);
		if((desk == true) && (chem == true) && (bins == true) &&(clean == true)) {
			panenumber = 9;
			ta.setText("You are ready to enter the Real Lab \nThanks for playing!");
			
		}else {
			ta.setText("The Door opens to the LAB \nThe Lab is a mess! The Area must b e clean before you work Start Cleaning? (A)\nThere is a Chemical shelf. Check it out? (B)\nThere is a There is Equment on the Desk. Check it out? (C)\nThere are two bins in the back. Check it out? (D)");
			System.out.println("The door opened");
			System.out.println("The Lab is a mess! The Area must b e clean before you work Start Cleaning? (A)");
			System.out.println("There is a Chemical shelf. Check it out? (B)");
			System.out.println("There is a There is Equment on the Desk. Check it out? (C)");
			System.out.println("There are two bins in the back. Check it out? (D)");
		}
	}
	/// Second pane of the game
	public static void dressing() {
		panenumber = 3;
		Image tab = null;
		Image sh = null;
		Image la = null; 
		Image gl = null;
		Image ba = null;
		if((player.isdress() == true) && Badge.ison == true) {
			ta.setText("The table is made of old wood but still sturdy\n(Remeber to press enter to head back to the Lab door)");
			panenumber = 0;
		}else {
			ta.setText("The table is made of old wood but still sturdy. What is on it is more important though. \n(Remeber to press enter to head back to the Lab door)");
		}
		try {
			tab = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Tabletop.jpg"));
			sh = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Shoes.png"));
			la = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Coat.png"));
			gl = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Glasses.png"));
			ba = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Badge.png"));
			
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		ImageView Viewtab = new ImageView(tab);
		ImageView Viewsh = new ImageView(sh);
		ImageView Viewla = new ImageView(la);
		ImageView Viewgl = new ImageView(gl);
		ImageView Viewba = new ImageView(ba);
		Viewtab.setFitWidth(700); 
	    Viewtab.setFitHeight(600);
	    Viewsh.setFitWidth(120);
	    Viewsh.setFitHeight(120);
	    Viewla.setFitWidth(300);
	    Viewla.setFitHeight(300);
	    Viewgl.setFitWidth(100);
	    Viewgl.setFitHeight(100);
	    Viewba.setFitWidth(100);
	    Viewba.setFitHeight(100);
	    GridPane items = new GridPane();
	    if(LabCoat.ison == false) {
			System.out.println("A loose-fitting, knee-length, lightweight coat also known as a lab coat. (A)");
			ta.appendText("\nA loose-fitting, knee-length, lightweight coat also known as a lab coat. (A)");
			items.add(Viewla, 1, 0);
		}
		if(Shoes.ison == false) {
			System.out.println("Closed toed shoes a footwear that fully covers and protects the entire toe area of the foot.(B)");
			ta.appendText("\nClosed toed shoes a footwear that fully covers and protects the entire toe area of the foot.(B)");
			items.add(Viewsh, 0, 0);
		}
		if(SafetyGlass.ison == false) {
			System.out.println("Toughened glasses for protecting the eyes. (C)");
			ta.appendText("\nToughened glasses for protecting the eyes. (C)");
			items.add(Viewgl, 2, 0);
		}
		if(Badge.ison == false) {
			System.out.println("An ID badge stating you are authozied to be in the Lab.(D)");
			ta.appendText("\nAn ID badge stating you are authozied to be in the Lab.(D)");
			items.add(Viewba, 3, 0);

		}
		
		StackPane tabletop = new StackPane();
		tabletop.getChildren().addAll(Viewtab,items);
		pane.setTop(tabletop);
	}
	
	public static void Cleaning() {
		panenumber = 5;
		exit = 2;
		if((drinks.istrashed() == true) && (food.istrashed() == true) && (cigarettes.istrashed() == true) && (makeup.istrashed() == true)){
			clean = true;
		}
		if (clean == true){
			ta.setText("Lab clean!");
			
		}else {
			ta.setText("There are serveral things that cannot being in the lab please remove them.");
			if(drinks.istrashed() == false) {
				ta.appendText("\nDrinks(A)");
			}
			if(food.istrashed() == false) {
				ta.appendText("\nFood(B)");
			}
			if(cigarettes.istrashed() == false) {
				ta.appendText(" \nCigarettes(C)");
			}
			if(makeup.istrashed() == false) {
				ta.appendText("\nMake-up(D)");
			}
		}
	}

 	public static void Shelf() {
		panenumber = 6;
		exit = 2;
		/// The other self image
		Image image = null;
		try {
			image = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\shelf.jpg"));
		} catch (FileNotFoundException ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		ImageView imageView = new ImageView(image);
		imageView.setFitWidth(700); 
		imageView.setFitHeight(600);
		StackPane shelf = new StackPane();
		shelf.getChildren().addAll(imageView);
		pane.setTop(shelf);
		if (chem == true){
			ta.setText("Shelf Organized!");
		}else {
			/// Creating the array of hazards
			Hazard[] hazards = new Hazard[6];
			hazards[0] = new Hazard(1);
			hazards[1] = new Hazard(2);
			hazards[2] = new Hazard(3);
			hazards[3] = new Hazard(4);
			hazards[4] = new Hazard(5);
			hazards[5] = new Hazard(6);
			List<Hazard> hazardList = Arrays.asList(hazards);
			Collections.shuffle(hazardList);
			GridPane chems = new GridPane();
			int count = 0;
			List<Integer> shuffledIds = new ArrayList<>();
			for (Object obj : hazardList) {
			    Hazard hazard = (Hazard) obj;
			    if (hazard != null) {
			        shuffledIds.add(hazard.getID());
			        ImageView View = new ImageView(hazard.display());
			        View.setFitWidth(100); 
				    View.setFitHeight(100);
			        chems.add(View, count, 0);
			        count = count + 1;
			        
			    }
			}
			/// putting up the images
			shelf.getChildren().addAll(chems);
			
			// Generate 3 random incorrect options
			List<List<Integer>> options = new ArrayList<>();
			options.add(new ArrayList<>(shuffledIds)); // correct order
	
			for (int i = 0; i < 3; i++) {
			    List<Integer> option = new ArrayList<>(shuffledIds);
			    do {
			        Collections.shuffle(option);
			    } while (option.equals(shuffledIds) || options.contains(option));
			    options.add(option);
			}
	
			// Shuffle options so correct answer isn't always first
			Collections.shuffle(options);
	
			// Display options
			System.out.println("Pick the correct order of hazard IDs:");
			ta.setText("Pick the correct order of hazard IDs: \n1 - Corrosive\r\n2 - Toxic\r\n3 - Flammable\r\n4 - Bio hazard\r\n5 - Explosive\r\n6 - Radiation\n");
			if(shelfnumber == 7) {
				ta.appendText("\nIncorrect try again with this new one!\n");
				shelfnumber = 1;
			}
			for (int i = 0; i < options.size(); i++) {
			    System.out.println((i + 1) + ": " + options.get(i));
			    if(i ==0) {
			    	ta.appendText(options.get(i) + "(A)\n");
			    }else if(i ==1) {
			    	ta.appendText(options.get(i) + "(B)\n");
			    }else if(i ==2) {
			    	ta.appendText(options.get(i) + "(C)\n");
			    }else if(i ==3) {
			    	ta.appendText(options.get(i) + "(D)\n");
			    }
			}
			ta.appendText("Head back to the lab (E)");
			GridPane newbuttons = new GridPane();
			Button a = new Button("A");
			Button b = new Button("B");
			Button c = new Button("C");
			Button d = new Button("D");
			Button e = new Button("E");
			newbuttons.add(a, 0, 0);
			newbuttons.add(b, 0, 1);
			newbuttons.add(c, 0, 2);
			newbuttons.add(d, 0, 3);
			newbuttons.add(e, 0, 4);
			
			a.setOnAction(event -> {
				// Check answer if A is chosen
				if (options.get(0).equals(shuffledIds)) {
				    System.out.println("Correct!");
				    ta.setText("Thats Correct!");
				    chem = true;
				    
				} else {
				    System.out.println("Incorrect. The correct order was: " + shuffledIds);
				    shelfnumber = 7;
				    Shelf();
				}
				
			});
			b.setOnAction(event -> {
				// Check answer if C=B is chosen
				if (options.get(1).equals(shuffledIds)) {
				    System.out.println("Correct!");
				    ta.setText("Thats Correct!");
				    chem = true;
				} else {
				    System.out.println("Incorrect. The correct order was: " + shuffledIds);
				    shelfnumber = 7;
				    Shelf();
				}
	
			});
			c.setOnAction(event -> {
				// Check answer if C is chosen
				if (options.get(2).equals(shuffledIds)) {
				    System.out.println("Correct!");
				    ta.setText("Thats Correct!");
				    chem = true;
				} else {
				    System.out.println("Incorrect. The correct order was: " + shuffledIds);
				    shelfnumber = 7;
				    Shelf();
				}
			});
			d.setOnAction(event -> {
				// Check answer if D is chosen
				if (options.get(3).equals(shuffledIds)) {
				    System.out.println("Correct!");
				    ta.setText("Thats Correct!");
				    
				} else {
				    System.out.println("Incorrect. The correct order was: " + shuffledIds);
				    shelfnumber = 7;
				    Shelf();
				}
				
			});
			e.setOnAction(event -> {
				removeNodeAt(controls, 1, 0);
				controls.add(buttons, 1, 0);
				inLab();
			});
			
			removeNodeAt(controls, 1, 0);
			controls.add(newbuttons, 1, 0);
			
		}
	}
	
	public static void Desk(){
		exit = 2;
		panenumber = 6;

		Image image = null;
		try {
			image = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\thingsinalab.png"));
		} catch (FileNotFoundException ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		ImageView imageView = new ImageView(image);
		imageView.setFitWidth(700); 
		imageView.setFitHeight(600);
		StackPane desktop = new StackPane();
		desktop.getChildren().addAll(imageView);
		pane.setTop(desktop);

		if (desk == true){
			ta.setText("Items already checked");
		}else {
			ta.setText("There are servarl items on the desk. Find the hotplate and check to see if it is off.");
			Image hotplate = null;
			try {
				hotplate = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\hotplate.png"));
			} catch (FileNotFoundException ex) {
				// TODO Auto-generated catch block
				ex.printStackTrace();
			}
			ImageView hot = new ImageView(hotplate);	    
			hot.setFitWidth(240);
		    hot.setFitHeight(140);
			Button plate = new Button();
			plate.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;-fx-border-width: 0; -fx-background-radius: 0;");
		    plate.setGraphic(hot);


		    desktop.getChildren().addAll(plate);
		    StackPane.setAlignment(plate, Pos.TOP_RIGHT); 
		    plate.setTranslateX(-30);
		    plate.setTranslateY(90);
		    plate.setOnAction(event -> {
		    	if( onoff == 1) {
		    		System.out.print("Hotplate on. Turn it off? (E)");
		    		ta.appendText("\nHotplate on. Turn it off? (E)");
		    		panenumber = 7;
		    	}else if(onoff == 0) {
		    		System.out.print("Hotplate off. Turn it on? (E)");
		    		ta.appendText("\nHotplate off. Turn it on? (E)");
		    		panenumber = 7;
		    	}
		    });
		    
		}
	}
	
	public static void Bins() {
		exit = 2;
		panenumber = 6;
		 if((b == true)&& (r == true) && (g == true) && (bl == true) && (y == true) && (w == true)) {
			 bins = true;
		 }
		 
		if (bins == true){
			ta.setText("Waste bins checked");
		}else {
			ta.setText("A couple bins are in the back. After each expiriment you might have to dispose of different items.\nEach type has there bin.Press on it to learn more about it. \nPress enter to head back to the lab.");
			
		}
			pane.setTop(null);
			Image black = null;
			Image red = null;
			Image green = null; 
			Image blue = null;
			Image yellow = null;
			Image white = null;
			try {
				black = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Blackbin.jpg"));
				red = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Redbin.jpg"));
				green = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Greenbin.jpg"));
				blue = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Bluebin.jpg"));
				yellow = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Yellowbin.jpg"));
				white = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\Whitebin.jpg"));
				
			} catch (FileNotFoundException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			ImageView Blackbin = new ImageView(black);
			ImageView Redbin = new ImageView(red);
			ImageView Greenbin = new ImageView(green);
			ImageView Bluebin = new ImageView(blue);
			ImageView Yellowbin = new ImageView(yellow);
			ImageView Whitebin = new ImageView(white);
			Button blackb = new Button();
			blackb.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;-fx-border-width: 0; -fx-background-radius: 0;");
			blackb.setGraphic(Blackbin);
		    Button redb = new Button();
		    redb.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;-fx-border-width: 0; -fx-background-radius: 0;");
		    redb.setGraphic(Redbin);
		    Button greenb = new Button();
		    greenb.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;-fx-border-width: 0; -fx-background-radius: 0;");
		    greenb.setGraphic(Greenbin);
		    Button blueb = new Button();
		    blueb.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;-fx-border-width: 0; -fx-background-radius: 0;");
		    blueb.setGraphic(Bluebin);
		    Button yellowb = new Button();
		    yellowb.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;-fx-border-width: 0; -fx-background-radius: 0;");
		    yellowb.setGraphic(Yellowbin);
		    Button whiteb = new Button();
		    whiteb.setStyle("-fx-background-color: transparent; -fx-border-color: transparent;-fx-border-width: 0; -fx-background-radius: 0;");
		    whiteb.setGraphic(Whitebin);
			
			 GridPane allbins = new GridPane();
			 allbins.add(blackb, 1, 0);
			 allbins.add(redb, 2, 0);
			 allbins.add(greenb, 3, 0);
			 allbins.add(yellowb, 1, 1);
			 allbins.add(blueb, 2, 1);
			 allbins.add(whiteb, 3, 1);
			 allbins.setAlignment(Pos.CENTER);
			 pane.setTop(allbins);
			 
			 blackb.setOnAction(event -> {
				 ta.setText("Cytotoxic Waste \nex. Expiried Medicine or BioMedical Wast bags");
				 b = true;
			 });
			 redb.setOnAction(event -> {
				 ta.setText("Bio-Hazard Infectious plastic Waste \nex. Gloves or IV Bottles");
				 r = true;
			 });
			 greenb.setOnAction(event -> {
				 ta.setText("Recyclable Waste \nex. Office Stationary or tissue paper");
				 g = true;
			 });
			 blueb.setOnAction(event -> {
				 ta.setText("Bio-Hazard infectious Sharp Waste \nex. Glass bottles of Lab Slides");
				 bl = true;
			 });
			 yellowb.setOnAction(event -> {
				 ta.setText("Bio-Hazard infectious Waste \nex. Patholigical Waste, Body Fluid contaminated papers/cloths or Face Mask and cap");
				 y = true;
			 });
			 whiteb.setOnAction(event -> {
				 ta.setText("Infectious and injurious Sharp Waste \nex. Used Needles or Broken glass Slides");
				 w = true;
			 });
			 
}
	
	
	public static void removeNodeAt(GridPane gridPane, int col, int row) {
	    gridPane.getChildren().removeIf(node -> 
	        GridPane.getColumnIndex(node) != null && GridPane.getColumnIndex(node) == col &&
	        GridPane.getRowIndex(node) != null && GridPane.getRowIndex(node) == row
	    );
	}
}


