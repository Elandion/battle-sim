package com.wosnerds.skills;

import com.wosnerds.TurnStats;

public class LethalitySkill extends DirectStatSkill {

	public LethalitySkill(int amount) {
		super(amount);
	}

	@Override
	protected void increaseStat(TurnStats stat) {
		stat.getLethality();
	}

	@Override
	public boolean canCombine(Skill toTest) {
		return toTest instanceof LethalitySkill;
	}

	@Override
	protected Skill combineIntern(Skill other) {
		LethalitySkill otherLeth = (LethalitySkill)other;
		return new LethalitySkill(this.value + otherLeth.value);
	}
}
