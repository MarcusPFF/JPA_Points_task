package app.utils;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

class DAOTest {

    private static EntityManagerFactory emf;
    private static EntityManager em;
    private static DAO dao;

    @BeforeAll
    static void setup() {
        emf = app.config.HibernateConfig.getEntityManagerFactory();
        em = emf.createEntityManager();
        dao = new DAO();
    }

    @AfterAll
    static void teardown() {
        dao.closeConnection();
    }

    @Test
    void testBeginTransaction() {
        int result = dao.beginTransaction();
        assertEquals(1, result, "Transaction should complete successfully");
    }

    @Test
    void testCreateQuery1() {
        dao.beginTransaction();
        int result = dao.createQuery1();
        assertEquals(1, result, "Query1 should execute successfully");
    }

    @Test
    void testCreateQuery2() {
        dao.beginTransaction();
        int result = dao.createQuery2();
        assertEquals(1, result, "Query2 should execute successfully");
    }

    @Test
    void testRetrieveObjects() {
        dao.beginTransaction();
        int result = dao.retrieveObjects();
        assertEquals(1, result, "RetrieveObjects should execute successfully");
    }
}
