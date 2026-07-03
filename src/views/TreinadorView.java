package views;

import controllers.TreinadorController;
import controllers.TreinadorController;
import models.Competicao;
import tools.ConsoleColors;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

import static tools.ConsoleColors.BLUE_BOLD_BRIGHT;
import static tools.ConsoleColors.WHITE_BRIGHT;

public class TreinadorView {
    private TreinadorController treinadorController;

    public TreinadorView() throws FileNotFoundException {
        this.treinadorController = new TreinadorController();
    }

    public void menuTreinador() throws FileNotFoundException {

        Scanner input = new Scanner(System.in);
        int opcao;

        do{
            ConsoleColors.println("*+*+*+*+*+*+* Menu Treinador *+*+*+*+*+*+*", BLUE_BOLD_BRIGHT);
            ConsoleColors.println("1. Consultar todas as competições por ano.", WHITE_BRIGHT);
            ConsoleColors.println("2. Consultar o ranking de defesa e o ranking de ataque de toda a equipa.", WHITE_BRIGHT);
            ConsoleColors.println("3. Consultar o melhor defesa.", WHITE_BRIGHT);
            ConsoleColors.println("4. Consultar o melhor atacante.", WHITE_BRIGHT);
            ConsoleColors.println("0. Voltar para o menu anterior.\n", WHITE_BRIGHT);



            ConsoleColors.println("Opção: ", BLUE_BOLD_BRIGHT);
            opcao = input.nextInt();

            switch (opcao){
                case 1:
                    //set para tirar os duplicados
                    ConsoleColors.clear();

                    System.out.println("Qual o ano a pesquisar?");
                    int ano = input.nextInt();

                    for(Competicao competicaoAtual : this.treinadorController.procurarPorAno(ano)){
                        System.out.println(competicaoAtual);
                    }
                    break;
                case 2:
                    ConsoleColors.clear();
                    System.out.println("Ranking de defesa:" + Math.round(this.treinadorController.descobrirRankingDefesa()));

                    ConsoleColors.separator();

                    System.out.println("Ranking de ataque:" + Math.round(this.treinadorController.descobrirRankingAtaque()));

                    break;
                case 3:
                    //map
                    ConsoleColors.clear();

                    System.out.println("Melhor Defesa:" + this.treinadorController.melhorDefesa());

                    break;
                case 4:
                    //map
                    ConsoleColors.clear();
                    System.out.println("Melhor Atacante:" + this.treinadorController.melhorAtacante());

                    break;
                case 0:
                    System.out.println("*+*+*+*+*+*+* A voltar para o menu principal... *+*+*+*+*+*+*");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }

        } while (opcao!=0);



    }
}
