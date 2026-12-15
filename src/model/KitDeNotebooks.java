package model;
public class KitDeNotebooks extends Equipamento {
    public KitDeNotebooks(String codigo, String nome) {
        super(codigo, nome);
    }
    @Override
    public String getTipo() { return "Kit de Notebooks"; }
    @Override
    public int getDuracaoMaxima() { return 4; }
}
