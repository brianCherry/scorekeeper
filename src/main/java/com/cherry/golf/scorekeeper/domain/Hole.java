package com.cherry.golf.scorekeeper.domain;

/**
 * TODO - Fill in description.
 */
public class Hole {
	private Integer par;
	private Integer distance;
	private boolean dogLegLeft;
	private boolean dogLegRight;

	public Integer getPar() {
		return par;
	}

	public void setPar(final Integer par) {
		this.par = par;
	}

	public Integer getDistance() {
		return distance;
	}

	public void setDistance(final Integer distance) {
		this.distance = distance;
	}

	public boolean isDogLegLeft() {
		return dogLegLeft;
	}

	public void setDogLegLeft(final boolean dogLegLeft) {
		this.dogLegLeft = dogLegLeft;
	}

	public boolean isDogLegRight() {
		return dogLegRight;
	}

	public void setDogLegRight(final boolean dogLegRight) {
		this.dogLegRight = dogLegRight;
	}


}
