package repositories;

import models.Jogador;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import static tools.CsvReader.lerFicheiroCsvJogadores;

public class JogadorRepository {
    ArrayList<Jogador> listaJogadores;

    //CONSTRUTOR
    public JogadorRepository() throws FileNotFoundException {
        this.listaJogadores = lerFicheiroCsvJogadores("resources/jogadores.csv");
    }

    // Getter
    public ArrayList<Jogador> getListaJogadores() {
        return listaJogadores;
    }
}
