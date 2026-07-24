/*
Fazer um programa para ler os dados de N contribuintes (N fornecido pelo usuário), os quais
podem ser pessoa física ou pessoa jurídica, e depois mostrar o valor do imposto pago por cada um, bem como o 
total de imposto arrecadado.
Os dados de pessoa física são: nome, renda anual e gastos com saúde. Os dados de pessoa jurídica são nome, renda 
anual e número de funcionários. As regras para cálculo de imposto são as seguintes:
Pessoa física: pessoas cuja renda foi abaixo de 20000.00 pagam 15% de imposto. Pessoas com renda de 20000.00 em 
diante pagam 25% de imposto. Se a pessoa teve gastos com saúde, 50% destes gastos são abatidos no imposto.
Exemplo: uma pessoa cuja renda foi 50000.00 e teve 2000.00 em gastos com saúde, o imposto fica: 
(50000* 25% ) - ( 2000 * 50%) = 11500.00
Pessoa jurídica: pessoas jurídicas pagam 16% de imposto. Porém, se a empresa possuir mais de 10 funcionários, 
ela paga 14% de imposto.
Exemplo: uma empresa cuja renda foi 400000.00 e possui 25 funcionários, o imposto fica: 400000* 14% = 56000.00
 */


package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;

import entidades.Pessoa;
import entidades.PessoaFisica;
import entidades.PessoaJuridica;

public class Main {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        List<Pessoa> pessoas = new ArrayList<>();
        int quantidadePessoas;
        char tipo;
        Double totalImpostos = 0.0;
        Double imposto;

        System.out.print("Digite o número de contribuintes: ");
        quantidadePessoas = scanner.nextInt();

        //Array para inserir cada contribuinte.
        for (int i = 1; i <= quantidadePessoas; i++) {

            System.out.println();
            System.out.println("Dados do contribuinte #" + i + ":");

            System.out.print("Pessoa física ou jurídica (f/j)? ");
            tipo = scanner.next().charAt(0);

            scanner.nextLine();
            
            //Perguntar nome e renda para todos os tipos de pessoas.
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            System.out.print("Renda anual: ");
            Double rendaAnual = scanner.nextDouble();

            //Perguntar o gasto com saúde apenas para pessoas físicas
            if (tipo == 'f') {
                System.out.print("Gastos com saúde: ");
                Double gastosComSaude = scanner.nextDouble();
                pessoas.add(new PessoaFisica(nome, rendaAnual, gastosComSaude));
            }
            //Perguntar a quantidade de funcionários apenas para pessoas jurídicas.
            else if (tipo == 'j') {
                System.out.print("Número de funcionários: ");
                Integer numeroFuncionarios = scanner.nextInt();
                pessoas.add(new PessoaJuridica(nome, rendaAnual, numeroFuncionarios));
            }
        }

        System.out.println();
        System.out.println("IMPOSTOS PAGOS:");

        //Primeiro mostrar o imposto pago por cada um (já aproveitar o loop para calcular o total também).
        for (Pessoa pessoa : pessoas) {

            imposto = pessoa.calcularImposto();

            System.out.println(pessoa.toString());

            totalImpostos += imposto;
        }

        //Fim do código, mostrar o total de imposto arrecadado.
        System.out.println();
        System.out.printf("TOTAL DE IMPOSTOS: $%.2f%n", totalImpostos);

        scanner.close();
    }
}