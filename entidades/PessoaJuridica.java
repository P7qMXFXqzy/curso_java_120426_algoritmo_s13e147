package entidades;

public class PessoaJuridica extends Pessoa {
	private Integer numeroDeFuncionarios;

    public PessoaJuridica(String nome, Double rendaAnual, Integer numeroDeFuncionarios) {
        super(nome, rendaAnual);
        this.numeroDeFuncionarios = numeroDeFuncionarios;
    }
    
    @Override
	public Double calcularImposto() {
    	Double imposto, porcentagemImposto;

        if (this.numeroDeFuncionarios > 10) { porcentagemImposto = 14.00;}
        else {porcentagemImposto = 16.00;}
        
        imposto = (getRendaAnual() * porcentagemImposto) / 100; //regra de 3; x * y / 100

        return imposto;
    }
    
    @Override
	public String toString() {
		Double imposto = this.calcularImposto();
		return (this.getNome() + ": $" + (String.format("%.2f", imposto)));
	}

}
