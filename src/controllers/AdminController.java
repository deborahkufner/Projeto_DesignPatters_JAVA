package controllers;

import models.Jogador;
import repositories.CompeticaoRepository;
import repositories.JogadorRepository;

import java.io.FileNotFoundException;

public class AdminController {

    private JogadorRepository jogadorRepository;

    public AdminController() throws FileNotFoundException {
        this.jogadorRepository = new JogadorRepository();
    }

    public double valorTotalEquipa() {

        double valorTotal = 0;

        for (Jogador jogadorAtual : this.jogadorRepository.getListaJogadores()) {
            valorTotal += jogadorAtual.getValorCompra();
        }
        return valorTotal;

    }

    public Jogador jogadorMaisBarato() {

        Jogador jogadorBarato = this.jogadorRepository.getListaJogadores().get(0);
        for (Jogador jogadorAtual : this.jogadorRepository.getListaJogadores()) {

            if (jogadorAtual.getValorCompra() < jogadorBarato.getValorCompra()) {
                jogadorBarato = jogadorAtual;
            }
        }

        return jogadorBarato;

    }

    public Jogador jogadorMaisCaro() {
        Jogador jogadorCaro = this.jogadorRepository.getListaJogadores().get(0);
        for (Jogador jogadorAtual : this.jogadorRepository.getListaJogadores()) {

            if (jogadorAtual.getValorCompra() > jogadorCaro.getValorCompra()) {
                jogadorCaro = jogadorAtual;
            }
        }
        return jogadorCaro;

    }

    public double mediaValorJogadores() {

        double media = valorTotalEquipa()/ jogadorRepository.getListaJogadores().size();

        return Math.round(media * 100.0) / 100.0;
        }
}
