package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Score;
import javax.sql.DataSource;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ScoreServiceJdbc implements ScoreService{
    private static final String CREATE = "CREATE TABLE score (" +
            "player VARCHAR(64) NOT NULL, " +
            "game VARCHAR(64) NOT NULL, " +
            "points INTEGER NOT NULL, " +
            "played_on TIMESTAMP NOT NULL)";
    private static final String INSERT = "INSERT INTO score (player, game, points, played_on) VALUES (?, ?, ?, ?)";
    private static final String SELECT = "SELECT player, game, points, played_on FROM score " +
            "WHERE game = ? ORDER BY points DESC LIMIT 10";
    private static final String DELETE = "DELETE FROM score";

    private DataSource dataSource;
    public ScoreServiceJdbc(DataSource dataSource){
        this.dataSource = dataSource;
    }

    @Override
    public void addScore(Score score) throws GameStudioException{
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(INSERT)){
            ps.setString(1, score.getPlayer());
            ps.setString(2, score.getGame());
            ps.setInt(3, score.getPoints());
            ps.setTimestamp(4, new Timestamp(score.getPlayedOn().getTime()));
            ps.executeUpdate();
        }catch (SQLException e){
            throw new GameStudioException("Error when adding account", e);
        }
    }

    @Override
    public List<Score> getTopScores(String game) throws GameStudioException {
        List<Score> scores = new ArrayList<>();
        try (Connection connection = dataSource.getConnection();
             PreparedStatement ps = connection.prepareStatement(SELECT)) {
            ps.setString(1, game);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Score score = new Score(
                            rs.getString("player"),
                            rs.getString("game"),
                            rs.getInt("points"),
                            rs.getTimestamp("played_on")
                    );
                    scores.add(score);
                }
            }
        } catch (SQLException e) {
            throw new GameStudioException("Error when receiving top accounts", e);
        }
        return scores;
    }

    @Override
    public void reset() throws GameStudioException {
        try (Connection connection = dataSource.getConnection();
             Statement statement = connection.createStatement()) {
            statement.executeUpdate(DELETE);
        } catch (SQLException e) {
            throw new GameStudioException("Error when resetting invoices", e);
        }
    }
}
