package dao;

import entity.User;
import org.hibernate.Session;
import org.hibernate.Transaction;
import util.HibernateUtil;

import java.util.List;

public class UserDao {

    // CREATE
    public void save(User user) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.persist(user);

        tx.commit();
        session.close();
    }

    // READ BY ID
    public User getById(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();

        User user = session.get(User.class, id);

        session.close();
        return user;
    }

    // READ ALL
    public List<User> getAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();

        List<User> users = session
                .createQuery("FROM User", User.class)
                .getResultList();

        session.close();
        return users;
    }

    // UPDATE
    public void update(User user) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.merge(user);

        tx.commit();
        session.close();
    }

    // DELETE BY ID
    public void delete(Long id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        User user = session.get(User.class, id);
        if (user != null) {
            session.remove(user);
        }

        tx.commit();
        session.close();
    }

    // DELETE ALL
    public void deleteAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        session.createMutationQuery("DELETE FROM User").executeUpdate();

        tx.commit();
        session.close();
    }
    public List<User> getUsersByHouse(String house) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.createQuery(
                            "FROM User u WHERE u.address.house = :house", User.class)
                    .setParameter("house", house)
                    .getResultList();
        }
    }
}