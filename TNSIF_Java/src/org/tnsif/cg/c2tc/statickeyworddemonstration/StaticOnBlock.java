package org.tnsif.cg.c2tc.statickeyworddemonstration;

class LudoApp {

	static int maxPlayers;
	static int tokensPerPlayer;
	String playerName;

	static {

		maxPlayers = 4;
		tokensPerPlayer = 4;
		System.out.println("Static Block : Ludo rules loaded");
	}

	public LudoApp(String playerName) {

		this.playerName = playerName;
		
		System.out.println("Constructor :"  +playerName +"   Joined");
	}
	
	void Showplayer() {
		System.out.println("--------------");
		System.out.println(playerName+" has "+tokensPerPlayer+"tokens");
	}
	
	

}

public class StaticOnBlock {
	public static void main(String[] args) {
		
		
		LudoApp l1= new LudoApp("Ravi");
		LudoApp l2= new LudoApp("Raju");
		
		l1.Showplayer();
		l2.Showplayer();
		System.out.println("------------");
		System.out.println("Max Player :"+LudoApp.maxPlayers);

	}
}
