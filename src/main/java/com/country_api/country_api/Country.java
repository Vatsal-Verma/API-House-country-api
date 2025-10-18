package com.country_api.country_api;

import java.util.List;

public class Country {

    private String name;
    private String capital;
    private String region;
    private long population;
    private double area;
    private String currency;
    private List<String> languages;
    private List<String> timezones;
    private String flag;

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCapital() { return capital; }
    public void setCapital(String capital) { this.capital = capital; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public long getPopulation() { return population; }
    public void setPopulation(long population) { this.population = population; }

    public double getArea() { return area; }
    public void setArea(double area) { this.area = area; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public List<String> getLanguages() { return languages; }
    public void setLanguages(List<String> languages) { this.languages = languages; }

    public List<String> getTimezones() { return timezones; }
    public void setTimezones(List<String> timezones) { this.timezones = timezones; }

    public String getFlag() { return flag; }
    public void setFlag(String flag) { this.flag = flag; }
}
