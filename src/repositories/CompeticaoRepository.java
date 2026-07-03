package repositories;
import models.Competicao;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import static tools.CsvReader.lerFicheiroCsvCompeticoes;

public class CompeticaoRepository {
    ArrayList<Competicao> listaCompeticoes;

    // Constructor
    public CompeticaoRepository() throws FileNotFoundException {
        this.listaCompeticoes = lerFicheiroCsvCompeticoes("resources/competicoes.csv");
    }


    // Getter
    public ArrayList<Competicao> getListaCompeticoes() {
        return listaCompeticoes;
    }
}
