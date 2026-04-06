package dev.app.movies;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import org.bson.types.ObjectId;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Service
public class MovieService {

    @Autowired
    private MovieRepository movieRepository;

    @Autowired
    private ReviewRepository reviewRepository;

    public List<Movie> findAllMovies() {
        List<Movie> movies = movieRepository.findAll();
        for (Movie movie : movies) {
            List<ObjectId> reviewIds = movie.getReviewIds() != null ? movie.getReviewIds() : Collections.emptyList();
            List<Review> reviews = reviewRepository.findAllById(reviewIds);
            movie.setReviews(reviews);
        }
        return movies;
    }

    public Optional<Movie> findMovieByImdbId(String imdbId) {
        Optional<Movie> movieOpt = movieRepository.findMovieByImdbId(imdbId);
        if (movieOpt.isPresent()) {
            Movie movie = movieOpt.get();
            List<ObjectId> reviewIds = movie.getReviewIds() != null ? movie.getReviewIds() : Collections.emptyList();
            List<Review> reviews = reviewRepository.findAllById(reviewIds);
            movie.setReviews(reviews);
            return Optional.of(movie);
        }
        return Optional.empty();
    }
}
