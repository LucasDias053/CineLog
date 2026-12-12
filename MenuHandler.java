import java.util.List;
import java.util.Scanner;

// Cuida da interacao com o usuario (Scanner e System.out)
public class MenuHandler {

    private Scanner scanner = new Scanner(System.in);
    private MovieRepository repository;
    private FavoritesService favoritos;

    public MenuHandler(MovieRepository repository, FavoritesService favoritos) {
        this.repository = repository;
        this.favoritos = favoritos;
    }

    // Loop principal: mostra o menu ate o usuario escolher sair
    public void iniciar() {
        int opcao = -1;

        while (opcao != 0) {
            mostrarMenu();
            opcao = lerInteiro("Escolha uma opcao: ");

            switch (opcao) {
                case 1:
                    cadastrarFilme();
                    break;
                case 2:
                    listarFilmes();
                    break;
                case 3:
                    buscarFilme();
                    break;
                case 4:
                    editarFilme();
                    break;
                case 5:
                    removerFilme();
                    break;
                case 6:
                    verFavoritos();
                    break;
                case 7:
                    adicionarFavoritos();
                    break;
                case 8:
                    removerFavorito();
                    break;
                case 0:
                    System.out.println("Encerrando o CineLog. Ate logo!");
                    break;
                default:
                    System.out.println("Opcao invalida!");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("===== CineLog - Menu Principal =====");
        System.out.println("[1] Cadastrar filme");
        System.out.println("[2] Listar todos os filmes");
        System.out.println("[3] Buscar filme por ID");
        System.out.println("[4] Editar filme");
        System.out.println("[5] Remover filme");
        System.out.println("--- Favoritos ---");
        System.out.println("[6] Ver favoritos");
        System.out.println("[7] Adicionar favorito(s)");
        System.out.println("[8] Remover dos favoritos");
        System.out.println("[0] Sair");
    }

    // ---------- CRUD ----------

    private void cadastrarFilme() {
        System.out.println("--- Cadastrar filme ---");
        String titulo = lerTextoObrigatorio("Titulo: ");
        String diretor = lerTextoObrigatorio("Diretor: ");
        int ano = lerAno("Ano de lancamento: ");
        String genero = lerTextoObrigatorio("Genero: ");
        double nota = lerNota("Nota (0.0 a 10.0): ");

        Movie movie = new Movie(titulo, diretor, ano, genero, nota);
        repository.salvar(movie);

        System.out.println("Filme cadastrado com sucesso! ID: " + movie.getId());
    }

    private void listarFilmes() {
        List<Movie> lista = repository.listarTodos();

        if (lista.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }

        for (Movie movie : lista) {
            System.out.println(movie);
            System.out.println("------------------------");
        }
    }

    private void buscarFilme() {
        Long id = lerId("Digite o ID do filme: ");
        if (id == null) {
            return;
        }

        Movie movie = repository.buscarPorId(id);
        if (movie == null) {
            System.out.println("Erro: filme nao encontrado.");
        } else {
            System.out.println(movie);
        }
    }

    private void editarFilme() {
        Long id = lerId("Digite o ID do filme que quer editar: ");
        if (id == null) {
            return;
        }

        Movie movie = repository.buscarPorId(id);
        if (movie == null) {
            System.out.println("Erro: filme nao encontrado.");
            return;
        }

        System.out.println("Dados atuais:");
        System.out.println(movie);
        System.out.println("(Aperte Enter para manter o valor atual)");

        // Se o usuario so apertar Enter, o texto fica vazio e mantemos o valor antigo
        String titulo = lerTexto("Titulo [" + movie.getTitulo() + "]: ");
        if (!titulo.isEmpty()) {
            movie.setTitulo(titulo);
        }

        String diretor = lerTexto("Diretor [" + movie.getDiretor() + "]: ");
        if (!diretor.isEmpty()) {
            movie.setDiretor(diretor);
        }

        String ano = lerTexto("Ano [" + movie.getAnoDeLancamento() + "]: ");
        if (!ano.isEmpty()) {
            try {
                movie.setAnoDeLancamento(Integer.parseInt(ano));
            } catch (NumberFormatException e) {
                System.out.println("Ano invalido, mantido o valor anterior.");
            }
        }

        String genero = lerTexto("Genero [" + movie.getGenero() + "]: ");
        if (!genero.isEmpty()) {
            movie.setGenero(genero);
        }

        String nota = lerTexto("Nota [" + movie.getNota() + "]: ");
        if (!nota.isEmpty()) {
            try {
                double novaNota = Double.parseDouble(nota.replace(",", "."));
                if (novaNota >= 0 && novaNota <= 10) {
                    movie.setNota(novaNota);
                } else {
                    System.out.println("Nota deve ser de 0 a 10, mantido o valor anterior.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Nota invalida, mantido o valor anterior.");
            }
        }

        System.out.println("Filme atualizado!");
    }

    private void removerFilme() {
        Long id = lerId("Digite o ID do filme que quer remover: ");
        if (id == null) {
            return;
        }

        Movie movie = repository.buscarPorId(id);
        if (movie == null) {
            System.out.println("Erro: filme nao encontrado.");
            return;
        }

        System.out.println(movie);
        String resposta = lerTexto("Tem certeza que quer remover? (S/N): ");

        if (resposta.equalsIgnoreCase("S")) {
            repository.remover(id);
            favoritos.remover(id); // se estiver nos favoritos, tira tambem
            System.out.println("Filme removido.");
        } else {
            System.out.println("Remocao cancelada.");
        }
    }

    // ---------- Favoritos ----------

    private void verFavoritos() {
        List<Movie> lista = favoritos.listarFavoritos();

        if (lista.isEmpty()) {
            System.out.println("Nenhum favorito adicionado ainda.");
            return;
        }

        for (Movie movie : lista) {
            System.out.println(movie);
            System.out.println("------------------------");
        }
    }

    private void adicionarFavoritos() {
        String entrada = lerTexto("Digite os IDs separados por virgula (ex: 1, 3, 7): ");
        String[] partes = entrada.split(",");

        for (String parte : partes) {
            String texto = parte.trim();
            if (texto.isEmpty()) {
                continue;
            }

            try {
                Long id = Long.parseLong(texto);

                if (!favoritos.filmeExiste(id)) {
                    System.out.println("Aviso: o filme " + id + " nao existe.");
                } else if (favoritos.jaEhFavorito(id)) {
                    System.out.println("Aviso: o filme " + id + " ja esta nos favoritos.");
                } else {
                    favoritos.adicionar(id);
                    System.out.println("Filme " + id + " adicionado aos favoritos.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Aviso: \"" + texto + "\" nao e um ID valido.");
            }
        }
    }

    private void removerFavorito() {
        Long id = lerId("Digite o ID para remover dos favoritos: ");
        if (id == null) {
            return;
        }

        if (favoritos.remover(id)) {
            System.out.println("Filme removido dos favoritos (continua no catalogo).");
        } else {
            System.out.println("Erro: esse ID nao esta nos favoritos.");
        }
    }

    // ---------- Metodos para ler dados do teclado ----------

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        if (!scanner.hasNextLine()) {
            return "";
        }
        return scanner.nextLine().trim();
    }

    // Repete ate o usuario digitar algo
    private String lerTextoObrigatorio(String mensagem) {
        String texto = lerTexto(mensagem);
        while (texto.isEmpty()) {
            System.out.println("Campo obrigatorio!");
            texto = lerTexto(mensagem);
        }
        return texto;
    }

    // Usado no menu: se digitar algo que nao e numero, retorna -1 (opcao invalida)
    private int lerInteiro(String mensagem) {
        String texto = lerTexto(mensagem);
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Retorna null se o ID digitado nao for um numero
    private Long lerId(String mensagem) {
        String texto = lerTexto(mensagem);
        try {
            return Long.parseLong(texto);
        } catch (NumberFormatException e) {
            System.out.println("Erro: digite apenas numeros.");
            return null;
        }
    }

    private int lerAno(String mensagem) {
        while (true) {
            String texto = lerTexto(mensagem);
            try {
                int ano = Integer.parseInt(texto);
                if (ano >= 1888 && ano <= 2100) {
                    return ano;
                }
                System.out.println("Ano deve ser entre 1888 e 2100.");
            } catch (NumberFormatException e) {
                System.out.println("Ano invalido, digite apenas numeros.");
            }
        }
    }

    private double lerNota(String mensagem) {
        while (true) {
            String texto = lerTexto(mensagem);
            try {
                double nota = Double.parseDouble(texto.replace(",", "."));
                if (nota >= 0 && nota <= 10) {
                    return nota;
                }
                System.out.println("A nota deve ser de 0 a 10.");
            } catch (NumberFormatException e) {
                System.out.println("Nota invalida. Exemplo: 8.5");
            }
        }
    }
}
