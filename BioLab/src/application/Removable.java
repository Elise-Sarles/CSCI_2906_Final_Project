package application;

public class Removable extends Object{
	boolean trashed = false;
	
	public Removable(){
		
	}
	
	public void throwaway() {
		trashed = true;
	}
	
	public boolean istrashed() {
		return trashed;
	}
}
