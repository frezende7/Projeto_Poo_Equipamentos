package model;
public abstract class Equipamento implements Reservavel {
    private String codigo;
    private String nome;
    public Equipamento(String codigo, String nome) {
        this.codigo = codigo;
        this.nome = nome;
    }
    public String getCodigo() { return codigo; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public abstract String getTipo();
    @Override
    public abstract int getDuracaoMaxima();
    @Override
    public String toString() {
        return codigo + " - " + nome + " | Tipo: " + getTipo()
                + " | Limite: " + getDuracaoMaxima() + "h";
    }
}
