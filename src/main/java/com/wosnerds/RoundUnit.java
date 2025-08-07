package com.wosnerds;

import java.util.ArrayList;
import java.util.List;

public class RoundUnit {
	int nbUnit;
	int round;
	List<TurnDetail> details = new ArrayList<>();
	
	public int getNbUnit() {
		return nbUnit;
	}
	
	public void setNbUnit(int nbUnit) {
		this.nbUnit = nbUnit;
	}
	
	public int getRound() {
		return round;
	}
	
	public void setRound(int round) {
		this.round = round;
	}
	
	public List<TurnDetail> getDetails() {
		return details;
	}
}
