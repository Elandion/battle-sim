package com.wosnerds;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Battle {

	private Fighter attacker;
	private Fighter defender;

	private List<Turn> rounds = new ArrayList<>();

//	private BattleTroop atkInf;
//	private BattleTroop atkLan;
//	private BattleTroop atkMm;
//
//	private BattleTroop defInf;
//	private BattleTroop defLan;
//	private BattleTroop defMm;

	private boolean silent = false;
	private int maxTurns = -1;
	
	public void setSilent(boolean silent) {
		this.silent = silent;
	}
	
	public void setMaxTurns(int maxTurns) {
		this.maxTurns = maxTurns;
	}
	
	public void setAttacker(Fighter attacker) {
		this.attacker = attacker;
	}

	public void setDefender(Fighter defender) {
		this.defender = defender;
	}

	public int calc() {

//		initTroopStats();
		int minArmy = getSmallestArmySize();

		int turn = 0;
		boolean end = false;

		while (!end) {

			/*Round r = new Round(round);
			rounds.add(r);
			calcRoundStats(r);
			calcInfantry(minArmy);
			calcLancer(minArmy);
			calcMarksman(minArmy);
			end = updateTroops();*/

			turn++;
			
			if (maxTurns > 0 && turn > maxTurns)
				break;
		}
		if (!silent) {
			tempOutput();
			System.out.printf("%s turns", turn);
		}
		
		//return atkInf.cntCurrent + atkLan.cntCurrent + atkMm.cntCurrent;// + defInf.cntCurrent + defLan.cntCurrent + defMm.cntCurrent;
		return 0;
	}

	private int getSmallestArmySize() {
		int atkSum = attacker.troops.stream().collect(Collectors.summingInt(Troop::getCntInitial));
		int defSum = defender.troops.stream().collect(Collectors.summingInt(Troop::getCntInitial));
		int minArmy = Math.min(atkSum, defSum);
		return minArmy;
	}
	
	private void tempOutput() {
		int atkInit = attacker.troops.stream().collect(Collectors.summingInt(Troop::getCntInitial));
		int atkCurrent = 0;//atkInf.cntCurrent + atkLan.cntCurrent + atkMm.cntCurrent;
		int defInit = defender.troops.stream().collect(Collectors.summingInt(Troop::getCntInitial));
		int defCurrent = 0;//defInf.cntCurrent + defLan.cntCurrent + defMm.cntCurrent;
		System.out.println("=====================================================");
		System.out.println("==attacker=================================defender==");
		System.out.println("====================Troops===========================");
		System.out.println("-- " + atkInit + " ----------------------------------------- " + defInit + " --");
		System.out.println("====================Injured==========================");
		System.out.println("-- " + (atkInit - atkCurrent) + " ----------------------------------------- "
				+ (defInit - defCurrent) + " --");
		System.out.println("====================Survivors========================");
		System.out
				.println("-- " + (atkCurrent) + " ------------------------------------------ " + (defCurrent) + " --");
	}
	
	private void doTurn() {
		// order troop types
		// each troop type
		// get target strategy. normal one or on skill proc the lancer specific
		// get target
		// run all skills for attacker and defender with the combination of attack and target
		// add all actions with their theoretical dmg to a list
		// 
		Turn t = new Turn(this);
		
		
		attacker.skills.forEach(x -> x.applyTurn(t)); 
		
		List<Troop> attackerTroops = null;
		attackerTroops.stream().sorted((a,b) -> a.getClass().toString().compareTo(b.getClass().toString())).forEach(this::consumeTroop);
		
	}
	
	private void consumeTroop(Troop troop) {
		Attack atk = new NormalAttack(rounds.get(rounds.size()-1).getTurnNumber());
		
		atk.setAtkTroop(troop);
		
		
	}
	
//	private void calcRoundStats(Round round) {
//		
//		round.setAttackerStats(
//				new BattleRoundStats(attacker.getInfStats()),
//				new BattleRoundStats(attacker.getLanStats()),
//				new BattleRoundStats(attacker.getMmStats()));
//		
//		round.setDefenderStats(
//				new BattleRoundStats(defender.getInfStats()),
//				new BattleRoundStats(defender.getLanStats()),
//				new BattleRoundStats(defender.getMmStats()));
//		
//		for (Skill skill : attacker.skills) {
//			skill.apply(round, attacker, defender);
//		}
//		for (Skill skill : defender.skills) {
//			skill.apply(round, defender, attacker);
//		}
//	}

//	private void attack(BattleTroop target, double atkDmg, String attacker, BattleRoundStats defenderStat) {
//		if (target.healthTotal > 0) {
//			double actualDamage = atkDmg / defenderStat.getDefense() / defenderStat.getHealth();
//			if (!silent)
//				System.out.printf("%s attacking %s doing %.2f dmg against %.2f health\n", attacker, target, actualDamage,
//						target.healthTotal);
//			target.healthTotal = target.healthTotal - actualDamage;
//			if (target.healthTotal < 0) {
//				target.healthTotal = 0;
//			}
//		}
//	}
	
//	private void calcTroopRound(int minArmy, BattleTroop attacker, BattleTroop defender, BattleRoundStats atkStat, BattleRoundStats defstat) {
//		double atkCnt = Math.pow(minArmy, 0.5) * Math.pow(attacker.cntCurrent, 0.5);
//		double atkDmg = atkCnt * attacker.dmgPerTroop / 100 * atkStat.getAttack() * atkStat.getLethality();
//
//		BattleTroop atkTarget = getTarget(defInf, defLan, defMm);
//		BattleRoundStats s = getTargetStats(atkTarget);
//		
//		//rounds.get(rounds.size() - 1).getLateCalculationSkills().get(1);
//		
//		attack(atkTarget, atkDmg, attacker.name, s);
//		
//		double defCnt = Math.pow(minArmy, 0.5) * Math.pow(defender.cntCurrent, 0.5);
//		double defDmg = defCnt * defender.dmgPerTroop / 100 * defstat.getAttack() * defstat.getLethality();
//
//		BattleTroop defTarget = getTarget(atkInf, atkLan, atkMm);
//		BattleRoundStats s1 = getTargetStats(defTarget);
//		attack(defTarget, defDmg, defender.name, s1);
//
//	}

//	private BattleTroop getTarget(BattleTroop... list) {
//		for (int i = 0; i < list.length; i++) {
//			if (list[i].cntCurrent > 0)
//				return list[i];
//		}
//		return null;
//	}
//	
//	private BattleRoundStats getTargetStats(BattleTroop target) {
//		Round currRound = rounds.get(rounds.size() - 1);
//		if (target == atkInf)
//			return currRound.getAttackerInfantry();
//		if (target == atkLan)
//			return currRound.getAttackerLancer();
//		if (target == atkMm)
//			return currRound.getAttackerMarksman();
//		if (target == defInf)
//			return currRound.getDefenderInfantry();
//		if (target == defLan)
//			return currRound.getDefenderLancer();
//		if (target == defMm)
//			return currRound.getDefenderMarksman();
//		throw new RuntimeException("unknown target. can't find stats");
//	}

//	private void calcInfantry(int minArmy) {
//		BattleRoundStats atkStat = rounds.get(rounds.size() - 1).getAttackerInfantry();
//		BattleRoundStats defstat = rounds.get(rounds.size() - 1).getDefenderInfantry();
//		calcTroopRound(minArmy, atkInf, defInf, atkStat, defstat);
//	}
//
//	private void calcLancer(int minArmy) {
//		BattleRoundStats atkStat = rounds.get(rounds.size() - 1).getAttackerLancer();
//		BattleRoundStats defstat = rounds.get(rounds.size() - 1).getDefenderLancer();
//		calcTroopRound(minArmy, atkLan, defLan, atkStat, defstat);
//	}
//
//	private void calcMarksman(int minArmy) {
//		BattleRoundStats atkStat = rounds.get(rounds.size() - 1).getAttackerMarksman();
//		BattleRoundStats defstat = rounds.get(rounds.size() - 1).getDefenderMarksman();
//		calcTroopRound(minArmy, atkMm, defMm, atkStat, defstat);
//	}

	/*
	 * private double calcStat(double troopStat1, double troopStat2, double
	 * chiefStat1, double chiefStat2) { double result = troopStat1 * troopStat2;
	 * result *= chiefStat1 * chiefStat2; return result; }
	 */

//	private void initTroopStats() {
//		Troop avgInfantry = attacker.getInfantry();
//		atkInf = new BattleTroop("atk inf", avgInfantry);
//
//		Troop avgLancer = attacker.getLancer();
//		atkLan = new BattleTroop("atk lan", avgLancer);
//
//		Troop avgMarksman = attacker.getMarksman();
//		atkMm = new BattleTroop("atk mm", avgMarksman);
//
//		avgInfantry = defender.getInfantry();
//		defInf = new BattleTroop("def inf", avgInfantry);
//
//		avgLancer = defender.getLancer();
//		defLan = new BattleTroop("def lan", avgLancer);
//
//		avgMarksman = defender.getMarksman();
//		defMm = new BattleTroop("def mm", avgMarksman);
//	}

//	private boolean updateTroops() {
//		boolean endAtk = updateAttackerTroops();
//		boolean endDef = updateDefenderTroops();
//		return endAtk || endDef;
//	}

//	private boolean updateAttackerTroops() {
//
//		atkInf.cntCurrent = calcRemainingTroopCount(atkInf);
//
//		atkLan.cntCurrent = calcRemainingTroopCount(atkLan);
//
//		atkMm.cntCurrent = calcRemainingTroopCount(atkMm);
//
//		return atkInf.cntCurrent == 0 && atkLan.cntCurrent == 0 && atkMm.cntCurrent == 0;
//	}
//
//	private boolean updateDefenderTroops() {
//		defInf.cntCurrent = calcRemainingTroopCount(defInf);
//
//		defLan.cntCurrent = calcRemainingTroopCount(defLan);
//
//		defMm.cntCurrent = calcRemainingTroopCount(defMm);
//
//		return defInf.cntCurrent == 0 && defLan.cntCurrent == 0 && defMm.cntCurrent == 0;
//	}

//	private int calcRemainingTroopCount(BattleTroop troop) {
//		double divResult = troop.healthTotal / troop.healthPerTroop;
//		divResult = Math.ceil(divResult);
//		return (int) divResult;
//	}
}
