package controllers;

import models.Competicao;
import models.Jogador;
import repositories.CompeticaoRepository;
import repositories.JogadorRepository;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Objects;

public class TreinadorController {

    private CompeticaoRepository competicaoRepository;
    private JogadorRepository jogadorRepository;

    public TreinadorController() throws FileNotFoundException {
        this.competicaoRepository = new CompeticaoRepository();
        this.jogadorRepository = new JogadorRepository();
    }

    public ArrayList<Competicao> procurarPorAno(int anoAPesquisar) throws FileNotFoundException {

        ArrayList<Competicao> competicoesAnoAPesquisar = new ArrayList<Competicao>();

        for (Competicao competicaoAtual : this.competicaoRepository.getListaCompeticoes()) {
            String dataAtual = competicaoAtual.getData();
            String[] dataSeparada = dataAtual.split("-");
            int anoAtual = Integer.parseInt(dataSeparada[2]);

            if(anoAtual== anoAPesquisar){
                competicoesAnoAPesquisar.add(competicaoAtual);
            }
        }
        return competicoesAnoAPesquisar;
    }

    public double descobrirRankingDefesa() {

        double soma = 0;

        for (Jogador jogadorAtual : this.jogadorRepository.getListaJogadores()) {

         soma += jogadorAtual.getRankingDefesa();
        }
        return (soma/jogadorRepository.getListaJogadores().size());
    }

    public double descobrirRankingAtaque() {

        double soma = 0;

        for (Jogador jogadorAtual : this.jogadorRepository.getListaJogadores()) {

           soma += jogadorAtual.getRankingAtaque();
        }
        return (soma/jogadorRepository.getListaJogadores().size());
    }


    public Jogador melhorDefesa(){

        Jogador zeca = new Jogador(0 , " " , 0 , " ", 0 , 0 , 0);

        for (Jogador jogadorAtual : this.jogadorRepository.getListaJogadores()) {

            if (jogadorAtual.getRankingDefesa() > zeca.getRankingDefesa()){
                zeca = jogadorAtual;

            }
        }
        return zeca;
    }

    public Jogador melhorAtacante() {

        Jogador zeca = new Jogador(0, " ", 0, " ", 0, 0, 0);

        for (Jogador jogadorAtual : this.jogadorRepository.getListaJogadores()) {

            if (jogadorAtual.getRankingAtaque() > zeca.getRankingAtaque()) {
                zeca = jogadorAtual;
            }

        }
        return zeca;
    }



}
