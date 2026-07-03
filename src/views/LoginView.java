package views;

import controllers.LoginController;
import tools.ConsoleColors;

import java.io.FileNotFoundException;
import java.util.Scanner;

import static tools.ConsoleColors.GREEN_BOLD_BRIGHT;
import static tools.ConsoleColors.PURPLE_BRIGHT;

public class LoginView {

    private Scanner scanner;
    private LoginController loginController;

    public LoginView() throws FileNotFoundException {
        scanner = new Scanner(System.in);
        loginController = new LoginController();
    }

    public void mostrarMenuLogin() throws FileNotFoundException {
        int opcao;
        do {


            ConsoleColors.box("     ASSOCIAÇÃO ALVERCA      ", GREEN_BOLD_BRIGHT);
            ConsoleColors.println("1. Login", PURPLE_BRIGHT);
            ConsoleColors.println("2. Entrar como Jogador", PURPLE_BRIGHT);
            ConsoleColors.println("0. Sair", PURPLE_BRIGHT);
            ConsoleColors.println("Opção: ", GREEN_BOLD_BRIGHT);


            opcao = Integer.parseInt(scanner.nextLine());

            switch (opcao) {
                case 1:

                    ConsoleColors.println("Username: ", GREEN_BOLD_BRIGHT);
                    String username = scanner.nextLine();

                    ConsoleColors.println("Password: ", GREEN_BOLD_BRIGHT);
                    String password = scanner.nextLine();

                    String tipoConta = loginController.validarLogin(username, password);

                    switch (tipoConta) {

                        case "ADMIN":
                            System.out.println("Login efetuado com sucesso!");
                            AdminView adminView = new AdminView();
                            adminView.menuAdmin();
                            break;

                        case "TREIN":
                            System.out.println("Login efetuado com sucesso!");
                            TreinadorView treinadorView = new TreinadorView();
                            treinadorView.menuTreinador();
                            break;

                        default:
                            System.out.println("Username ou Password inválidos.");
                    }
                    break;

                case 2:
                    System.out.println("\nEntrando como Jogador...\n\n");
                    JogadorView jogadorView = new JogadorView();
                    jogadorView.menuJogador();
                    break;

                case 0:
                    System.out.println("Programa terminado.");
                    break;

                default:
                    System.out.println("Opção inválida.");
            }

        } while (opcao != 0);
    }
}