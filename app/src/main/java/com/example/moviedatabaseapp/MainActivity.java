package com.example.moviedatabaseapp;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView movieRecyclerView;
    private TextView errorTextView;
    private MovieAdapter adapter;
    private List<Movie> movies;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        movieRecyclerView = findViewById(R.id.movieRecyclerView);
        errorTextView     = findViewById(R.id.errorTextView);

        setupRecyclerView();
        loadMovieData();
    }

    private void setupRecyclerView() {
        movies  = new ArrayList<>();
        adapter = new MovieAdapter(movies);
        movieRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        movieRecyclerView.setAdapter(adapter);
    }

    private void loadMovieData() {
        try {
            List<Movie> loadedMovies = JsonUtils.loadMoviesFromJson(this);
            if (loadedMovies.isEmpty()) {
                showError("No valid movies found in the data file.");
            } else {
                hideError();
                adapter.updateMovies(loadedMovies);
            }
        } catch (MovieLoadException e) {
            showError("Failed to load movies: " + e.getMessage());
        }
    }

    private void showError(String message) {
        errorTextView.setText(message);
        errorTextView.setVisibility(View.VISIBLE);
        movieRecyclerView.setVisibility(View.GONE);
    }

    private void hideError() {
        errorTextView.setVisibility(View.GONE);
        movieRecyclerView.setVisibility(View.VISIBLE);
    }
}