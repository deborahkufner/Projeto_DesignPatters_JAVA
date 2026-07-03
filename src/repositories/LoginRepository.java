package repositories;

import models.Jogador;
import models.Login;
import tools.CsvReader;

import java.io.FileNotFoundException;
import java.util.ArrayList;

public class LoginRepository {

    private ArrayList<Login> listaLogin;

    public LoginRepository() throws FileNotFoundException {
        this.listaLogin = CsvReader.lerFicheiroCsvLogin("resources/login_alverca.csv");
    }

    public ArrayList<Login> getListaLogin() {
        return listaLogin;
    }


}
