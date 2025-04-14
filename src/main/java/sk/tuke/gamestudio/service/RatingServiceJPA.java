package sk.tuke.gamestudio.service;

import sk.tuke.gamestudio.entity.Rating;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

@Transactional
public class RatingServiceJPA implements RatingService{

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    public void setRating(Rating rating) throws RatingException{
        try{
            Rating existingRating = entityManager.createNamedQuery("Rating.getRating", Rating.class)
                    .setParameter("game", rating.getGame())
                    .setParameter("player", rating.getPlayer())
                    .getSingleResult();
            existingRating.setRating(rating.getRating());
            existingRating.setRatedOn(rating.getRatedOn());
            entityManager.merge(existingRating);
        }catch(NoResultException e){
            entityManager.persist(rating);
        }catch (Exception e){
            throw new RatingException("Error setting rating", e);
        }
    }

    @Override
    public int getAverageRating(String game) throws RatingException{
        try{
            Number avg = (Number) entityManager.createNamedQuery("Rating.getAverageRating")
                    .setParameter("game", game)
                    .getSingleResult();
            return avg != null ? avg.intValue() : 0;
        }catch (Exception e){
            throw new RatingException("Error getting average rating", e);
        }
    }

    @Override
    public int getRating(String game, String player) throws RatingException{
        try{
            Rating rating = entityManager.createNamedQuery("Rating.getRating", Rating.class)
                    .setParameter("game", game)
                    .setParameter("player", player)
                    .getSingleResult();
            return rating.getRating();
        }catch(NoResultException e){
            return 0;
        }catch(Exception e){
            throw new RatingException("Error getting rating", e);
        }
    }

    @Override
    public void reset() throws RatingException{
        try{
            entityManager.createNamedQuery("Rating.resetRatings").executeUpdate();
        }catch(Exception e){
            throw new RatingException("Error resetting ratings", e);
        }
    }
}