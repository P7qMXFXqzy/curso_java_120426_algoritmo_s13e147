package entidades;

public abstract class Pessoa {
	private String nome;
    private Double rendaAnual;

    public Pessoa(String nome, Double rendaAnual) {
        this.nome = nome;
        this.rendaAnual = rendaAnual;
    }
    
    public String getNome() {
    	return this.nome;
    }
    
    public Double getRendaAnual() {
    	return this.rendaAnual;
    }
    
    public abstract Double calcularImposto();
    
    public abstract String toString();
}
