package com.cherry.golf.scorekeeper.service;

import static java.lang.String.format;

import java.util.Map;

import com.cherry.golf.scorekeeper.exceptions.MissingHoleScoreException;
import com.cherry.golf.scorekeeper.constants.GolfConstants;
import com.cherry.golf.scorekeeper.domain.GolfCourse;
import com.cherry.golf.scorekeeper.domain.GolfRound;
import com.cherry.golf.scorekeeper.domain.Hole;
import com.cherry.golf.scorekeeper.domain.HoleStatistics;
import com.cherry.golf.scorekeeper.repository.GolfCourseRepository;

/**
 * TODO - Fill in description.
 */
public class ScoreCalculator {

	public static GolfRound getCurrentScore(GolfCourse currentCourse, GolfRound currentScoreCard) throws MissingHoleScoreException {
		int differenceFromParScore =  0 ;
		int totalScore = 0;
		for(Map.Entry<Integer, HoleStatistics> holeScore : currentScoreCard.getRoundStatistics().entrySet()) {
			Hole hole = currentCourse.getHoles().get(holeScore.getKey());
			if(hole == null || (hole.getPar().intValue() < 2 || hole.getPar().intValue() > 6) ) {
				String message = format("Missing or Incorrect Par Scole for hole {} on Course ({})", hole, currentCourse.getCourseName());
				throw new MissingHoleScoreException(message);
			}
			differenceFromParScore = differenceFromParScore + holeScore.getValue().getScore() - hole.getPar();
			totalScore = totalScore + holeScore.getValue().getScore();

		}
		currentScoreCard.setStokePlayScore(differenceFromParScore);
		currentScoreCard.setTotalScore(totalScore);
		return currentScoreCard;
	}


	public static GolfRound getChicagoScore(GolfCourse currentCourse, GolfRound currentScoreCard) throws MissingHoleScoreException {
		Integer score = new Integer(0);
		for(Map.Entry<Integer, HoleStatistics> holeScore : currentScoreCard.getRoundStatistics().entrySet()) {

			Hole hole = currentCourse.getHoles().get(holeScore.getKey());
			if(hole == null || (hole.getPar().intValue() < 2 || hole.getPar().intValue() > 6) ) {
				String message = format("Missing or Incorrect Par Scole for hole {} on Course ({})", hole, currentCourse.getCourseName());
				throw new MissingHoleScoreException(message);
			}
			Integer differenceFromPar = holeScore.getValue().getScore() - hole.getPar();
			Integer chicagoScore = new Integer(0);
			if (differenceFromPar.equals(GolfConstants.BOGEY))
				chicagoScore = 1;
			else if (differenceFromPar.equals(GolfConstants.PAR))
				chicagoScore = 2;
			else if (differenceFromPar.equals(GolfConstants.BIRDIE))
				chicagoScore = 4;
			else if (differenceFromPar.compareTo(GolfConstants.EAGLE) <= 0)
				chicagoScore = 8;

			score = score + chicagoScore;
		}
		currentScoreCard.setChicagoScore(score);
		return currentScoreCard;
	}

	public static Integer getHoleParByCourse(String course, Integer hole) {
		return GolfCourseRepository.getInstance().getCourse(course).getHoles().get(hole).getPar();
	}
}
