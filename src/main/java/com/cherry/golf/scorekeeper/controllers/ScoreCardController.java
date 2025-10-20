package com.cherry.golf.scorekeeper.controllers;

import com.cherry.golf.scorekeeper.exceptions.MissingRoundException;
import com.cherry.golf.scorekeeper.Session;
import com.cherry.golf.scorekeeper.domain.GolfRound;
import com.cherry.golf.scorekeeper.domain.HoleStatistics;
import com.cherry.golf.scorekeeper.repository.GolfCourseRepository;
import com.cherry.golf.scorekeeper.repository.ScoreCardRepository;
import com.cherry.golf.scorekeeper.service.ScoreCalculator;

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
public class ScoreCardController {


	GolfCourseRepository golfCourseRepository = GolfCourseRepository.getInstance();
	ScoreCardRepository scoreCardRepository = ScoreCardRepository.getInstance();


	@Value("${spring.datasource.url}")
	private static String databaseURL;

	@RequestMapping("/")
	@ResponseBody
	String home() {
		System.out.println("Connecting to datasource" + databaseURL);
		return "Hello World!";
	}

	@RequestMapping(value = "/addRound/{userId}", method = RequestMethod.POST)
	@ResponseBody
	String addRound(@PathVariable String userId, @RequestBody Session userSession) {

		GolfRound currentRound = new GolfRound(userId,userSession.getCourse());
		scoreCardRepository.addRound(userId,currentRound);
		return "New Round Created for user " + userId + " on Course " + userSession.getCourse();
	}

	@RequestMapping(value="/scoreHole/{userId}", method = RequestMethod.POST)
	@ResponseBody
	GolfRound scoreHole(@PathVariable String userId, @RequestBody HoleStatistics holeScore) throws MissingRoundException {
		GolfRound currentRound = scoreCardRepository.getRound(userId);

		if(currentRound == null) {
			throw new MissingRoundException("Must Start round before adding a score for user " + userId);
		}
		holeScore.setHolePar(ScoreCalculator.getHoleParByCourse(currentRound.getCourse(), holeScore.getHoleNumber()));
		currentRound.getRoundStatistics().put(holeScore.getHoleNumber(), holeScore);


		currentRound.setHolesPlayed(currentRound.getRoundStatistics().size());
		return currentRound;
	}

}
