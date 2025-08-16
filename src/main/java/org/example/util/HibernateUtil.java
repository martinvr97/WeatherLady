package org.example.util;

import org.example.entity.Location;
import org.example.entity.WeatherData;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
    //eshte nje objekt qe krijon dhe menaxhon sesionet ne hibernate
    //Session -> lidhje me bazen e te dhenave dhe perdoret per te
    //realizuar operacione si save, update delete ose search
    private static SessionFactory sessionFactory;

    // ky blloku statik ekzekutohet vetem nje here
    // kur inicializohet Hibernate
    static {
        try {
            //thirrjen e metodes configure per te lexuar file-in hibernate.cfg.xml
            //i cili permban te gjitha konfigurimet e hibernate
            sessionFactory = new Configuration().configure("hibernate.cfg.xml")
                    .addAnnotatedClass(Location.class)
                    .addAnnotatedClass(WeatherData.class)
                    //keto shtojne klasat qe kane annotation @Entity ose @Table
                    .buildSessionFactory();
        } catch (Throwable ex) {
            throw new ExceptionInInitializerError(ex);
        }
    }

    //Hapja e nje sesioni te ri
    public static Session getSession() {
        return sessionFactory.openSession();
    }
        //mbyllja e sessionit
        public static void shutdown() {
            sessionFactory.close();
        }
}

