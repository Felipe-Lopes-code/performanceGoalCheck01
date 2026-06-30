package performanceGoalCheck01;

import java.util.InputMismatchException;
import java.util.Optional;
import java.util.Scanner;
import controller.LeituraController;
import decoracao.util.Cores;
import model.HistoriaEmQuadrinhos;
import model.Leitura;
import model.Livro;

public class Menu {

	private static final Scanner leia = new Scanner(System.in);
	private static final LeituraController leituraController = new LeituraController();

	public static void main(String[] args) {

		int opcao;

		// Criar dados de testes
		criarLeiturasTeste();

		while (true) {

			System.out.println(Cores.ANSI_BLACK_BACKGROUND + Cores.TEXT_BLUE_BOLD);
			System.out.println("╔══════════════════════════════════════════════════════╗");
			System.out.println("║                                                      ║");
			System.out.println("║" + Cores.TEXT_RED_BOLD + "                     LIVRARIA GEEK+                   "
					+ Cores.TEXT_BLUE_BOLD + "║");
			System.out.println("║                                                      ║");
			System.out.println("╠══════════════════════════════════════════════════════╣");
			System.out.println("║                                                      ║");
			System.out.println("║" + Cores.TEXT_YELLOW + "            1 - Cadastrar Produto                     "
					+ Cores.TEXT_BLUE_BOLD + "║");
			System.out.println("║" + Cores.TEXT_YELLOW + "            2 - Listar todos os Produtos              "
					+ Cores.TEXT_BLUE_BOLD + "║");
			System.out.println("║" + Cores.TEXT_YELLOW + "            3 - Buscar Produto por ID                 "
					+ Cores.TEXT_BLUE_BOLD + "║");
			System.out.println("║" + Cores.TEXT_YELLOW + "            4 - Atualizar Dados do Produto            "
					+ Cores.TEXT_BLUE_BOLD + "║");
			System.out.println("║" + Cores.TEXT_YELLOW + "            5 - Apagar Produto                        "
					+ Cores.TEXT_BLUE_BOLD + "║");
			System.out.println("║" + Cores.TEXT_YELLOW + "            0 - Sair                                  "
					+ Cores.TEXT_BLUE_BOLD + "║");
			System.out.println("║                                                      ║");
			System.out.println("╚══════════════════════════════════════════════════════╝");
			System.out.print(Cores.TEXT_WHITE_BOLD + "  Entre com a opção desejada: " + Cores.TEXT_RESET);

			try {
				opcao = leia.nextInt();
				leia.nextLine();

			} catch (InputMismatchException e) {
				opcao = -1;
				System.out.println("Digite um número interio entre 0 e 8");
				leia.nextLine();
			}

			if (opcao == 0) {
				System.out.println(Cores.TEXT_BLUE_BOLD + "\nLIVRARIA GEEK+ - Livros e HQs em promoção toda semana!");
				sobre();
				leia.close();
				System.exit(0);
			}

			switch (opcao) {
			case 1:
				System.out.println(Cores.TEXT_YELLOW + "\nCriar Produto\n" + Cores.TEXT_RESET);

				cadastrarProduto();
				keyPress();
				break;
			case 2:
				System.out.println(Cores.TEXT_YELLOW + "\nListar todos os Produtos\n" + Cores.TEXT_RESET);

				listarLeituras();
				keyPress();
				break;
			case 3:
				System.out.println(Cores.TEXT_YELLOW + "\nConsultar dados do Produto - pelo ID\n" + Cores.TEXT_RESET);

				procurarPorID();
				keyPress();
				break;
			case 4:
				System.out.println(Cores.TEXT_YELLOW + "\nAtualizar dados do Produto\n" + Cores.TEXT_RESET);

				atualizarProduto();
				keyPress();
				break;
			case 5:
				System.out.println(Cores.TEXT_YELLOW + "\nApagar o Produto\n" + Cores.TEXT_RESET);

				deletarProduto();
				keyPress();
				break;

			default:
				System.out.println(Cores.TEXT_RED_BOLD + "\nOpção Inválida!\n" + Cores.TEXT_RESET);

				keyPress();
				break;
			}
		}
	}

	public static void sobre() {
		System.out.println(Cores.TEXT_RED + "\n╔══════════════════════════════════════════════════════╗");
		System.out.println("║" + Cores.TEXT_WHITE + " Projeto Desenvolvido por: Felipe Oliveira Lopes      "
				+ Cores.TEXT_RED + "║");
		System.out.println("║" + Cores.TEXT_WHITE + " Generation Brasil - generation@generation.org        "
				+ Cores.TEXT_RED + "║");
		System.out.println("║" + Cores.TEXT_WHITE + " https://github.com/Felipe-Lopes-code                 "
				+ Cores.TEXT_RED + "║");
		System.out.println("╚══════════════════════════════════════════════════════╝\n" + Cores.TEXT_RESET);
	}

	public static void keyPress() {
		System.out.println(Cores.TEXT_RESET + "\n\nPressione Enter para continuar...");
		leia.nextLine();
	}

	public static void criarLeiturasTeste() {
		leituraController.cadastrarProduto(
				new Livro("Entendendo Algoritmos", "Aditya Y. Bhargava", "Português", "Novatec", 2 , 53, "Digital"));
		leituraController
				.cadastrarProduto(new HistoriaEmQuadrinhos("Maus", "Art Spiegelman", "Inglês", "Pantheon Books", 1, 84, "Preto e Branco"));
	}

