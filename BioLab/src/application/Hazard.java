package application;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import javafx.scene.image.Image;

public class Hazard extends Object{
	/* Hazard IDs
	 *  1 - Corrosive
	 *  2 - Toxic
	 *  3 - Flammable
	 *  4 - Bio hazard
	 *  5 - Explosive
	 *  6 - Radiation
	 */
	
	int id;
	
	public Hazard(){
		
	}
	
	public Hazard(int id){
		this.id = id;
		
	}
	
	public boolean compare(int otherid) {
		if(id == otherid) {
			return true;
		}else {
			return false;
		}
	}
	public int getID(){
		return this.id;
	}
	public Image display() {
		Image chem1 = null;
		Image chem2 =null;
		Image chem3 =null;
		Image chem4 =null;
		Image chem5 =null;
		Image chem6 =null;
		try {
			chem1 = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\one.png"));
			chem2 = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\two.png"));
			chem3 = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\three.png"));
			chem4 = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\four.png"));
			chem5 = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\five.png"));
			chem6 = new Image(new FileInputStream("C:\\Users\\foxxe\\eclipse-workspace\\BioLab\\src\\application\\Images\\six.png"));
		} catch (FileNotFoundException ex) {
			// TODO Auto-generated catch block
			ex.printStackTrace();
		}
		if(this.id ==1) {
			return chem1;
		}else if(this.id == 2) {
			return chem2;
		}else if(this.id == 3) {
			return chem3;
		}else if(this.id == 4) {
			return chem4;
		}else if(this.id == 5) {
			return chem5;
		}else if(this.id == 6) {
			return chem6;
		}else {
			return null;
		}
		
	}
}
	
