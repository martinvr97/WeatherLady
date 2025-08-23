package org.example.dao;

import org.example.entity.Location;
import org.example.entity.WeatherData;
import org.example.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class LocationDAO {

    public void saveLocation(Location location) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = session.beginTransaction();
        session.persist(location);
        transaction.commit();
    }
    public Location getLocationByCityAndCountry(String city, String country) {
        Session session = HibernateUtil.getSession();
        Transaction transaction = session.beginTransaction();

        String hql = "FROM Location WHERE city = :city AND country = :country";
        Query<Location> query = session .createQuery(hql, Location.class);
        query.setParameter("city", city);
        query.setParameter("country", country);

        Location location = query.uniqueResult(); //kthen vtm nje location qe perputhet
        transaction.commit();
        return location;
    }

    //Metode qe printon lokacionet, si ta permiresoj strukturen e kodit?
    public void printLocations(){
        Session session = HibernateUtil.getSession();
        Transaction transaction = session.beginTransaction();

        String hql = "FROM Location l";
        Query<Location> query = session.createQuery(hql, Location.class);
        List<Location> locationList = query.list();
        transaction.commit();

        for (Location l : locationList) {
            System.out.println(l.toString());;
            System.out.println();
        }
    }
    //E njejta gje si metoda me siper, versioni Athina
    public List<Location> getAllLocations(){
        Session session = HibernateUtil.getSession();
        Transaction transaction = session.beginTransaction();

        List<Location> locations = session.createQuery("FROM Location", Location.class).list();
        transaction.commit();

        return  locations;
    }
}
