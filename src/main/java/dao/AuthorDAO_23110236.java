package dao;

import model.Author_23110236;
import util.JPAUtil_23110236;

import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import java.util.List;

public class AuthorDAO_23110236 {
    
    public List<Author_23110236> findAll() {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            TypedQuery<Author_23110236> query = em.createQuery(
                "SELECT a FROM Author_23110236 a ORDER BY a.authorId", Author_23110236.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public List<Author_23110236> findAllWithPaging(int offset, int limit) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            TypedQuery<Author_23110236> query = em.createQuery(
                "SELECT a FROM Author_23110236 a ORDER BY a.authorId", Author_23110236.class);
            query.setFirstResult(offset);
            query.setMaxResults(limit);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public Author_23110236 findById(Integer id) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            return em.find(Author_23110236.class, id);
        } finally {
            em.close();
        }
    }
    
    public void save(Author_23110236 author) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            em.getTransaction().begin();
            if (author.getAuthorId() == null) {
                em.persist(author);
            } else {
                em.merge(author);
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
            Author_23110236 author = em.find(Author_23110236.class, id);
            if (author != null) {
                em.remove(author);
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
                "SELECT COUNT(a) FROM Author_23110236 a", Long.class);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
}