package application;

import java.util.Scanner;

public class Lab {
	static Scanner input = new Scanner(System.in);
	static player player = new player();
	static Badge badge = new Badge();
	static Wearable shoes = new Wearable("Shoes");
	static Wearable SafetyGlass = new Wearable("Safety Glasses");
	static Wearable LabCoat = new Wearable("Lab Coat");
	public static void main(String[] args) {
		start();
		
	}
	
	public static void start() {
		System.out.println("There is a door to you right and a table by it.");
		System.out.println("Enspect the door?(A)");
		System.out.println("Inspect the table? (S)");
		
		String command = input.nextLine();
		if(command.equalsIgnoreCase("A")) {
			if(player.isdress()) {
				inLab();
			}else {
				System.out.println("You are not ready to enter the Lab the door stays shut before you.");
				start();
			}
		}else if (command.equalsIgnoreCase("S")) {
			if(player.isdress()) {
				System.out.println("There is nothing on the table");
			}else{
				dressing();
			}
		}
		else {
			System.out.println("You have done nothing.");
			start();
		}
	}
	///Into the lab
	public static void inLab() {
		System.out.println("The door opened");
		System.out.println("The Lab is a mess! The Area must b e clean before you work Start Cleaning? (A)");
		System.out.println("There is a Chemical shelf. Check it out? (S)");
		System.out.println("There is a There is Equment on the Desk. Check it out? (D)");
		System.out.println("There are two bins in the back. Check it out? (F)");
		
		
	}
	
	///Getting ready to enter the lab
	public static void dressing() {
		System.out.println("The table is made of old wood but still sturdy. What is on it is more inportant though.");
		if(LabCoat.ison == false) {
			System.out.println("A loose-fitting, knee-length, lightweight coat also known as a lab coat.");
			System.out.println("Examine? (A)");
		}
		if(shoes.ison == false) {
			System.out.println("Closed toed shoes a footwear that fully covers and protects the entire toe area of the foot.");
			System.out.println("Examine? (S)");
		}
		if(SafetyGlass.ison == false) {
			System.out.println("Toughened glasses for protecting the eyes.");
			System.out.println("Examine? (D)");
		}
		if(badge.ison == false) {
			System.out.println("An ID badge stating you are authozied to be in the Lab.");
			System.out.println("Examine? (E)");
		}
		System.out.println("Head back to the door (W)");
		String command = input.nextLine();
		
		//Lab coat
		if(command.equalsIgnoreCase("A") && LabCoat.ison == false) {
			System.out.println("Put it on? (K)");
			command = input.nextLine();
			
			player.pickup(LabCoat);
			if(command.equalsIgnoreCase("K")) {
				LabCoat.puton();
				player.puton();
				dressing();
				
			}else{
				System.out.println("You have done nothing and you placed the object down.");
				player.putdown();
				dressing();
			}
		
		//Shoes
		}else if(command.equalsIgnoreCase("S") && shoes.ison == false) {
			System.out.println("Put it on? (K)");
			command = input.nextLine();
			
			player.pickup(shoes);
			if(command.equalsIgnoreCase("K")) {
				shoes.puton();
				player.puton();
				dressing();
				
			}else{
				System.out.println("You have done nothing and you placed the object down.");
				player.putdown();
				dressing();
			}
		// Safety Glasses
		}else if(command.equalsIgnoreCase("D") && SafetyGlass.ison == false) {
			System.out.println("Put it on? (K)");
			command = input.nextLine();
			
			player.pickup(SafetyGlass);
			if(command.equalsIgnoreCase("K")) {
				SafetyGlass.puton();
				player.puton();
				dressing();
				
			}else{
				System.out.println("You have done nothing and you placed the object down.");
				player.putdown();
				dressing();
			}
		// Badge 
		}else if(command.equalsIgnoreCase("E") && badge.ison == false) {
			System.out.println("Put it on? (K)");
			command = input.nextLine();
			
			player.pickup(badge);
			if(command.equalsIgnoreCase("K")) {
				badge.puton();
				player.puton();
				dressing();
				
			}else{
				System.out.println("You have done nothing and you placed the object down.");
				player.putdown();
				dressing();
			}
			
		}else if(command.equalsIgnoreCase("W")) {
			start();
		}else {
			System.out.println("You have done nothing.");
			dressing();
		}
	}
		

}
