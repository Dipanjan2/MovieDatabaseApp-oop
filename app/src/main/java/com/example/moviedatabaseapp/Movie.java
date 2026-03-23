package com.example.moviedatabaseapp;

public class Movie {

    private String title;
    private Integer year;
    private String genre;
    private String posterResource;

    public static final String UNKNOWN_TITLE = "Unknown Title";
    public static final String UNKNOWN_GENRE = "Unknown Genre";
    public static final int UNKNOWN_YEAR = -1;

    public Movie(String title, Integer year, String genre, String posterResource) {
        setTitle(title);
        setYear(year);
        setGenre(genre);
        this.posterResource = posterResource;
    }

    public String getTitle() { return title; }
    public Integer getYear() { return year; }
    public String getGenre() { return genre; }
    public String getPosterResource() { return posterResource; }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            this.title = UNKNOWN_TITLE;
        } else {
            this.title = title.trim();
        }
    }

    public void setYear(Integer year) {
        if (year == null || year < 0) {
            this.year = UNKNOWN_YEAR;
        } else {
            this.year = year;
        }
    }

    public void setGenre(String genre) {
        if (genre == null || genre.trim().isEmpty()) {
            this.genre = UNKNOWN_GENRE;
        } else {
            this.genre = genre.trim();
        }
    }

    public void setPosterResource(String posterResource) {
        this.posterResource = posterResource;
    }

    public String getYearDisplay() {
        return (year == null || year == UNKNOWN_YEAR) ? "N/A" : String.valueOf(year);
    }

    @Override
    public String toString() {
        return "Movie{title='" + title + "', year=" + year
                + ", genre='" + genre + "', poster='" + posterResource + "'}";
    }
}