package com.cherry.golf.scorekeeper.domain;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * TODO - Fill in description.
 */
public class GolfRound {

	private String courseId;
	private String userId;

	private Integer stokePlayScore = 0;

	private Integer chicagoScore = 0;
	private Integer holesPlayed = 0;

	private Integer totalScore = 0;

	private Map<Integer, HoleStatistics> roundStatistics = new HashMap<>();

	public GolfRound(String userId, String courseId) {
		this.courseId = courseId;
		this.userId = userId;
	}

	public Map<Integer, HoleStatistics> getRoundStatistics() {
		return roundStatistics;
	}

	public void setRoundStatistics(final Map<Integer, HoleStatistics> roundStatistics) {
		this.roundStatistics = roundStatistics;
	}

	public String getCourse() {
		return courseId;
	}

	private void setCourse(final String courseId) {
		this.courseId = courseId;
	}
	public Integer getStokePlayScore() {
		return stokePlayScore;
	}

	public void setStokePlayScore(final Integer stokePlayScore) {
		this.stokePlayScore = stokePlayScore;
	}

	public Integer getChicagoScore() {
		return chicagoScore;
	}

	public void setChicagoScore(final Integer chicagoScore) {
		this.chicagoScore = chicagoScore;
	}

	public Integer getHolesPlayed() {
		return holesPlayed;
	}

	public void setHolesPlayed(final Integer holesPlayed) {
		this.holesPlayed = holesPlayed;
	}

	public Integer getTotalScore() {
		return totalScore;
	}

	public void setTotalScore(final Integer totalScore) {
		this.totalScore = totalScore;
	}
}
