package application;

public class player extends Object{
	static boolean  handsfull = false;
	static Object inhands = null;
	static Object[] onperson = new Object[4];
	int NOIT = 0;
	Object[] OIT = new Object[8];
	
	public player() {
		
	}
	
	public static void pickup(Object item) {
		handsfull = true;
		inhands = item;
	}
	public static void putdown() {
		handsfull = false;
		inhands = null;
	}
	
	
	public static void puton(){
		int nextNullIndex = -1;
        for (int i = 0; i < onperson.length; i++) {
            if (onperson[i] == null) {
                nextNullIndex = i;
                break;
            }
        }

        if (nextNullIndex != -1) {
        	onperson[nextNullIndex] = inhands;
        	inhands = null;
        	handsfull = false;
        } else {
            // Handle the case where the array is full (no null positions)
            System.out.println("Already dressed can not put this on.");
        }
	}
	
	public static boolean isdress() {
		
		int Nullcheck = -1;
        for (int i = 0; i < onperson.length; i++) {
            if (onperson[i] == null) {
            	Nullcheck  = i;
                break;
            }
        }
        if (Nullcheck  != -1) {
        	return false;
        } else {
        	return true;
        }
	}
	
	public void throwaway() {
		if(inhands != null) {
			OIT[NOIT] = inhands;
			NOIT = NOIT + 1;
			inhands = null;
		}
	}
	
	public int howfull() {
		return NOIT;
	}
	
}
