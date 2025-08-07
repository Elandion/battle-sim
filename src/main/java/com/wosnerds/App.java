package com.wosnerds;

import com.wosnerds.skills.LethalitySkill;

public class App {

	public static void main(String[] args) {

		float d = 1.00f / 1.04f;

		double d2 = Math.round((d - 1) * 1000d) / 1000d;

		System.out.println(String.format("%-3f", 1 - d));
		System.out.println(d2);

		singleBattle(atkSample3(), defSample3());
		optimizieRatioBruteforce();
		averageTroop();
	}

	/*
	 * 	Float f = 0.05f;
		System.out.println(f);
		f /= 100;
		System.out.println(f);
		f += 1;
		System.out.println(f);
		f -= 1;
		System.out.println(f);
		f *= 100;
		System.out.println(f);
	 * 
	 */
	
	private static void averageTroop() {
		Fighter f = new Fighter();

		Troop t10 = new Marksman(80000, 1888, 10, 10, 354);
		Troop t9 = new Marksman(5000, 1600, 10, 10, 300);
		Troop t5 = new Marksman(80000, 825, 10, 10, 155);
		f.addTroop(t10);
		// f.addTroop(t9);
		f.addTroop(t5);

		Troop m = f.getMarksman();
		System.out.println(m.baseAttack + " / " + m.baseHealth);
		System.out.println(Math.sqrt(80000) * 1888);
		System.out.println(Math.sqrt(160000) * m.baseAttack);
	}

	private static void singleBattle(Fighter attacker, Fighter defender) {
		Battle b = new Battle();
		b.setAttacker(attacker);
		b.setDefender(defender);
		int remain = b.calc();
	}

	private static void bearFight(Fighter attacker) {
		Battle b = new Battle();
		b.setAttacker(attacker);
		b.setMaxTurns(10);
		Fighter bear = new Fighter(1d);
		bear.addTroop(TroopFactory.Bear());
		b.setDefender(bear);
		b.calc();
	}

	private static void optimizieRatioBruteforce() {
		int bestRemain = 0;
		String bestRatio = "";

		for (int i = 0; i < 100; i++) {
			for (int j = 0; j <= 100 - i; j++) {
				int totalArmy = 500;
				int remainingMarks = 100 - i - j;
				int infantry = totalArmy * i / 100;
				int lancer = totalArmy * j / 100;
				int marksman = totalArmy * remainingMarks / 100;
//				System.out.printf("%s %s %s %s\n", infantry, lancer, marksman, infantry + lancer + marksman);

				Battle b = new Battle();

				Fighter attacker = new Fighter();
				attacker.addTroop(TroopFactory.InfT5(infantry));
				attacker.addTroop(TroopFactory.MarksT5(lancer));
				attacker.addTroop(TroopFactory.LancT5(marksman));
				attacker.setInfStats(3.71, 2.449, 3.985, 2.517);
				attacker.setLanStats(3.675, 2.388, 3.35, 2.129);
				attacker.setMarksmanStats(3.845, 2.521, 3.815, 2.343);

				b.setAttacker(attacker);
				b.setDefender(defSample2());

				b.setSilent(true);
				int remain = b.calc();
				if (remain > bestRemain) {
					bestRemain = remain;
					bestRatio = String.format("%s %s %s %s\n", infantry, lancer, marksman,
							infantry + lancer + marksman);
				}
			}
		}
		System.out.println(bestRatio);
		System.out.println(bestRemain);
	}

	// beast lvl 2
	private static Fighter atkSample1() {
		Fighter attacker = new Fighter();
		attacker.addTroop(TroopFactory.InfT1(10));
		attacker.addTroop(TroopFactory.MarksT1(12));
		attacker.addTroop(TroopFactory.LancT1(12));
		// attacker.setStats(672, 111, 672, 113);
		attacker.setStats(1.672, 1.111, 1.672, 1.113);

		return attacker;
	}

	private static Fighter defSample1() {
		Fighter defender = new Fighter();
		defender.addTroop(TroopFactory.InfT1(22));
		defender.addTroop(TroopFactory.MarksT1(22));
		defender.addTroop(TroopFactory.LancT1(22));
		defender.setStats(1, 1, 1, 1);
		return defender;
	}

