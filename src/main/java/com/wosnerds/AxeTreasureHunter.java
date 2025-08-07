package com.wosnerds;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.function.Function;
import java.util.stream.Collectors;

public class AxeTreasureHunter {

	private static int weightUltimateTreasure = 2;
	private static int weightDefault = 10;
	private static int numberDefaultTiles = 7 + 6 + 5 + 4 + 3;

	public static void main(String[] args) {

		ArrayList<Integer> results = new ArrayList<>();

		for (int i = 0; i < 100000; i++) {

			int n = 0;
			boolean found = false;

			while (!found) {
				n++;

				double localUltimateWeight = getUltimateWeight(n);

				double chance = localUltimateWeight / getTotalRemainingWeight(n, localUltimateWeight);

				double r = Math.random();
				if (r < chance)
					found = true;
			}
			results.add(n);
		}

		System.out.println("avg of normal stage: " + results.stream().map(x -> Math.min(x, 14)).collect(Collectors.averagingInt(x -> x)));
		System.out.println("avg of supreme stage: " + results.stream().map(x -> Math.min(x, 22)).collect(Collectors.averagingInt(x -> x)));
		System.out.println();
		printHistogram(results);
	}

	private static void printHistogram(ArrayList<Integer> results) {
		Map<Integer, Long> a = results.stream()
				.collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

		Long[] arr = new Long[27];

		long max = 0;
		for (Iterator<Entry<Integer, Long>> iterator = a.entrySet().iterator(); iterator.hasNext();) {
			Entry<Integer, Long> entry = iterator.next();

			arr[entry.getKey()] = entry.getValue();
			max = Math.max(max, entry.getValue());
		}

		for (int i = 1; i < arr.length; i++) {
			Long l = arr[i];
			if (l == null)
				l = 0l;
			System.out.println(
					" #" + i + "\t" + l + "\t" + String.join("", Collections.nCopies(printRatio(l, max), "*")));
		}

	}

	private static int printRatio(Long l, long max) {
		return (int) (20 * l / max);
	}

	private static double getUltimateWeight(int n) {
		int weight = weightUltimateTreasure;
		if (n > 6)
			weight = 5;
		if (n > 12)
			weight = 10;
		if (n > 18)
			weight = 20;
		return weight;
	}

	private static double getTotalRemainingWeight(int n, double ultimateWeight) {
		double remainingDefaultWeight = (numberDefaultTiles - n) * weightDefault;

		return remainingDefaultWeight + ultimateWeight;
	}

}
