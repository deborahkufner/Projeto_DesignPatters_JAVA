package views;

import controllers.JogadorController;
import models.Competicao;
import models.Jogador;
import tools.ConsoleColors;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import static tools.ConsoleColors.*;

public class JogadorView {
    private JogadorController jogadorController;

    public JogadorView() throws FileNotFoundException {
        this.jogadorController = new JogadorController();
    }


    // Jogador: Consultar todos os jogadores.
    public void listarJogadores() {

        ArrayList<Jogador> listaJogadores = this.jogadorController.getListaJogadores();
        System.out.println("Lista de Jogadores: " + listaJogadores.size());
        for (int i = 0; i < listaJogadores.size(); i++) {
            Jogador jogador = listaJogadores.get(i);   //Jogador é a classe; jogador é o objeto da classe, ou seja uma instancia dessa classe. CLASSE GATO, INSTANCIA MISO E INSTANCIA SHIMI-LI.
            System.out.println(jogador.toString());
        }
        System.out.println();
    }


    // Jogador: Consultar todas as competições que o Alverca ganhou.
    public void listarCompeticoesGanhas() {
        ArrayList<Competicao> listaCompeticoes = this.jogadorController.getCompeticoesGanhas();

        System.out.println("Competições que o Alverca venceu: " + listaCompeticoes.size());

        for (Competicao competicaoAtual : listaCompeticoes) {
            System.out.println(
                    competicaoAtual.getData() + " - " +
                            competicaoAtual.getCompeticao() + " - " +
                            "Alverca vs " + competicaoAtual.getAdversario() + " (" +
                            competicaoAtual.getGolos_nossos() + "-" +
                            competicaoAtual.getGolos_adversarios() + ")"
            );
        }
        System.out.println();
    }

    // Consulta a/as competições que o Alverca marcou mais golos.
    public void listarCompeticoesComMaisGolos() {
        ArrayList<Competicao> listaCompeticoes = this.jogadorController.getCompeticoesComMaisGolos();

        System.out.println("Competições em que o Alverca marcou mais golos:");

        for (Competicao competicaoAtual : listaCompeticoes) {
            System.out.println(
                    competicaoAtual.getData() + " - " +
                            competicaoAtual.getCompeticao() + " - " +
                            "Alverca vs " + competicaoAtual.getAdversario() + " (" +
                            competicaoAtual.getGolos_nossos() + "-" +
                            competicaoAtual.getGolos_adversarios() + ")"
            );
        }

        System.out.println();
    }

    // Menu Jogador
    public void menuJogador() {

        Scanner input = new Scanner(System.in);
        int opcao;

        do {
            ConsoleColors.println("*+*+*+*+*+*+* Menu Jogador *+*+*+*+*+*+*", BLUE_BOLD_BRIGHT);
            ConsoleColors.println("1. Consultar todos os jogadores", WHITE_BRIGHT);
            ConsoleColors.println("2. Consultar todas as competições que o Alverca ganhou", WHITE_BRIGHT);
            ConsoleColors.println("3. Consulta a/as competições que o Alverca marcou mais golos", WHITE_BRIGHT);
            ConsoleColors.println("0. Voltar ao menu anterior", WHITE_BRIGHT);

            ConsoleColors.println("Opção: ", BLUE_BOLD_BRIGHT);
            opcao = input.nextInt();

            switch (opcao) {
                case 1:
                    ConsoleColors.clear();
                    this.listarJogadores();
                    break;
                case 2:
                    ConsoleColors.clear();
                    this.listarCompeticoesGanhas();
                    break;
                case 3:
                    ConsoleColors.clear();
                    this.listarCompeticoesComMaisGolos();
                    break;
                case 0:
                    System.out.println("*+*+*+*+*+*+* A voltar ao menu principal... *+*+*+*+*+*+*");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }

        } while (opcao != 0);

    }

}
