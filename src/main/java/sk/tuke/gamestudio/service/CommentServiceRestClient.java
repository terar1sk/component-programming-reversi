package sk.tuke.gamestudio.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.client.RestTemplate;
import sk.tuke.gamestudio.entity.Comment;

import java.util.Arrays;
import java.util.List;

public class CommentServiceRestClient implements CommentService {
    private final String url = "http://localhost:8080/api/comment";

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public void addComment(Comment comment) throws GameStudioException {
        restTemplate.postForEntity(url, comment, Comment.class);
    }

    @Override
    public List<Comment> getComments(String game) throws GameStudioException {
        Comment[] comments = restTemplate.getForEntity(url + "/" + game, Comment[].class).getBody();
        return Arrays.asList(comments);
    }

    @Override
    public void reset() throws GameStudioException {
        throw new UnsupportedOperationException("Reset not supported via web service");
    }
}
