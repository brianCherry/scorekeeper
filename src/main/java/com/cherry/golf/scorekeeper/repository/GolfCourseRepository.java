package com.cherry.golf.scorekeeper.repository;

import java.util.HashMap;
import java.util.Map;

import com.cherry.golf.scorekeeper.domain.GolfCourse;

/**
 * TODO - Fill in description.
 */
public class GolfCourseRepository {
	private static GolfCourseRepository instance;

	private static Map<String, GolfCourse> golfCourses = new HashMap<String, GolfCourse>();
	private GolfCourseRepository(){}

	public static GolfCourseRepository getInstance(){
		if(instance == null){
			instance = new GolfCourseRepository();
		}
		return instance;
	}

	public static GolfCourse getCourse(String courseId) {
		return golfCourses.get(courseId);
	}

	public static void addCourse(GolfCourse golfCourse) {
		golfCourses.put(golfCourse.getCourseId(), golfCourse);
	}
}
