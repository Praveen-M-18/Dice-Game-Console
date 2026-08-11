package Dice;

import java.util.Random;
import java.util.Scanner;

public class DiceService {
	Random random=new Random();
	Scanner sc=new Scanner(System.in);
	DiceModel d=new DiceModel();
	int p1total=0;
	int p2total=0;
	
	public int dice(int opt) {
		switch(opt) {
		case 1 -> System.out.println(d.die1);
		case 2 -> System.out.println(d.die2);
		case 3 -> System.out.println(d.die3);
		case 4 -> System.out.println(d.die4);
		case 5 -> System.out.println(d.die5);
		case 6 -> System.out.println(d.die6);
		default -> System.out.println("OOPS! Issues in My Game");
		}
		return opt;
	}
	public void play() {
		while(true) {
			System.out.println("Player 1");
			System.out.println("Enter (roll) to make the dice roll \n (0) to exit ");
			String player1=sc.nextLine().toLowerCase();
			if(player1.equals("roll")) {
				int opt1=random.nextInt(0,7);
				int opt2=random.nextInt(0,7);
				p1total+= dice(opt1);
				p1total+= dice(opt2);
			}else if(player1.equals("0")) {
				System.out.println("Total Score of Player 1: "+p1total);
				System.out.println("Total Score of Player 2: "+p2total );
				
				if(p1total>p2total) {
					System.out.println("Player 1 Wins");
				}
				else if(p1total==p2total) System.out.println("It's a tie...");
				else {
					System.out.println("Player 2 Wins");
				}
				break;
			}else {
				System.out.println("!OOPS.Invalid option.Enter roll correctly");
			}
			
			System.out.println("Player 2");
			System.out.println("Enter roll to make the dice roll");
			String player2=sc.nextLine();
			if(player2.equals("roll")) {
				int opt1=random.nextInt(0,7);
				int opt2=random.nextInt(0,7);
				p2total+= dice(opt1);
				p2total+= dice(opt2);
			}else {
				System.out.println("!OOPS.Invalid option.Enter roll correctly");
			}
		}
	}
	
	public void rules() {
		System.out.println("Number of players: 2");
		System.out.println("Each player gets 2 standard six-sided dice.");
		System.out.println("Each player rolls both dice once");
		System.out.println("Add the numbers on the two dice.");
		System.out.println("The player with the higher total wins.");
	}

}
