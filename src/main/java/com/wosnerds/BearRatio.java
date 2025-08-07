package com.wosnerds;

public class BearRatio {

	static double inft10fc5 = 597;
	static double lanct10fc5 = 1790 * 1.15;
	static double mmt10fc5 = 2387 * 1.1 * 1.1 * 1.15;
	static double mmt11fc5 = mmt10fc5 * 1.2;

	// change the active line manually for each calculation. i don't know how these skills exactly work
//	 static double renneLancerSkill = 2.1875; // 2.5 * 1.75 every 2nd round (multiplicative s2 and s3)
	static double renneLancerSkill = 1.625; // 150+75 = 225%. 3.25/2=1.625 every 2nd round (additive s2 and s3)

	static double renneOtherSkill = 1.375;

	// =============================
	// sample values/heroes. 
	
	// e.g. 267.51 is 1626.9% atk and 1449% leth. widget, pet, city buff increase it but are not considered
	// as they apply to all heroes and don't change the ratio between the heroes

	static double whaleJero = 221.26;
	static double whaleMia = 234.96;
	static double whaleBrad = 267.51;

	static double mediocreFlint = 48.16;
	static double mediocreMia = 60.31;
	static double mediocreRenee = 72.48;
	static double mediocreBrad = 91.22;
	
	static double starHector = 95.315;
	static double starRenee = 106.21;
	static double starBradley = 145.15;
	// =============================

	// manual switch between renee and mia (or other lancer with plain skills for all troops)
	static boolean reneeAsLancer = false;
	static boolean hectorAsInfantry = false;

	public static void main(String[] args) {
		System.out.printf("").println();
		System.out.printf("").println();
		calcBestBearRatio();
		System.out.printf("").println();
		System.out.printf("%.1f/%.1f/%.1f\t%.2e", 0.1d, 15.8d, 84.1d, calcBearDmg(1, 25000, 158110)).println();
		System.out.printf("%.1f/%.1f/%.1f\t%.2e", 0.1d, 15.8d, 10d, calcBearDmg(1, 25000, 15000)).println();
		System.out.printf("").println();
		System.out.printf("%.1f/%.1f/%.1f\t%.2e", 2.6d, 13.7d, 83.6d, calcBearDmg(2600, 13700, 83600)).println();
		System.out.printf("%.1f/%.1f/%.1f\t%.2e", 1.9d, 25.8d, 72.1d, calcBearDmg(1900, 25800, 72100)).println();
		System.out.printf("%.1f/%.1f/%.1f\t%.2e", 1.0d, 10.0d, 89.0d, calcBearDmg(1000, 10000, 89000)).println();
		System.out.printf("%.1f/%.1f/%.1f\t%.2e", 5.0d, 5.0d, 90.0d, calcBearDmg(5000, 5000, 90000)).println();
		System.out.printf("%.1f/%.1f/%.1f\t%.2e", 1.0d, 5.0d, 94.0d, calcBearDmg(1000, 5000, 94000)).println();
		System.out.printf("%.1f/%.1f/%.1f\t%.2e", 0.01d, 6.0d, 94.0d, calcBearDmg(1, 5999, 94000)).println();
		System.out.printf("%.1f/%.1f/%.1f\t%.2e", 10d, 40d, 50d, calcBearDmg(10000, 40000, 50000)).println();
		System.out.printf("%.1f/%.1f/%.1f\t%.2e", 1d, 1d, 98d, calcBearDmg(1000, 1000, 98000)).println();
	}

	private static void calcBestBearRatio() {
		int inf = 0;
		int lanc = 0;
		int mm = 0;
		int sum = 0;
		while (sum < 100000) {
			double infDmg = calcBearDmg(inf + 1, lanc, mm);
			double lancDmg = calcBearDmg(inf, lanc + 1, mm);
			double mmDmg = calcBearDmg(inf, lanc, mm + 1);

			if (infDmg > lancDmg && infDmg > mmDmg)
				inf++;
			else if (lancDmg > infDmg && lancDmg > mmDmg)
				lanc++;
			else
				mm++;
			sum = (inf + lanc + mm);
		}
		System.out.println(sum + " troops: " + inf + " inf. " + lanc + " lanc. " + mm + "mm.\t" + (1000 * inf / sum) / 10d
				+ "/" + (1000 * lanc / sum) / 10d + "/" + (1000 * mm / sum) / 10d);
	}

	private static double calcBearDmg(int inf, int lanc, int mm) {
		int min = Math.min(5000, (inf + lanc + mm));
		double minFactor = Math.sqrt(min);

		double actualInf = Math.sqrt(inf) * minFactor;
		// manually change the infantry hero to your needs.
		double infDmg = actualInf * inft10fc5 * whaleJero * getOtherLancerDmg() * getInfHectorDmg();

		double actualLanc = Math.sqrt(lanc) * minFactor;
		// manually change the lancer hero to your needs.
		double lancDmg = actualLanc * lanct10fc5 * whaleMia * getLancerLancerDmg();

		double actualMm = Math.sqrt(mm) * minFactor;
		// manually change the marksman hero to your needs.
		double mmDmg = actualMm * mmt11fc5 * whaleBrad * getOtherLancerDmg() * getMarksHectorDmg();

		return infDmg + lancDmg + mmDmg;
	}

	private static double getLancerLancerDmg() {
		if (reneeAsLancer)
			return renneLancerSkill;
		return 1;
	}

	private static double getOtherLancerDmg() {
		if (reneeAsLancer)
			return renneOtherSkill;
		return 1;
	}

	private static double getInfHectorDmg() {
		if (hectorAsInfantry)
			return 1.672;
		return 1;
	}
	
	private static double getMarksHectorDmg() {
		if (hectorAsInfantry)
			return 1.1168;
		return 1;
	}
}
