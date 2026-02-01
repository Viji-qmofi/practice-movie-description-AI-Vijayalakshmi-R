package com.example.movie_AI;



import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

import java.util.Scanner;

@SpringBootApplication
public class MovieAiApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(MovieAiApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        Client client = new Client();

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter a question for the model:");
        String query = scanner.nextLine();

        GenerateContentResponse response =
                client.models.generateContent(
                        "models/gemini-2.0-flash-001",
                        query,
                        null
                );

        System.out.println(response.text());
        scanner.close();
    }
}

