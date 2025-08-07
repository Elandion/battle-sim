package com.wosnerds.skills;

import com.wosnerds.TurnStats;

public class DefenseSkill extends DirectStatSkill {

	public DefenseSkill(int amount) {
		super(amount);
	}

	@Override
	protected void increaseStat(TurnStats stat) {
		// TODO Auto-generated method stub
	}

	@Override
	public boolean canCombine(Skill toTest) {
		return toTest instanceof DefenseSkill;
	}

	@Override
	protected Skill combineIntern(Skill other) {
		return new DefenseSkill(this.value + ((DefenseSkill)other).value);
	}
}
