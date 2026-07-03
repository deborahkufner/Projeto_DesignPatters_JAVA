package views;

import controllers.AdminController;
import tools.ConsoleColors;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static tools.ConsoleColors.BLUE_BOLD_BRIGHT;
import static tools.ConsoleColors.WHITE_BRIGHT;

public class AdminView {

    private AdminController adminController;

    public AdminView() throws FileNotFoundException {
        this.adminController = new AdminController();
    }

    public void menuAdmin() {

        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            ConsoleColors.println("*+*+*+*+*+*+* Menu Admin *+*+*+*+*+*+*", BLUE_BOLD_BRIGHT);
            ConsoleColors.println("1. Valor Total Equipa", WHITE_BRIGHT);
            ConsoleColors.println("2. Jogador Barato/Caro", WHITE_BRIGHT);
            ConsoleColors.println("3. Média Valor dos Jogadores.", WHITE_BRIGHT);
            ConsoleColors.println("\n0. Voltar", WHITE_BRIGHT);

            ConsoleColors.print("Opção: ", BLUE_BOLD_BRIGHT);
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    ConsoleColors.clear();
                    System.out.println("Valor Total da Equipa: " + this.adminController.valorTotalEquipa() + " €");
                    break;
                case 2:
                    ConsoleColors.clear();
                    System.out.println("Jogador mais barato: "+this.adminController.jogadorMaisBarato());
                    System.out.println("Jogador mais caro: "+this.adminController.jogadorMaisCaro());
                    break;

                case 3:
                    ConsoleColors.clear();
                    System.out.println("A média do valor dos jogadores é: " + this.adminController.mediaValorJogadores() + " €");
                    break;

                case 0:
                    System.out.println("*+*+*+*+*+*+* A voltar para o menu principal... *+*+*+*+*+*+*");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }

        } while (opcao != 0);

    }
}
