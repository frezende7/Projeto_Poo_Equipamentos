package model;
public class KitDeRobotica extends Equipamento {
    public KitDeRobotica(String codigo, String nome) {
        super(codigo, nome);
    }
    @Override
    public String getTipo() { return "Kit de Robotica"; }
    @Override
    public int getDuracaoMaxima() { return 3; }
}
