package com.wosnerds;


public class DefaultStrategy implements TargetStrategy {

	@Override
	public Object getTarget(Object... list) {
		for (int i = 0; i < list.length; i++) {
			//if (list[i].cntCurrent > 0)
				return list[i];
		}
		return null;
	}
}
