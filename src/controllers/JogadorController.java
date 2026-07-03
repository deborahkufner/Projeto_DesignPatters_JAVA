package controllers;

import models.Competicao;
import models.Jogador;
import repositories.CompeticaoRepository;
import repositories.JogadorRepository;

import java.io.FileNotFoundException;
import java.util.ArrayList;


public class JogadorController {
    private JogadorRepository jogadorRepository;
    private CompeticaoRepository competicaoRepository;


    // Constructor
    public JogadorController() throws FileNotFoundException {
        this.jogadorRepository = new JogadorRepository();
        this.competicaoRepository = new CompeticaoRepository();
    }

    // Getters
    public ArrayList<Jogador> getListaJogadores() {
        return this.jogadorRepository.getListaJogadores();
    }

    public ArrayList<Competicao> getListaCompeticoes() {
        return this.competicaoRepository.getListaCompeticoes();
    }


    // Consultar todas as competições que o Alverca ganhou.
    public ArrayList<Competicao> getCompeticoesGanhas() {
        ArrayList<Competicao> listaCompeticoes = this.competicaoRepository.getListaCompeticoes();
        ArrayList<Competicao> competicoesGanhas = new ArrayList<Competicao>();

        for (Competicao competicaoAtual : listaCompeticoes) {
            if (competicaoAtual.getGolos_nossos() > competicaoAtual.getGolos_adversarios()) {
                competicoesGanhas.add(competicaoAtual);
            }
        }
        return competicoesGanhas;
    }


    // Consulta a/as competições que o Alverca marcou mais golos.
    public ArrayList<Competicao> getCompeticoesComMaisGolos(){
        ArrayList<Competicao> listaCompeticoes = this.competicaoRepository.getListaCompeticoes();
        ArrayList<Competicao> competicoesComMaisGolos = new ArrayList<Competicao>();

        // Contador
        int numeroGolos = 0;

        //descobrir qual foi o maior número de golos
        for (Competicao competicaoAtual : listaCompeticoes) {
            if (competicaoAtual.getGolos_nossos() > numeroGolos) {
                numeroGolos = competicaoAtual.getGolos_nossos();
            }
        }

        //guardar no arrayList
        for (Competicao competicaoAtual : listaCompeticoes) {
            if (competicaoAtual.getGolos_nossos() == numeroGolos) {
                competicoesComMaisGolos.add(competicaoAtual);
            }
        }

        return competicoesComMaisGolos;
    }
}