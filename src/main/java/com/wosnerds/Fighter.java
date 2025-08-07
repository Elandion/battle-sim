package com.wosnerds;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.wosnerds.skills.Skill;

public class Fighter {

	private ChiefStats infStats;
	private ChiefStats lanStats;
	private ChiefStats mmStats;
	
	List<Skill> skills = new ArrayList<>();
	List<Troop> troops = new ArrayList<>();

	@Deprecated
	public Fighter() {
	}

	public Fighter(ChiefStats infantryStat, ChiefStats lancerStat, ChiefStats marksmanStat) {
		infStats = infantryStat;
		lanStats = lancerStat;
		mmStats = marksmanStat;
	}

	public Fighter(double singleStat) {

	}

	public void addTroop(Troop t) {
		troops.add(t);
	}
	
	public void addSkill(Skill skill) {
		final Skill finalSkill = skill;
		Optional<Skill> existingSkill = skills.stream().filter(x -> x.canCombine(finalSkill)).findAny();
			
		if (existingSkill.isPresent()) {
			skill = existingSkill.get().combine(skill);
			skills.remove(existingSkill.get());
		}
		skills.add(skill);
	}

	public void setStats(double att, double leth, double def, double hp) {
		infStats = new ChiefStats(att, leth, def, hp);
		lanStats = new ChiefStats(att, leth, def, hp);
		mmStats = new ChiefStats(att, leth, def, hp);
	}

	public ChiefStats getInfStats() {
		return infStats;
	}

	public void setInfStats(double att, double leth, double def, double hp) {
		infStats = new ChiefStats(att, leth, def, hp);
	}

	public ChiefStats getLanStats() {
		return lanStats;
	}

	public void setLanStats(double att, double leth, double def, double hp) {
		lanStats = new ChiefStats(att, leth, def, hp);
	}

	public ChiefStats getMmStats() {
		return mmStats;
	}

	public void setMarksmanStats(double att, double leth, double def, double hp) {
		mmStats = new ChiefStats(att, leth, def, hp);
	}

	public Troop getInfantry() {
		return getTroop(Infantry.class);
	}

	public Troop getLancer() {
		return getTroop(Lancer.class);
	}

	public Troop getMarksman() {
		return getTroop(Marksman.class);
	}

	private <T extends Troop> Troop getTroop(Class<T> cls) {
		List<Troop> result = new ArrayList<>();
		troops.stream().filter(t -> cls.isInstance(t)).forEach(i -> result.add(i));
		if (result.size() == 1)
			return result.get(0);
		return avgTroopData(result, cls);
	}

	private <T extends Troop> Troop avgTroopData(List<Troop> list, Class<T> cls) {
		int cnt = 0;
		double totalAtk = 0;
		double totalHp = 0;
		for (Troop troop : list) {
			totalAtk += troop.baseAttack * troop.cntInitial;
			totalHp += troop.baseHealth * troop.cntInitial;
			cnt += troop.cntInitial;
		}

		// crazy computation taken from SOS simulator
		double defense = 1, attack = 1;

		for (Troop troop : list) {
			attack *= Math.pow(troop.baseAttack, troop.cntInitial * troop.baseAttack / totalAtk);
			defense *= Math.pow(troop.baseHealth, troop.cntInitial * troop.baseHealth / totalHp);
		}
		try {
			Object newInstance = cls.getConstructors()[0].newInstance(cnt, attack, 10d, 10d, defense);
			return (Troop) newInstance;
		} catch (Exception e) {
			throw new RuntimeException(e);
		}
	}
}
