package com.cherry.golf.scorekeeper.domain;

import java.util.HashMap;

/**
 * TODO - Fill in description.
 */
public class GolfCourse {
	public GolfCourse() {};

	public GolfCourse(String courseId) {
		this.courseId = courseId;
	}

	private String courseId;
	private String courseName;
	private Integer rating;
	private Integer slope;
	private HashMap<Integer,Hole> holes;

	public String getCourseId() {
		return courseId;
	}

	public void setCourseId(final String courseId) {
		this.courseId = courseId;
	}

	public String getCourseName() {
		return courseName;
	}

	public void setCourseName(final String courseName) {
		this.courseName = courseName;
	}

	public Integer getRating() {
		return rating;
	}

	public void setRating(final Integer rating) {
		this.rating = rating;
	}

	public Integer getSlope() {
		return slope;
	}

	public void setSlope(final Integer slope) {
		this.slope = slope;
	}

	public HashMap<Integer, Hole> getHoles() {
		return holes;
	}

	public void setHoles(final HashMap<Integer, Hole> holes) {
		this.holes = holes;
	}
}
