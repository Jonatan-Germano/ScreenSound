package br.com.alura.screensound.principal;

import br.com.alura.screensound.model.Artista;
import br.com.alura.screensound.model.Musica;
import br.com.alura.screensound.model.TipoArtista;
import br.com.alura.screensound.repository.ArtistaRepository;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
    private ArtistaRepository repositorio;
    private Scanner leitura = new Scanner(System.in);

    public Principal(ArtistaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void exibeMenu(){
        var opcao = -1;
        while (opcao != 0) {
            var menu = """
                    1 - Cadastrar Artistas
                    2 - Cadastrar Músicas
                    3 - Listar músicas
                    4 - Buscar músicas por artistas
                    
                    0 - Sair
                    """;

            System.out.println(menu);
            opcao = leitura.nextInt();

            switch (opcao) {
                case 1:
                    cadastarArtista();
                    break;

                case 2:
                    cadastrarMusica();
                    break;

                case 3:
                    listarMusicas();
                    break;

                case 4:
                    buscarMusicasPorArtista();
                    break;

                case 0:
                    System.out.println("Saindo");
                    break;

                default:
                        System.out.println("Opção Inválida");
            }
        }
    }

    private void cadastarArtista() {
        leitura.nextLine();
        System.out.println("Digite o artista que deseja cadastrar: ");
        var nome = leitura.nextLine();
        System.out.println("Digite o tipo de artista:(Solo, Dupla, Banda)");
        TipoArtista tipo = TipoArtista.valueOf(leitura.nextLine().toUpperCase());
        Artista artista = new Artista(nome, tipo);
        repositorio.save(artista);
    }

    private void cadastrarMusica() {
        leitura.nextLine();
        System.out.println("Cadastrar música de que artista? ");
        var nome = leitura.nextLine();
        Optional<Artista> artista = repositorio.findByNomeContainingIgnoreCase(nome);
        if (artista.isPresent()) {
            System.out.println("Informe o título da música: ");
            var nomeMusica = leitura.nextLine();
            Musica musica = new Musica(nomeMusica);
            musica.setArtista(artista.get());
            artista.get().getMusicas().add(musica);
            repositorio.save(artista.get());
        } else {
            System.out.println("Artista não encontrado");
        }

        // listarArtistas();
//        System.out.println("Digite a música que deseja cadastrar: ");
//        var nomeMusica = leitura.nextLine();
//        leitura.nextLine();
//        System.out.println("Digite o nome do artista:");
//        var nomeArtista = leitura.nextLine();
//        Optional<Artista> artista = repositorio.findByNomeContainingIgnoreCase(nomeArtista);
//        if (artista.isPresent()) {
//         Artista artista1 = artista.get();
//            Musica musica = new Musica(nomeMusica);
//            musica.setArtista(artista.get());
//            artista.get().getMusicas().add(musica);
//            repositorio.save(artista.get());
//        } else {
//            System.out.println("Artista não encontrado(a)");
//        }

//      Musica musica = new Musica(nomeMusica, album, nomeArtista);
//      repositorio.save(musica);
    }

//    private void listarArtistas() {
//        List<Artista> artistas = repositorio.findAll();
//        artistas.forEach(System.out::println);
//    }

    private void listarMusicas() {
        List<Artista> artistas = repositorio.findAll();
        artistas.forEach(a -> a.getMusicas().forEach(System.out::println));
    }

    private void buscarMusicasPorArtista() {
        leitura.nextLine();
        System.out.println("Digite o nome da música: ");
        var nomeMusica = leitura.nextLine();
        List<Musica> musicas = repositorio.buscarMusicasPorArtista(nomeMusica);
        musicas.forEach(System.out::println);
    }
}
