package util;

import entity.User;
import entity.UserAddress;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {

    private static final SessionFactory sessionFactory =
            new Configuration()
                    .configure() // читает hibernate.cfg.xml
                    .addAnnotatedClass(User.class)        //  РЕГИСТРАЦИЯ ENTITY
                    .addAnnotatedClass(UserAddress.class) //
                    .buildSessionFactory();

    public static SessionFactory getSessionFactory() {
        return sessionFactory;
    }
}