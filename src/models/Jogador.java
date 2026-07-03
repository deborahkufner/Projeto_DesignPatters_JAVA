package models;

public class Jogador {
    private int id;
    private String nome;
    private int idade;
    private String nacionalidade;
    private int rankingDefesa;
    private int rankingAtaque;
    private double valorCompra;

    public Jogador(int id, String nome, int idade, String nacionalidade, int rankingDefesa, int rankingAtaque, double valorCompra) {
        this.id = id;
        this.nome = nome;
        this.idade = idade;
        this.nacionalidade = nacionalidade;
        this.rankingDefesa = rankingDefesa;
        this.rankingAtaque = rankingAtaque;
        this.valorCompra = valorCompra;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public int getRankingDefesa() {
        return rankingDefesa;
    }

    public int getRankingAtaque() {
        return rankingAtaque;
    }

    public double getValorCompra() {
        return valorCompra;
    }

    public void setRanking_Ataque(int rankingAtaque) {
        this.rankingAtaque = rankingAtaque;
    }

    public void setRanking_Defesa(int rankingDefesa) {
        this.rankingDefesa = rankingDefesa;
    }

    @Override
    public String toString() {
        return this.id + " | " + this.nome + " | " + this.nacionalidade + " | Valor: " + this.valorCompra + " €";
    }


}
