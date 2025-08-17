package org.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

import java.util.UUID;

@Entity
public class Location {

    @Id
    private UUID id; //universal Unique Identifier, ka nje madhesi prej 16 byte ose 128 bit (me i madh se long)
    private String city;
    private String region;
    private String country;
    private double latitude; //koordinatat gjeografike
    private double longitude;

    public Location() {
    }

    public Location(UUID id, String city, String region, double latitude, String country, double longitude) {
        this.id = UUID.randomUUID();
        this.city = city;
        this.region = region;
        this.latitude = latitude;
        this.country = country;
        this.longitude = longitude;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public double getLatitude() {
        return latitude;
    }

    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }

    @Override
    public String toString() {
        return "Location{" +
                "id=" + id +
                ", city='" + city + '\'' +
                ", region='" + region + '\'' +
                ", country='" + country + '\'' +
                ", latitude=" + latitude +
                ", longitude=" + longitude +
                '}';
    }
}
