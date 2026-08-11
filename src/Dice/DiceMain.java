package Dice;

import java.util.Random;
import java.util.Scanner;


public class DiceMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub		
		boolean ply=true;
		DiceService ds=new DiceService();
		while(ply) {
			System.out.println("********************");
			System.out.println("WELCOME TO DICE GAME");
			System.out.println("********************");
			System.out.println("1) Play");
			System.out.println("2) Rules");
			System.out.println("3) Exit");
			DiceMain dm=new DiceMain();
			Scanner sc=new Scanner(System.in);
			int option=sc.nextInt();
			switch(option) {
			case 1 -> ds.play();
			case 2 -> ds.rules();
			case 3 -> ply=false;
			}
		}
		
	}

}
