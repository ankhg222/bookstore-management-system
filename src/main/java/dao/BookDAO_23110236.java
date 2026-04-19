package dao;

import model.Book_23110236;
import model.Rating_23110236;
import util.JPAUtil_23110236;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class BookDAO_23110236 {
    
    public List<Book_23110236> findAll() {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            TypedQuery<Book_23110236> query = em.createQuery(
                "SELECT b FROM Book_23110236 b ORDER BY b.bookId", Book_23110236.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Book_23110236> findAllWithPaging(int offset, int limit) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            // Step 1: paginate on IDs to avoid collection fetch pagination issues
            List<Integer> ids = em.createQuery(
                "SELECT b.bookId FROM Book_23110236 b ORDER BY b.bookId", Integer.class)
                .setFirstResult(offset)
                .setMaxResults(limit)
                .getResultList();

            if (ids.isEmpty()) {
                return java.util.Collections.emptyList();
            }

            // Step 2: fetch books with authors initialized
            TypedQuery<Book_23110236> query = em.createQuery(
                "SELECT DISTINCT b FROM Book_23110236 b " +
                "LEFT JOIN FETCH b.bookAuthors ba " +
                "LEFT JOIN FETCH ba.author " +
                "WHERE b.bookId IN :ids ORDER BY b.bookId", Book_23110236.class);
            query.setParameter("ids", ids);
            return query.getResultList();
        } finally {
            em.close();
        }
    }

    public java.util.Map<Integer, Long> findRatingCountsByBookIds(java.util.List<Integer> ids) {
        if (ids == null || ids.isEmpty()) {
            return java.util.Collections.emptyMap();
        }
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            List<Object[]> rows = em.createQuery(
                "SELECT r.bookId, COUNT(r) FROM Rating_23110236 r WHERE r.bookId IN :ids GROUP BY r.bookId",
                Object[].class)
                .setParameter("ids", ids)
                .getResultList();
            java.util.Map<Integer, Long> map = new java.util.HashMap<>();
            for (Object[] row : rows) {
                map.put((Integer) row[0], (Long) row[1]);
            }
            return map;
        } finally {
            em.close();
        }
    }
    
    public Book_23110236 findById(Integer id) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            return em.find(Book_23110236.class, id);
        } finally {
            em.close();
        }
    }
    
    public Book_23110236 findByIdWithAuthors(Integer id) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            TypedQuery<Book_23110236> query = em.createQuery(
                "SELECT DISTINCT b FROM Book_23110236 b LEFT JOIN FETCH b.bookAuthors ba LEFT JOIN FETCH ba.author WHERE b.bookId = :id", 
                Book_23110236.class);
            query.setParameter("id", id);
            return query.getSingleResult();
        } catch (Exception e) {
            return null;
        } finally {
            em.close();
        }
    }
    
    public List<Rating_23110236> findRatingsByBookId(Integer bookId) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            TypedQuery<Rating_23110236> query = em.createQuery(
                "SELECT r FROM Rating_23110236 r JOIN FETCH r.user WHERE r.bookId = :bookId ORDER BY r.user.id", 
                Rating_23110236.class);
            query.setParameter("bookId", bookId);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public void save(Book_23110236 book) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            em.getTransaction().begin();
            if (book.getBookId() == null) {
                em.persist(book);
            } else {
                em.merge(book);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    public void delete(Integer id) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            em.getTransaction().begin();
            Book_23110236 book = em.find(Book_23110236.class, id);
            if (book != null) {
                em.remove(book);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    public long countAll() {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(b) FROM Book_23110236 b", Long.class);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
}