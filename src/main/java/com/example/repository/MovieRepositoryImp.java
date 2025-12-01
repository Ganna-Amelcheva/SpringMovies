package com.example.repository;

import com.example.model.Movie;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
public class MovieRepositoryImp implements MovieRepository {
    private HashMap<Long, Movie> movies = new HashMap<>();

    @Override
    public void save(Movie movie) {
        if(movie!=null && !movies.containsValue(movie))
        movies.put(movie.getId(), movie);
    }

    @Override
    public HashMap<Long, Movie> findAll() {
        return movies;
    }

    @Override
    public Movie findById(Long id) {
        return movies.get(id);
    }

    @Override
    public void deleteById(Long id) {
        if(movies.containsKey(id))
         movies.remove(id);
    }

    @Override
    public List<String> findByDirector(String director) {
        List<String> titles = new ArrayList<>();
        for (Map.Entry<Long, Movie> entry : movies.entrySet()) {
            if (entry.getValue().getDirector().equals(director)) {
                titles.add(entry.getValue().getTitle());
            }
        }
        return titles;
    }
}
