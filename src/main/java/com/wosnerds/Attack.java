package com.wosnerds;

public abstract class Attack {

	private int roundNumber;

	private TurnStats attackerStats;
	private TurnStats defenderStats;
	
	private Troop atkTroop;
	private Troop defTroop;
	
//	private List<Skill> lateCalculationSkills = new ArrayList<>();

	public Attack(int number) {
		roundNumber = number;
	}

	public void setStats(TurnStats attacker, TurnStats defender) {
		this.attackerStats = attacker;
		this.defenderStats = defender;
	}

	public Troop getAtkTroop() {
		return atkTroop;
	}
	
	public void setAtkTroop(Troop atkTroop) {
		this.atkTroop = atkTroop;
	}

	public Troop getDefTroop() {
		return defTroop;
	}

	public void setDefTroop(Troop defTroop) {
		this.defTroop = defTroop;
	}
	
	public TurnStats getAttackerStats() {
		return attackerStats;
	}

	public TurnStats getDefenderStats() {
		return defenderStats;
	}

//	public List<Skill> getLateCalculationSkills() {
//		return lateCalculationSkills;
//	}
}