	public static void listarLeituras() {
		leituraController.listarTodosProdutos();
	}

	public static void cadastrarProduto() {
		System.out.println("Digite o título do produto: ");
		String titulo = leia.nextLine();

		System.out.println("Digite o nome do autor do produto: ");
		String autor = leia.nextLine();

		System.out.println("Digite o idioma do produto: ");
		String idioma = leia.nextLine();

		System.out.println("Digite o nome da editora do produto: ");
		String editora = leia.nextLine();
		
		System.out.println("Digite o preço do produto: ");
		float preco = Float.parseFloat(leia.nextLine());
		
		System.out.println("Digite o tipo de produto (1 - HISTÓRIA EM QUADRINHOS | 2 - LIVRO): ");
		int tipo = Integer.parseInt(leia.nextLine());

		switch (tipo) {

		case 1 -> {
			System.out.println("Digite se o produto é Colorido ou Preto e Branco): ");
			String cores = leia.nextLine();
			leituraController.cadastrarProduto(new HistoriaEmQuadrinhos(titulo, autor, idioma, editora, tipo, preco, cores));
		}
		case 2 -> {
			System.out.println("Digite a mídia do produto (física | digital): ");
			String midia = leia.nextLine();

			leituraController
					.cadastrarProduto(new Livro(titulo, autor, idioma, editora, tipo, preco, midia));
		}
		default -> System.out.println(Cores.TEXT_RED + "Tipo de produto inválido!" + Cores.TEXT_RESET);
		}
	}

	public static void procurarPorID() {
		System.out.println("Digite o título do produto: ");
		String titulo = leia.nextLine();

		leituraController.procurarPorID(titulo);
	}

	public static void deletarProduto() {
		System.out.println("Digite o título do produto: ");
		String titulo = leia.nextLine();

		Optional<Leitura> leitura = leituraController.buscarNaCollection(titulo);

		if (leitura.isPresent()) {
			// Confirmação da exclusão

			System.out.printf("\nTem certeza que deseja excluir o título %s (S/N)? ", titulo);
			String confirmacao = leia.nextLine();

			if (confirmacao.equalsIgnoreCase("S"))
				leituraController.deletarProduto(titulo);
			else
				System.out.println("Operação cancelada!");
		} else {
			System.out.printf("\nO título %s não foi encontrado!\n", titulo);
		}
	}

	public static void atualizarProduto() {
		System.out.println("Digite o título do produto: ");
		String tituloEntrada = leia.nextLine();

		Optional<Leitura> leitura = leituraController.buscarNaCollection(tituloEntrada);

		if (leitura.isPresent()) {

			String titulo = leitura.get().getTitulo();
			String autor = leitura.get().getAutor();
			String idioma = leitura.get().getIdioma();
			String editora = leitura.get().getEditora();
			int tipo = leitura.get().getTipo();
			float preco = leitura.get().getPreco();
			String entrada;

			System.out.printf("Autor atual: %s%nDigite o novo autor (Pressione ENTER para manter): ", autor);
			entrada = leia.nextLine();
			autor = entrada.isEmpty() ? autor : entrada;

			System.out.printf("Idioma atual: %s%nDigite o novo idioma (Pressione ENTER para manter): ", idioma);
			entrada = leia.nextLine();
			idioma = entrada.isEmpty() ? idioma : entrada;

			System.out.printf("Editora atual: %s%nDigite a nova editora (Pressione ENTER para manter): ", editora);
			entrada = leia.nextLine();
			editora = entrada.isEmpty() ? editora : entrada;

			System.out.printf("Preço atual: %.2f%nDigite o novo preço (Pressione ENTER para manter): ", preco);
			entrada = leia.nextLine();
			preco = entrada.isEmpty() ? preco : Float.parseFloat(entrada.replace(",", "."));

			switch (tipo) {
			case 1 -> {
				HistoriaEmQuadrinhos historiaEmQuadrinhos = (HistoriaEmQuadrinhos) leitura.get();
				String cores = historiaEmQuadrinhos.getCores();

				System.out.printf("Cores atual: %s%nDigite as novas cores (Pressione ENTER para manter): ", cores);
				entrada = leia.nextLine();
				cores = entrada.isEmpty() ? cores : entrada;

				leituraController
						.atualizarProduto(new HistoriaEmQuadrinhos(titulo, autor, idioma, editora, tipo, preco, cores));
			}
			case 2 -> {
				Livro livro = (Livro) leitura.get();
				String midia = livro.getMidia();

				System.out.printf("Mídia atual: %s%nDigite a nova mídia (Pressione ENTER para manter): ", midia);
				entrada = leia.nextLine();
				midia = entrada.isEmpty() ? midia : entrada;

				leituraController.atualizarProduto(new Livro(titulo, autor, idioma, editora, tipo, preco, midia));
			}
			default -> System.out.println(Cores.TEXT_RED + "Tipo de produto inválido!" + Cores.TEXT_RESET);
			}
		} else {
			System.out.printf("\nO título %s não foi encontrado!", tituloEntrada);
		}

	}
}
