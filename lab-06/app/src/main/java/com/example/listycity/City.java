package com.example.listycity;

/**
 *  This is a class that defines a City
 */
public class City implements Comparable<City>{
    /**
     * Name of the city
     */
    private String city;
    /**
     * Province of the city
     */
    private String province;

    /**
     * Constructs a City with a name and province
     * @param city
     *     Name of a city
     * @param province
     *     Province of a city
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Gets the city name
     * @return
     *     Return city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Gets the province name
     * @return
     *     Return province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     *
     * @param o
     *     Other city
     * @return
     *     Return negative int if less than other, 0 if equal, positive int if higher
     */
    public int compareTo(City o){
        return this.city.compareTo(o.getCityName());
    }
}
