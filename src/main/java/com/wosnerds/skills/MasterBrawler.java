package com.wosnerds.skills;

import com.wosnerds.Attack;
import com.wosnerds.Fighter;
import com.wosnerds.Infantry;
import com.wosnerds.Lancer;
import com.wosnerds.Turn;

public class MasterBrawler extends Skill {

	@Override
	public void applyAttack(Attack round, Fighter attacker, Fighter defender) {
		
	}

	public void apply(Attack attack) {
		
		if (attack.getAtkTroop() instanceof Infantry && attack.getDefTroop() instanceof Lancer) {
			attack.getAttackerStats();
		}
		if (attack.getAtkTroop() instanceof Lancer && attack.getDefTroop() instanceof Infantry) {
			attack.getDefenderStats();
		}
	}

	@Override
	public boolean canCombine(Skill toTest) {
		return false;
	}

	@Override
	protected Skill combineIntern(Skill other) {
		return null;
	}

	@Override
	public void applyTurn(Turn turn) {
		// TODO Auto-generated method stub
		
	}
}
