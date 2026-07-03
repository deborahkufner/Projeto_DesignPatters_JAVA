package models;

public class Competicao {
    private String data;
    private String competicao;
    private String adversario;
    private int golos_nossos;
    private int golos_adversarios;


    public Competicao(String data, String competicao, String adversario, int golos_nossos, int golos_adversarios) {
        this.data = data;
        this.competicao = competicao;
        this.adversario = adversario;
        this.golos_nossos = golos_nossos;
        this.golos_adversarios = golos_adversarios;
    }

    public String getData() {
        return data;
    }

    public String getCompeticao() {
        return competicao;
    }

    public String getAdversario() {
        return adversario;
    }

    public int getGolos_nossos() {
        return golos_nossos;
    }

    public int getGolos_adversarios() {
        return golos_adversarios;
    }

    public void setData(String data) {
        this.data = data;
    }

    public void setCompeticao(String competicao) {
        this.competicao = competicao;
    }

    public void setAdversario(String adversario) {
        this.adversario = adversario;
    }

    public void setGolos_nossos(int golos_nossos) {
        this.golos_nossos = golos_nossos;
    }

    public void setGolos_adversarios(int golos_adversarios) {
        this.golos_adversarios = golos_adversarios;
    }

    @Override
    public String toString() {
        return this.data +" | "+this.competicao +" | Adversário: "+this.adversario;
    }
}