	// beast lvl 16
	/**
	 * 97 injured
	 * 
	 * inf 811 kills lan 2031 kills mm 2243 kills
	 * 
	 * 271 298,5 144,9 151,7
	 * 
	 * 267,5 235 138,8 112,9
	 * 
	 * 284,5 281,5 152,1 134,3
	 */
	private static Fighter atkSample2() {
		Fighter attacker = new Fighter();
		attacker.addTroop(TroopFactory.InfT5(1950));
		attacker.addTroop(TroopFactory.MarksT5(1950));
		attacker.addTroop(TroopFactory.LancT5(1950));
		attacker.setInfStats(3.71, 2.449, 3.985, 2.517);
		attacker.setLanStats(3.675, 2.388, 3.35, 2.129);
		attacker.setMarksmanStats(3.845, 2.521, 3.815, 2.343);
		return attacker;
	}

	private static Fighter defSample2() {
		Fighter defender = new Fighter();
		defender.addTroop(TroopFactory.InfT6(305));
		defender.addTroop(TroopFactory.InfT5(1220));
		defender.addTroop(TroopFactory.LancT6(355));
		defender.addTroop(TroopFactory.LancT5(1425));
		defender.addTroop(TroopFactory.MarksT6(355));
		defender.addTroop(TroopFactory.MarksT5(1425));
		defender.setStats(1.355, 1.355, 1.355, 1.355);
		return defender;
	}

	// beast lvl 17
	/**
	 * 205 injured
	 * 
	 * inf 990 kills lan 2600 kills mm 3050 kills
	 * 
	 * 271 298,5 144,9 151,7
	 * 
	 * 267,5 235 138,8 112,9
	 * 
	 * 284,5 281,5 152,1 134,3
	 */
	private static Fighter atkSample3() {
		Fighter attacker = new Fighter();
		attacker.addTroop(TroopFactory.InfT5(1950));
		attacker.addTroop(TroopFactory.MarksT5(1950));
		attacker.addTroop(TroopFactory.LancT5(1950));
		attacker.setInfStats(3.71, 2.449, 3.985, 2.517);
		attacker.setLanStats(3.675, 2.388, 3.35, 2.129);
		attacker.setMarksmanStats(3.845, 2.521, 3.815, 2.343);
		return attacker;
	}

	private static Fighter defSample3() {
		Fighter defender = new Fighter();
		defender.addTroop(TroopFactory.InfT6(795));
		defender.addTroop(TroopFactory.InfT5(1195));
		defender.addTroop(TroopFactory.LancT6(930));
		defender.addTroop(TroopFactory.LancT5(1395));
		defender.addTroop(TroopFactory.MarksT6(930));
		defender.addTroop(TroopFactory.MarksT5(1395));
		defender.setStats(1.455, 1.455, 1.455, 1.455);
		return defender;
	}

	private static Fighter atkSample4() {
		Fighter f = new Fighter(3.2d);
		f.addTroop(TroopFactory.InfT6(2000));
		f.addTroop(TroopFactory.LancT6(2000));
		f.addTroop(TroopFactory.MarksT6(2000));
		f.addSkill(new LethalitySkill(25));
		return f;
	}

	// reaper rally
	// hector
	// renee
	// procs
	// - surv instinct
	// 1 rampant
	// 1 blitz
	// 3 crystal shield

	// 2 nightmare
	// 1 dreamcatch
	// 1 dreamslice

	// gina ;-)

	// Inf
	// 50736 fc5
	// 46570 fc3
	// 50736 fc5
	// 48403 fc4
	// 12387 fc5
	// 46230 fc5
	// 49903 fc5
	// 9108 fc4
	// lancer
	// 9108 fc4
	// 49903 fc5
	// 152210 fc6
	// 46230 fc5
	// 24774 fc4
	// 48403 fc4
	// 50737 fc4
	// 46570 fc3
	// 50737 fc5
	// marksman
	// 50737 fc5
	// 46570 fc3
	// 50737 fc5
	// 48403 fc4
	// 24774 fc5
	// 46230 fc4
	// 49904 fc6
	// 9109 fc4

	// 839,5
	// 893,3
	// 438,1
	// 617,2

	// 806,4
	// 753,2
	// 539,7
	// 387,8

	// 567,5
	// 551,8
	// 392,3
	// 340,9

	// reaper each type
	// 150 t2
	// 100 t1
	// 1% each

	// absolutely no injured
	// only infantry got kills

	private Fighter chineseDocumentAttacker() {
		Fighter attacker = new Fighter();

		return attacker;
	}
}
