package com.cherry.golf.scorekeeper.controllers;

import com.cherry.golf.scorekeeper.Session;
import com.cherry.golf.scorekeeper.domain.GolfCourse;
import com.cherry.golf.scorekeeper.domain.GolfRound;
import com.cherry.golf.scorekeeper.exceptions.InvalidGolfCourseException;
import com.cherry.golf.scorekeeper.repository.GolfCourseRepository;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * TODO - Fill in description.
 */
@Controller
@EnableAutoConfiguration
public class GolfCourseController {

	static GolfCourseRepository golfCourseRepository = GolfCourseRepository.getInstance();


	@RequestMapping(value = "/addCourse", method = RequestMethod.POST)
	@ResponseBody
	public String addCourse(@RequestBody GolfCourse golfCourse) throws InvalidGolfCourseException {

		if(!validateGolfCourse(golfCourse))
			throw new InvalidGolfCourseException("Golf Course Failed Validation.");

		golfCourseRepository.addCourse(golfCourse);

		return "New Golf Course added: " + golfCourse.getCourseName();

	}

	boolean validateGolfCourse(GolfCourse golfCourse) {
		//TODO implement validation logic.
		return true;
	}

}
