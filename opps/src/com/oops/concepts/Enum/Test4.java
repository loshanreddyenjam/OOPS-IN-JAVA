package com.oops.concepts.Enum;

//write a java program like ipl team with players and price by using enum

enum Team{
	player1("kohli","2000"),player2("dhoni","5000");

	private String playername;
	private String playerprice;
	Team(String playername,String playerprice){
		this.playername=playername;
		this.playerprice=playerprice;
		
		
	}
	public String getName() {
		return playername;
	}
	public String getPrice() {
		return playerprice;
	}
}
public class Test4 {

	public static void main(String[] args) {
	System.out.println("PLAYER :  NAME=="+Team.player1.getName()+" : PRICE:"+Team.player1.getPrice());
	System.out.println("PLAYER :  NAME=="+Team.player2.getName()+" : PRICE:"+Team.player2.getPrice());

	}

}
