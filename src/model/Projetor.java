package model;
public class Projetor extends Equipamento {
    public Projetor(String codigo, String nome) {
        super(codigo, nome);
    }
    @Override
    public String getTipo() { return "Projetor"; }
    @Override
    public int getDuracaoMaxima() { return 2; }
}
