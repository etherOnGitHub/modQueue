package com.aetherwave.modqueue;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ModqueueApplication {

	// main strucutre of of the app:
	// 1. Twitch API integration for fetching user info, strings of mod links from chat and maybe delete duplicate mod links from chat & whisper user if they post duplicate mod links.
	// 2. Nexus mods API integration for checking if mod links are valid && maybe fetching mod info (name, author, description, etc) for queue display.
	// 3. A simple web interface for displaying the mod queue and maybe some basic stats.
	// 4. Admin panel that checks for mod or ownership status of the channel its linked to.
	// 5. A database to store the mod queue and requester name.
	// 6. Simple checks for duplicate entries and basic link validation/ error handling.

	// extras
	// 7. Unit tests && benchmarking for the API calls and database interactions.
	// 8. Possibly a jenkins pipeline in docker compose for CI/CD and testing.

	void main(String[] args) {
		SpringApplication.run(ModqueueApplication.class, args);

		IO.println("https://dev.twitch.tv/docs"); // Twitch API for fetching user info, mod queue management, etc
		IO.println("https://api-docs.nexusmods.com/"); // check mod valid && maybe fetch mod info (name, author, description, etc) for queue display
	}

}
