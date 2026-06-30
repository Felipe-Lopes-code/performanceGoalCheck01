package performanceGoalCheck01;

import java.util.InputMismatchException;
//import java.util.Optional;
import java.util.Scanner;
import decoracao.util.Cores;

public class Menu {

	private static final Scanner leia = new Scanner(System.in);

	public static void main(String[] args) {

		int opcao;

		// Criar dados de testes
		//criarProdutosTeste();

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

				//cadastrarProduto();
				keyPress();
				break;
			case 2:
				System.out.println(Cores.TEXT_YELLOW + "\nListar todos os Produtos\n" + Cores.TEXT_RESET);

				//listarProdutos();
				keyPress();
				break;
			case 3:
				System.out.println(Cores.TEXT_YELLOW + "\nConsultar dados do Produto - pelo ID\n" + Cores.TEXT_RESET);

				//procurarProdutoPorID();
				keyPress();
				break;
			case 4:
				System.out.println(Cores.TEXT_YELLOW + "\nAtualizar dados do Produto\n" + Cores.TEXT_RESET);

				//atualizarProduto();
				keyPress();
				break;
			case 5:
				System.out.println(Cores.TEXT_YELLOW + "\nApagar o Produto\n" + Cores.TEXT_RESET);

				//deletarProduto();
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
}
	
