package dao;

import model.Rating_23110236;
import util.JPAUtil_23110236;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;

public class RatingDAO_23110236 {
    
    public void save(Rating_23110236 rating) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            em.getTransaction().begin();
            // Check if rating exists
            Rating_23110236 existingRating = em.find(Rating_23110236.class, 
                new model.RatingId_23110236(rating.getUserId(), rating.getBookId()));
            
            if (existingRating != null) {
                // Update existing rating
                existingRating.setRating(rating.getRating());
                existingRating.setReviewText(rating.getReviewText());
                em.merge(existingRating);
            } else {
                // Create new rating
                em.persist(rating);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    public Rating_23110236 findByUserAndBook(Integer userId, Integer bookId) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            return em.find(Rating_23110236.class, 
                new model.RatingId_23110236(userId, bookId));
        } finally {
            em.close();
        }
    }
    
    public long countAll() {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(r) FROM Rating_23110236 r", Long.class);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
}