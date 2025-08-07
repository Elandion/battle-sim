package com.wosnerds;


public class AmbusherStrategy implements TargetStrategy {

	@Override
	public Object getTarget(Object... list) {
		// TODO: make it work if only infantry and marksmen are present
		if (list.length >= 3) {
			//if (list[2].cntCurrent > 0)
				return list[2];
		}
		for (int i = 0; i < list.length; i++) {
			//if (list[i].cntCurrent > 0)
				return list[i];
		}
		return null;
	}

}
