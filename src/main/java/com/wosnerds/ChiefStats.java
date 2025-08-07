package com.wosnerds;

public class ChiefStats {
	private double attack;
	private double lethality;
	private double defense;
	private double health;
	
	public ChiefStats(double attack, double lethality, double defense, double health) {
		this.attack = attack;
		this.lethality = lethality;
		this.defense = defense;
		this.health = health;
	}
	
	public double getAttack() {
		return attack;
	}
	public double getLethality() {
		return lethality;
	}
	public double getDefense() {
		return defense;
	}
	public double getHealth() {
		return health;
	}
}
