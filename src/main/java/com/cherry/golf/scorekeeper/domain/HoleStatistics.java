package com.cherry.golf.scorekeeper.domain;

/**
 * TODO - Fill in description.
 */
public class HoleStatistics {

	// Maybe convert this to an enum
	private Integer holeNumber;

	private Integer holePar;

	//Scoring Stats
	private Integer score;

	private Integer numberPutts;

	private Integer distanceFromPin;

	// Sand Stats
	private boolean fairwayBunker;
	private boolean greenBunker;

	private boolean fairwayHit;

	// Maybe convert this to an enum
	private String clubOffTeeBox;

	public Integer getHoleNumber() {
		return holeNumber;
	}

	public void setHoleNumber(final Integer holeNumber) {
		this.holeNumber = holeNumber;
	}

	public Integer getScore() {
		return score;
	}

	public void setScore(final Integer score) {
		this.score = score;
	}

	public Integer getNumberPutts() {
		return numberPutts;
	}

	public void setNumberPutts(final Integer numberPutts) {
		this.numberPutts = numberPutts;
	}

	public Integer getDistanceFromPin() {
		return distanceFromPin;
	}

	public void setDistanceFromPin(final Integer distanceFromPin) {
		this.distanceFromPin = distanceFromPin;
	}

	public boolean isFairwayBunker() {
		return fairwayBunker;
	}

	public void setFairwayBunker(final boolean fairwayBunker) {
		this.fairwayBunker = fairwayBunker;
	}

	public boolean isGreenBunker() {
		return greenBunker;
	}

	public void setGreenBunker(final boolean greenBunker) {
		this.greenBunker = greenBunker;
	}

	public boolean isFairwayHit() {
		return fairwayHit;
	}

	public void setFairwayHit(final boolean fairwayHit) {
		this.fairwayHit = fairwayHit;
	}

	public String getClubOffTeeBox() {
		return clubOffTeeBox;
	}

	public void setClubOffTeeBox(final String clubOffTeeBox) {
		this.clubOffTeeBox = clubOffTeeBox;
	}

	public Integer getHolePar() {
		return holePar;
	}

	public void setHolePar(final Integer holePar) {
		this.holePar = holePar;
	}
}
