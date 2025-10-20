package com.cherry.golf.scorekeeper;

import java.util.ArrayList;

import com.cherry.golf.scorekeeper.domain.HoleStatistics;

/**
 * TODO - Fill in description.
 */
public class Session {

	public String getCourse() {
		return courseId;
	}

	public void setCourseId(final String courseId) {
		this.courseId = courseId;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(final String userId) {
		this.userId = userId;
	}

	private String courseId;
	private String userId;

}
