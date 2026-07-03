package tools;

import models.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class CsvReader {

    public static ArrayList<Jogador> lerFicheiroCsvJogadores(String filePath) throws FileNotFoundException {

        File ficheiro = new File(filePath);
        Scanner fileScanner = new Scanner(ficheiro);

        ArrayList<Jogador> listaJogadores= new ArrayList<Jogador>();

        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String linha = fileScanner.nextLine();
            String[] linhaSeparada = linha.split(";");

            int numero = Integer.parseInt(linhaSeparada[0]) ;
            String nome = linhaSeparada[1];
            int idade = Integer.parseInt(linhaSeparada[2]);
            String nacionalidade = linhaSeparada[3];
            int ranking_defesa = Integer.parseInt(linhaSeparada[4]);
            int ranking_ataque = Integer.parseInt(linhaSeparada[5]);
            double valor_compra = Double.parseDouble(linhaSeparada[6]);



            Jogador jogadorAtual = new Jogador(numero, nome, idade, nacionalidade, ranking_defesa, ranking_ataque, valor_compra);
            listaJogadores.add(jogadorAtual);

        }

        return listaJogadores;

    }

    public static ArrayList<Competicao> lerFicheiroCsvCompeticoes(String filePath) throws FileNotFoundException {

        File ficheiro = new File(filePath);
        Scanner fileScanner = new Scanner(ficheiro);

        ArrayList<Competicao> listaCompeticoes = new ArrayList<Competicao>();

        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String linha = fileScanner.nextLine();
            String[] linhaSeparada = linha.split(";");

            String data = linhaSeparada[0];
            String competicao = linhaSeparada[1];
            String adversario = linhaSeparada[2];
            int golos_nossos = Integer.parseInt(linhaSeparada[3]);
            int golos_adversarios = Integer.parseInt(linhaSeparada[4]);

            Competicao competicaoAtual = new Competicao(data, competicao, adversario, golos_nossos, golos_adversarios);
            listaCompeticoes.add(competicaoAtual);

        }

        return listaCompeticoes;

    }

    public static ArrayList<Login> lerFicheiroCsvLogin(String filePath) throws FileNotFoundException {

        File ficheiro = new File(filePath);
        Scanner fileScanner = new Scanner(ficheiro);

        ArrayList<Login> listaUsers = new ArrayList<Login>();

        fileScanner.nextLine();

        while (fileScanner.hasNextLine()) {

            String linha = fileScanner.nextLine();
            String[] linhaSeparada = linha.split(";");

            String tipo_conta = linhaSeparada[0];
            String utilizador = linhaSeparada[1];
            String password = linhaSeparada[2];

            Login loginAtual = new Login(tipo_conta, utilizador, password);
            listaUsers.add(loginAtual);

        }

        return listaUsers;

    }
}


