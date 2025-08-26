package app.utils;

import app.config.HibernateConfig;
import app.entities.Point;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Query;
import jakarta.persistence.TypedQuery;

import java.util.List;

public class DAO {
    EntityManagerFactory emf = HibernateConfig.getEntityManagerFactory();
    EntityManager em = emf.createEntityManager();

    public int beginTransaction() {
        try {
            em.getTransaction().begin();
            for (int i = 0; i < 1000; i++) {
                Point p = new Point(i, i);
                em.persist(p);
            }
            em.getTransaction().commit();
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int createQuery1() {
        try {
            Query q1 = em.createQuery("SELECT COUNT(p) FROM Point p");
            System.out.println("Total Points: " + q1.getSingleResult());
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int createQuery2() {
        try {
            Query q2 = em.createQuery("SELECT AVG(p.x) FROM Point p");
            System.out.println("Average X: " + q2.getSingleResult());
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int retrieveObjects() {
        try {
            TypedQuery<Point> query = em.createQuery("SELECT p FROM Point p", Point.class);
            List<Point> results = query.getResultList();
            for (Point p : results) {
                System.out.println(p);
            }
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int closeConnection() {
        try {
            em.close();
            emf.close();
            return 1;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}

