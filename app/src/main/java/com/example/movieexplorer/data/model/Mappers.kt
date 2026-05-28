package com.example.movieexplorer.data.model
// transform modelele brute din API în modele curate pentru aplicație
fun MovieDto.toMovie(): Movie {
    return Movie(
        imdbID = imdbID,
        title = title,
        year = year,
        poster = poster
    )
}

fun MovieDetailsDto.toMovieDetails(): MovieDetails {
    return MovieDetails(
        imdbID = imdbID,
        title = title,
        year = year,
        poster = poster,
        plot = plot,
        imdbRating = imdbRating
    )
}