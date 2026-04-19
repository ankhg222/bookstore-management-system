package dao;

import model.User_23110236;
import util.JPAUtil_23110236;

import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import java.util.Date;
import java.util.List;

public class UserDAO_23110236 {
    
    public User_23110236 findByEmail(String email) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            TypedQuery<User_23110236> query = em.createQuery(
                "SELECT u FROM User_23110236 u WHERE u.email = :email", User_23110236.class);
            query.setParameter("email", email);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }
    
    public User_23110236 findByEmailAndPassword(String email, String password) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            TypedQuery<User_23110236> query = em.createQuery(
                "SELECT u FROM User_23110236 u WHERE u.email = :email AND u.passwd = :password", User_23110236.class);
            query.setParameter("email", email);
            query.setParameter("password", password);
            return query.getSingleResult();
        } catch (NoResultException e) {
            return null;
        } finally {
            em.close();
        }
    }
    
    public void save(User_23110236 user) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            em.getTransaction().begin();
            if (user.getId() == null) {
                user.setSignupDate(new Date());
                em.persist(user);
            } else {
                em.merge(user);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    public void updateLastLogin(Integer userId) {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            em.getTransaction().begin();
            User_23110236 user = em.find(User_23110236.class, userId);
            if (user != null) {
                user.setLastLogin(new Date());
                em.merge(user);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            throw e;
        } finally {
            em.close();
        }
    }
    
    public List<User_23110236> findAll() {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            TypedQuery<User_23110236> query = em.createQuery(
                "SELECT u FROM User_23110236 u ORDER BY u.id", User_23110236.class);
            return query.getResultList();
        } finally {
            em.close();
        }
    }
    
    public long countAll() {
        EntityManager em = JPAUtil_23110236.getEntityManager();
        try {
            TypedQuery<Long> query = em.createQuery(
                "SELECT COUNT(u) FROM User_23110236 u", Long.class);
            return query.getSingleResult();
        } finally {
            em.close();
        }
    }
}