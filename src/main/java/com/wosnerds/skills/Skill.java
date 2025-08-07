package com.wosnerds.skills;

import com.wosnerds.Fighter;
import com.wosnerds.Turn;
import com.wosnerds.Attack;
import com.wosnerds.TargetStrategy;

public abstract class Skill {

	protected int procs = 0;
	
	public abstract void applyAttack(Attack attack, Fighter attacker, Fighter defender);

	public abstract void applyTurn(Turn turn);
	
	public abstract boolean canCombine(Skill toTest);

	protected abstract Skill combineIntern(Skill other);

	public Skill combine(Skill other) {
		if (canCombine(other))
			return combineIntern(other);
		else
			throw new RuntimeException("unsupported skills to combine");
	}

	public int getProcCount() {
		return procs;
	}

	public TargetStrategy getStrategy() {
		return null;
	}
}
