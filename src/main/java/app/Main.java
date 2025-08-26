package app;
import app.utils.DAO;


public class Main {
    public static void main(String[] args) {
        DAO dao = new DAO();
        dao.beginTransaction();
        dao.createQuery1();
        dao.createQuery2();
        dao.retrieveObjects();
        dao.closeConnection();
    }
}