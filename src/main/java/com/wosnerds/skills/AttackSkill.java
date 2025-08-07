package com.wosnerds.skills;

import com.wosnerds.TurnStats;

public class AttackSkill extends DirectStatSkill {

	public AttackSkill(int amount) {
		super(amount);
	}

	@Override
	protected void increaseStat(TurnStats stat) {
	}

	@Override
	public boolean canCombine(Skill toTest) {
		return toTest instanceof AttackSkill;
	}

	@Override
	protected Skill combineIntern(Skill other) {
		return new AttackSkill(this.value + ((AttackSkill)other).value);
	}
}
