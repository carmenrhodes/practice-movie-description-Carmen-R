package com.example.Movie.Management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;

import org.apache.http.HttpException;
import java.io.IOException;
import java.util.Scanner;

@SpringBootApplication
public class MovieManagementApplication {

	public static void main(String[] args) throws HttpException, IOException {
		SpringApplication.run(MovieManagementApplication.class, args);

       /* Client client = new Client();

        Scanner scanner = new Scanner(System.in);
        System.out.println("Please enter a movie title:");
        String query = "Describe the movie: " + scanner.nextLine();

        GenerateContentResponse response = client.models.generateContent("gemini-2.0-flash-001", query, null);

        System.out.println(response.text());*/
	}
}
