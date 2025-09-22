import java.util.Scanner;

public class ReajusteCobrador {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Entrada
        System.out.print("Digite o salário atual do cobrador: R$ ");
        double salarioAtual = entrada.nextDouble();

        double percentualAumento;

        // Definir percentual conforme faixa salarial
        if (salarioAtual <= 280) {
            percentualAumento = 0.20;
        } else if (salarioAtual <= 700) {
            percentualAumento = 0.15;
        } else if (salarioAtual <= 1500) {
            percentualAumento = 0.10;
        } else {
            percentualAumento = 0.05;
        }

        // Cálculos
        double valorAumento = salarioAtual * percentualAumento;
        double novoSalario = salarioAtual + valorAumento;

        // Inflação de 3,8%
        double inflacao = 0.038;

        // Salário com inflação descontada (aumento real)
        double aumentoReal = valorAumento - (salarioAtual * inflacao);

        // Saída
        System.out.printf("Salário antes do reajuste: R$ %.2f\n", salarioAtual);
        System.out.printf("Percentual de aumento aplicado: %.0f%%\n", percentualAumento * 100);
        System.out.printf("Valor do aumento: R$ %.2f\n", valorAumento);
        System.out.printf("Novo salário após o aumento: R$ %.2f\n", novoSalario);
        System.out.printf("Valor do aumento real (descontando a inflação): R$ %.2f\n", aumentoReal);

        entrada.close();
    }
}