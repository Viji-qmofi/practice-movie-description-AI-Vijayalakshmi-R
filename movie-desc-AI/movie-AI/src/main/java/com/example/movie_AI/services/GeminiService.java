package com.example.movie_AI.services;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.apache.http.HttpException;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

@Service
public class GeminiService {

    private final Client client;

    public GeminiService() {
        this.client = new Client();
    }

    public String generateMovieDescription(String title, double rating) throws HttpException, IOException {

        String prompt = "Write a short engaging description for the movie titled '"
                + title + "'.";

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.0-flash-001",
                        prompt,
                        null
                );

        return response.text();
    }

    public List<String> recommendMoviesByMood(String mood) throws HttpException, IOException {

        String prompt = """
                Recommend 5 movies for someone feeling %s.
                Only return the movie titles as a comma-separated list.
                """.formatted(mood);

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-2.0-flash-001",
                        prompt,
                        null
                );

        return Arrays.stream(Objects.requireNonNull(response.text()).split(","))
                .map(String::trim)
                .toList();
    }
}

