package com.wosnerds.skills;

import com.wosnerds.TurnStats;

public class HealthSkill extends DirectStatSkill {

	public HealthSkill(int amount) {
		super(amount);
	}

	@Override
	protected void increaseStat(TurnStats stat) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public boolean canCombine(Skill toTest) {
		return toTest instanceof HealthSkill;
	}

	@Override
	protected Skill combineIntern(Skill other) {
		return new HealthSkill(this.value + ((HealthSkill)other).value);
	}
}
