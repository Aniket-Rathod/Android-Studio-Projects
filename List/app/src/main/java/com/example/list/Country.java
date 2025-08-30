package com.example.list;

public class Country {

    int CountryImages;

    String title, neighbourcnt;

    public int getCountryImages() {
        return CountryImages;
    }

    public void setCountryImages(int countryImages) {
        CountryImages = countryImages;
    }

    public Country(int CountryImages, String title, String neighbourcnt) {
    }

    public Country(int countryImages) {
        CountryImages = countryImages;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setNeighbourCnt(String neighbourCnt) {
        this.neighbourcnt = neighbourCnt;
    }

    public String getNeighbourCnt() {
        return neighbourcnt;
    }

}
