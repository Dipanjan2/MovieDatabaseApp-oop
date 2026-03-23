package com.example.moviedatabaseapp;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class JsonUtils {

    private static final String TAG = "JsonUtils";
    private static final String FILE_NAME = "movies.json";

    public static List<Movie> loadMoviesFromJson(Context context) throws MovieLoadException {
        String jsonString = readJsonFile(context);
        return parseMovies(jsonString);
    }

    private static String readJsonFile(Context context) throws MovieLoadException {
        StringBuilder sb = new StringBuilder();
        try {
            InputStream is = context.getAssets().open(FILE_NAME);
            BufferedReader reader = new BufferedReader(new InputStreamReader(is));
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
            reader.close();
        } catch (IOException e) {
            Log.e(TAG, "File error: " + e.getMessage(), e);
            throw new MovieLoadException("Could not open '" + FILE_NAME + "'.", e);
        }
        return sb.toString();
    }

    private static List<Movie> parseMovies(String jsonString) throws MovieLoadException {
        List<Movie> movies = new ArrayList<>();
        JSONArray jsonArray;
        try {
            jsonArray = new JSONArray(jsonString);
        } catch (JSONException e) {
            Log.e(TAG, "JSON error: " + e.getMessage(), e);
            throw new MovieLoadException("The JSON file is malformed.", e);
        }

        for (int i = 0; i < jsonArray.length(); i++) {
            try {
                JSONObject obj = jsonArray.getJSONObject(i);

                String title = null;
                if (obj.has("title") && !obj.isNull("title")) {
                    title = obj.getString("title");
                }

                Integer year = parseYear(obj, i);

                String genre = null;
                if (obj.has("genre") && !obj.isNull("genre")) {
                    genre = obj.getString("genre");
                }

                String poster = null;
                if (obj.has("poster") && !obj.isNull("poster")) {
                    poster = obj.getString("poster");
                }

                movies.add(new Movie(title, year, genre, poster));

            } catch (JSONException e) {
                Log.w(TAG, "Skipping entry at index " + i + ": " + e.getMessage());
            }
        }
        return movies;
    }

    private static Integer parseYear(JSONObject obj, int index) {
        if (!obj.has("year") || obj.isNull("year")) {
            return null;
        }
        try {
            double raw = obj.getDouble("year");
            if (raw != Math.floor(raw)) {
                Log.w(TAG, "Entry " + index + ": year is decimal (" + raw + ")");
                return null;
            }
            int year = (int) raw;
            if (year < 0) {
                Log.w(TAG, "Entry " + index + ": year is negative (" + year + ")");
                return null;
            }
            return year;
        } catch (JSONException e) {
            Log.w(TAG, "Entry " + index + ": year is not a number - " + e.getMessage());
            return null;
        }
    }
}