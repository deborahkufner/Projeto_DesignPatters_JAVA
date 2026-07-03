package controllers;

import models.Login;
import repositories.LoginRepository;

import java.io.FileNotFoundException;

public class LoginController {

    private LoginRepository loginRepository;

    public LoginController() throws FileNotFoundException {
        this.loginRepository= new LoginRepository();
    }

    public String validarLogin(String usernameIntroduzido, String passwordIntroduzida) {

        for (Login utilizadorAtual : this.loginRepository.getListaLogin()) {

            if(utilizadorAtual.getUtilizador().equals(usernameIntroduzido) && utilizadorAtual.getPassword().equals(passwordIntroduzida)){
                return utilizadorAtual.getTipoConta();
            }
        }

        return null;
    }
}

