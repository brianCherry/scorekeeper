package com.cherry.golf.scorekeeper.repository;

import java.util.HashMap;
import java.util.Map;

import com.cherry.golf.scorekeeper.domain.GolfRound;

/**
 * TODO - Fill in description.
 */
public class ScoreCardRepository {

	private static ScoreCardRepository instance;
	private static Map<String, GolfRound> scoreCardRepository;


	private ScoreCardRepository(){
		scoreCardRepository = new HashMap<>();
	}

	public static ScoreCardRepository getInstance(){
		if(instance == null){
			instance = new ScoreCardRepository();
		}
		return instance;
	}

	public static void addRound(String userId, GolfRound golfRound) {
		scoreCardRepository.put(userId, golfRound);
	}

	public static GolfRound getRound(String userId) {
		return scoreCardRepository.get(userId);
	}
}
