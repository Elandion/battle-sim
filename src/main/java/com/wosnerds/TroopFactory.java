package com.wosnerds;

public class TroopFactory {

	public static Infantry InfT1(int cnt) {
		return new Infantry(cnt, 63, 10, 10, 189);
	}

	public static Infantry InfT2(int cnt) {
		return new Infantry(cnt, 94, 10, 10, 283);
	}

	public static Infantry InfT3(int cnt) {
		return new Infantry(cnt, 132, 10, 10, 397);
	}

	public static Infantry InfT4(int cnt) {
		return new Infantry(cnt, 172, 10, 10, 516);
	}

	public static Infantry InfT5(int cnt) {
		return new Infantry(cnt, 206, 10, 10, 619);
	}

	public static Infantry InfT6(int cnt) {
		return new Infantry(cnt, 243, 10, 10, 730);
	}

	public static Lancer LancT1(int cnt) {
		return new Lancer(cnt, 189, 10, 10, 63);
	}

	public static Lancer LancT2(int cnt) {
		return new Lancer(cnt, 283, 10, 10, 94);
	}

	public static Lancer LancT3(int cnt) {
		return new Lancer(cnt, 397, 10, 10, 132);
	}

	public static Lancer LancT4(int cnt) {
		return new Lancer(cnt, 516, 10, 10, 172);
	}

	public static Lancer LancT5(int cnt) {
		return new Lancer(cnt, 619, 10, 10, 206);
	}

	public static Lancer LancT6(int cnt) {
		return new Lancer(cnt, 730, 10, 10, 243);
	}

	public static Marksman MarksT1(int cnt) {
		return new Marksman(cnt, 252, 10, 10, 47);
	}

	public static Marksman MarksT2(int cnt) {
		return new Marksman(cnt, 378, 10, 10, 71);
	}

	public static Marksman MarksT3(int cnt) {
		return new Marksman(cnt, 529, 10, 10, 99);
	}

	public static Marksman MarksT4(int cnt) {
		return new Marksman(cnt, 688, 10, 10, 129);
	}

	public static Marksman MarksT5(int cnt) {
		return new Marksman(cnt, 825, 10, 10, 155);
	}

	public static Marksman MarksT6(int cnt) {
		return new Marksman(cnt, 974, 10, 10, 183);
	}

	public static Troop Bear() {
		return new Infantry(5000, 0, 0, 80, 999999999);
	}
	/**
	 * t10 fc5 "Attack":2387, "Health":448,
	 * 
	 * "Attack":1790, "Health":597,
	 * 
	 * "Attack":597, "Health":1790,
	 */
}
