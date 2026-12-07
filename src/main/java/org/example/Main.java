
package org.example;

public class Main {

    public static void main(String[] args) {

        double valorVenda = 6000.0;

        double comissao = calcularComissao(valorVenda);

        System.out.println("Comissão: R$ " + comissao);
    }

    public static double calcularComissao(double valorVenda) {

        double comissaoBaixa = 0.05;
        double comissaoMedia = 0.10;
        double comissaoAlta = 0.15;

        if (valorVenda < 1000) {
            return valorVenda * comissaoBaixa;

        } else if (valorVenda <= 5000) {
            return valorVenda * comissaoMedia;

        } else {
            return valorVenda * comissaoAlta;
        }
    }
}















