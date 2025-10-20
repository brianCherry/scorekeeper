package com.cherry.golf.scorekeeper.controllers;

import com.cherry.golf.scorekeeper.exceptions.MissingHoleScoreException;
import com.cherry.golf.scorekeeper.domain.GolfCourse;
import com.cherry.golf.scorekeeper.domain.GolfRound;
import com.cherry.golf.scorekeeper.repository.GolfCourseRepository;
import com.cherry.golf.scorekeeper.repository.ScoreCardRepository;
import com.cherry.golf.scorekeeper.service.ScoreCalculator;

import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * TODO - Fill in description.
 */
@Controller
@EnableAutoConfiguration
public class StatsController {

	@RequestMapping("/stats/scoreCard/{userId}")
	@ResponseBody
	GolfRound getStrokePlayScore(@PathVariable String userId) throws MissingHoleScoreException {
		ScoreCardRepository scoreCardRepository = ScoreCardRepository.getInstance();
		GolfRound currentRound = scoreCardRepository.getRound(userId);
		GolfCourseRepository golfCourseRepository = GolfCourseRepository.getInstance();
		GolfCourse golfCourse = golfCourseRepository.getCourse(currentRound.getCourse());
		ScoreCalculator.getCurrentScore(golfCourse, currentRound);
		ScoreCalculator.getChicagoScore(golfCourse, currentRound);
		return currentRound;
	}
}