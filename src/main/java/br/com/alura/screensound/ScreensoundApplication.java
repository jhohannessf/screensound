package br.com.alura.screensound;

import br.com.alura.screensound.principal.Principal;
import br.com.alura.screensound.repository.ArtistaRepository;
import br.com.alura.screensound.service.ArtistaService;
import br.com.alura.screensound.service.ChatGPTService;
import br.com.alura.screensound.service.GeminiService;
import br.com.alura.screensound.service.MusicaService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ScreensoundApplication implements CommandLineRunner {

	// Declaração do atributo da classe ArtistaService.
	private ArtistaService artistaService;

	private MusicaService musicaService;

	private GeminiService geminiService;

	private ChatGPTService chatGPTService;

	// Injeção por construtor desse atributo
	public ScreensoundApplication(ArtistaService artistaService, MusicaService musicaService, ChatGPTService chatGPTService) {
		this.artistaService = artistaService;
		this.musicaService = musicaService;
		this.chatGPTService = chatGPTService;
	}

	public static void main(String[] args) {
		SpringApplication.run(ScreensoundApplication.class, args);
	}


	@Override
	public void run(String... args) throws Exception {
		Principal principal = new Principal(artistaService,musicaService,chatGPTService);
		principal.exibeMenu();
	}
}
