package sk.tuke.gamestudio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;
import sk.tuke.gamestudio.entity.Score;

import java.util.Arrays;
import java.util.List;

public class ScoreServiceRestClient implements ScoreService{
    private final String url = "http://localhost:8080/api/score";

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public void addScore(Score score) throws GameStudioException{
        restTemplate.postForEntity(url, score, Score.class);
    }

    @Override
    public List<Score> getTopScores(String game) throws GameStudioException{
        Score[] scores = restTemplate.getForEntity(url + "/" + game, Score[].class).getBody();
        return Arrays.asList(scores);
    }

    @Override
    public void reset() throws GameStudioException {
        throw new UnsupportedOperationException("Reset not supported via web service");
    }
}