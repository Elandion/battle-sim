package com.wosnerds;

public class Turn {

	private Battle battle;
	
	private int turnNumber;
	
	public Turn(Battle b) {
		battle = b;
	}
	
	public int getTurnNumber() {
		return turnNumber;
	}
	
	public void setTurnNumber(int turnNumber) {
		this.turnNumber = turnNumber;
	}
	
	
}
