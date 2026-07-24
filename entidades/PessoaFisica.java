package entidades;

public class PessoaFisica extends Pessoa {
	private Double gastosComSaude;

    public PessoaFisica(String nome, Double rendaAnual, Double gastosComSaude) {
        super(nome, rendaAnual);
        this.gastosComSaude = gastosComSaude;
    }

	@Override
	public Double calcularImposto() {
		Double imposto, metadeGastosComSaude;

        if (getRendaAnual() < 20000.00) {
            imposto = getRendaAnual() * 0.15;
        }
        else {
            imposto = getRendaAnual() * 0.25;
        }
        
        metadeGastosComSaude = (this.gastosComSaude / 2); //>>> 50% dos gastos com saúde.
        imposto -= metadeGastosComSaude; 

        return imposto;
	}
	
	@Override
	public String toString() {
		Double imposto = this.calcularImposto();
		return (this.getNome() + ": $" + (String.format("%.2f", imposto)));
	}
}
