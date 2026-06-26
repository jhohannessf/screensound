package br.com.alura.screensound.principal;

import br.com.alura.screensound.model.Artista;
import br.com.alura.screensound.model.Genero;
import br.com.alura.screensound.model.Musica;
import br.com.alura.screensound.model.TipoArtista;
import br.com.alura.screensound.service.ArtistaService;
import br.com.alura.screensound.service.ChatGPTService;
import br.com.alura.screensound.service.GeminiService;
import br.com.alura.screensound.service.MusicaService;

import java.util.List;
import java.util.Scanner;

public class Principal {

    private final ArtistaService artistaService;

    private final MusicaService musicaService;

    //private final GeminiService geminiService;

    private final ChatGPTService chatGPTService;

    public Principal(ArtistaService artistaService, MusicaService musicaService, ChatGPTService chatGPTService) {
        this.artistaService = artistaService;
        this.musicaService = musicaService;
        this.chatGPTService = chatGPTService;
    }

    public void exibeMenu() {


        Scanner leitura = new Scanner(System.in);
        var opcao = -1;

        while (opcao!= 9) {
            var menu = """
                    \n*** Screen Sound Músicas ***
                    
                    1- Cadastrar artistas
                    2- Cadastrar músicas
                    3- Listar Artistas e suas músicas
                    4- Buscar músicas por artistas
                    5- Pesquisar dados sobre um artista
                    
                    9 - Sair
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();
            leitura.nextLine();

            switch (opcao) {
                case 1:
                    System.out.println("Digite o nome do artista: ");
                    var nome = leitura.nextLine();
                    System.out.println("Digite o tipo do artista (solo, dupla, banda) : ");
                    var tipo = leitura.nextLine();

                    // Convertendo a string para o meu objeto Enum de duas maneiras:
                    // 1- Pelo método criado no Enum
                    TipoArtista tipoArtista = TipoArtista.fromString(tipo);

                    System.out.println("Digite o genero do artista : ");
                    var nomeGenero = leitura.nextLine();
                    // 2- Usando o valueOf
                    Genero genero = Genero.valueOf(nomeGenero.toUpperCase());

                    try {
                        Artista artista = artistaService.cadastrarArtistas(nome, tipoArtista, genero);

                    System.out.println("Deseja adicionar uma música? (S/N)");
                    var opcao2 = leitura.nextLine();

                    if (opcao2.equalsIgnoreCase("S")) {
                        System.out.println("Informe o nome da música que deseja adicionar: ");
                        var nomeMusica = leitura.nextLine();

                        // Instancia a Musica
                        Musica musica = new Musica();

                        // Set no Titulo da música passando o nome
                        musica.setTitulo(nomeMusica);

                        // Adiciona a Música ao Artista
                        artista.adicionarMusica(musica);

                        // Salva o Artista
                        artistaService.salvarArtista(artista);

                    } else if (opcao2.equalsIgnoreCase("N")) {
                        System.out.println("Música não será adicionada agora!");

                    } else {
                        System.out.println("Opção invalida!");

                    }
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 2:
                    System.out.println("Digite o título da música que deseja adicionar: ");
                    var títuloMusica = leitura.nextLine();
                    System.out.println("Digite o nome do Artista que deseja vincular a música: ");
                    var nomeArtista = leitura.nextLine();

                    try {
                        // Pesquisa se o artista existe
                        List<Artista> artistaExistente = artistaService.buscarArtistaPorNome(nomeArtista);
                        if (artistaExistente.isEmpty()) {
                            System.out.println("Artista não encontrado!");
                        } else {
                            Artista artista1 = artistaExistente.getFirst();
                            musicaService.cadastrarMusica(títuloMusica, artista1);
                            System.out.println("Música adicionada com sucesso!");
                        }
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                    break;
                case 3:
                    artistaService.listarArtistasESuasMusicas();
                    break;
                case 4:
                    System.out.println("Digite o nome do Artista que deseja buscar: ");
                    var nomeArtistaMusica = leitura.nextLine();
                    musicaService.buscarMusicasPorArtista(nomeArtistaMusica);
                    break;
                case 5:
                    System.out.println("Digite o nome do Artista que deseja pesquisar na IA: ");
                    var nomeArtistaIA = leitura.nextLine();
                    String resposta = chatGPTService.obterInformacao(nomeArtistaIA);
                    System.out.println(resposta.trim());
                    break;
                case 9:
                    System.out.println("Encerrando a aplicação!");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }
    }
}
