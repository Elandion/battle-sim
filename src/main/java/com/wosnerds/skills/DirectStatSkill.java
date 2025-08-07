package com.wosnerds.skills;

import com.wosnerds.TurnStats;
import com.wosnerds.Fighter;
import com.wosnerds.Turn;
import com.wosnerds.Attack;

public abstract class DirectStatSkill extends Skill {

	public DirectStatSkill(int amount) {
		value = amount;
	}
	
	protected int value = 0;

	public void setValue(int value) {
		this.value = value;
	}

	protected abstract void increaseStat(TurnStats stat);

	@Override
	public void applyAttack(Attack round, Fighter attacker, Fighter defender) {
		this.procs = 1;
		// Fighter a = (Fighter) attacker;

		
		
		// dummy!!
		TurnStats b = new TurnStats();
		increaseStat(b);
		increaseStat(b);
		increaseStat(b);
	}

	@Override
	public void applyTurn(Turn turn) {
		// TODO Auto-generated method stub
		
	}
}
