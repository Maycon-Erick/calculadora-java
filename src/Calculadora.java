//Primeira versão da calculadora: Esse programa lê dois números e devolve as principais expressões aritméticas.

import java.util.Locale;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args){

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        double numero1, numero2, soma, subtracao, multiplicacao, divisao, resto, potencia, raizQuadrada1, raizQuadrada2;

        System.out.print("Primeiro número: ");
        numero1 = sc.nextDouble();
        System.out.print("Segundo número: ");
        numero2 = sc.nextDouble();

        //Lógica dos resultados das expressões aritméticas.

        soma = numero1 + numero2;
        subtracao = numero1 - numero2;
        multiplicacao = numero1 * numero2;
        divisao = numero1 / numero2;
        resto = numero1 % numero2;
        potencia = Math.pow(numero1, numero2);
        raizQuadrada1 = Math.sqrt(numero1);
        raizQuadrada2 = Math.sqrt(numero2);

        System.out.printf("Soma: %.2f%n", soma);
        System.out.printf("Subtração: %.2f%n", subtracao);
        System.out.printf("Multiplicação: %.2f%n", multiplicacao);
        System.out.printf("Divisão: %.2f%n", divisao);
        System.out.printf("Resto: %.2f%n", resto);
        System.out.printf("Potência: %.2f%n", potencia);
        System.out.printf("Raiz quadrada do primeiro: %.2f%n", raizQuadrada1);
        System.out.printf("Raiz quadrada do segundo: %.2f%n", raizQuadrada2);

        sc.close();
    }
}
