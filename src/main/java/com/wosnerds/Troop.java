package com.wosnerds;

public abstract class Troop {

	protected int cntInitial;
	protected int cntActual;
	protected int cntDead;
	
	protected double baseAttack;
	protected double baseLethality;

	protected double baseDefense;
	protected double baseHealth;
	
	public Troop(int cnt, double attack, double lethality, double defense, double health) {
		this.cntActual = cnt;
		this.cntInitial = cnt;
		
		this.baseAttack = attack;
		this.baseLethality = lethality;
		
		this.baseDefense = defense;
		this.baseHealth = health;
	}
	
	public int getCntInitial() {
		return cntInitial;
	}
	
	public double getBaseDamage() {
		return this.baseAttack * this.baseLethality;
	}
	
	public double getBaseHealth() {
		return this.baseDefense * this.baseHealth;
	}
}
