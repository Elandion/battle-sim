package com.wosnerds;

/**
 * The effective stats for a single turn for one troop type.
 * calculated from the TroopStats of the chief and any hero skills for this round
 *
 */
public class TurnStats {

	public TurnStats() {
	}

	public TurnStats(ChiefStats stats) {
		attack = stats.getAttack();
		lethality = stats.getLethality();
		defense = stats.getDefense();
		health = stats.getHealth();
	}
	
	private double attack;
	private double lethality;

	private double defense;
	private double health;
	
	private double offenseIncrease = 1;
	private double defenseIncrease = 1;
	private double[] dmgToType = new double[] {1,1,1};
	private double[] dmgFromType = new double[] {1,1,1};
	private double dmgTakenUp = 1;
	private double dodge = 1;
	private boolean stunned = false;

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
