package rotinabancaria;

import java.util.Random;
import java.util.Scanner;

public class Conta {
    private int numero_conta;
    private String titular_conta;
    private double saldo;
    private Scanner entrada;

    public Conta(String nome_titular, double saldo_inicial) {
        this.titular_conta = nome_titular;
        this.saldo = saldo_inicial;
        this.entrada = new Scanner(System.in);

        Random gerador_numero = new Random();
        this.numero_conta = gerador_numero.nextInt(9000) + 1000;
    }

    public void VerSaldo() {
        System.out.println("\n=== EXTRATO DA CONTA ===");
        System.out.println("Número da conta: " + numero_conta);
        System.out.println("Titular da conta: " + titular_conta);
        System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
        System.out.println("========================\n");
    }

    public void Saque(double valor_saque) {
        if (valor_saque <= 0) {
            System.out.println("ERRO! Valor de saque inválido!");
        } else if (saldo >= valor_saque) {
            saldo -= valor_saque;
            System.out.println("Saque realizado com sucesso!");
            System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
        } else {
            System.out.println("ERRO! Saldo insuficiente!");
        }
    }

    public void Deposito(double valor_deposito) {
        if (valor_deposito <= 0) {
            System.out.println("ERRO! Valor de depósito inválido!");
        } else {
            saldo += valor_deposito;
            System.out.println("Depósito realizado com sucesso!");
            System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
        }
    }

    public void Emprestimo(double valor_emprestimo) {
        if (valor_emprestimo <= 0) {
            System.out.println("ERRO! Valor de empréstimo inválido!");
            return;
        }

        if (saldo >= 5000) {
            double limiteEmprestimo = saldo * 3;

            if (valor_emprestimo <= limiteEmprestimo) {
                saldo += valor_emprestimo;
                System.out.println("Empréstimo aprovado!");
                System.out.println("Valor creditado: R$ " + String.format("%.2f", valor_emprestimo));
                System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
            } else {
                System.out.println("Empréstimo recusado!");
                System.out.println("Valor solicitado excede o limite máximo de R$ " +
                        String.format("%.2f", limiteEmprestimo));
            }
        } else {
            System.out.println("Empréstimo negado!");
            System.out.println("Para solicitar empréstimo, seu saldo deve ser superior a R$ 5.000,00");
            System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
        }
    }

    public void Liberar_cartao() {
        if (saldo < 2500) {
            System.out.println("ERRO! Saldo insuficiente para liberar o cartão de crédito!");
            System.out.println("Saldo atual: R$ " + String.format("%.2f", saldo));
            System.out.println("Saldo mínimo necessário: R$ 2.500,00");
        } else {
            System.out.println("Parabéns! Cartão de crédito solicitado com sucesso!");
            System.out.println("Seu cartão será enviado em até 10 dias úteis.");

            // Sugerindo um limite baseado no saldo
            double limiteSugerido = saldo * 0.5; // 50% do saldo
            System.out.println("Limite sugerido: R$ " + String.format("%.2f", limiteSugerido));
        }
    }

    public void Iniciar() {
        System.out.println("Bem-vindo ao Proa Bank!");
        System.out.println("Conta criada para: " + titular_conta);

        int opcao;
        do {
            Exibir_menu();
            opcao = entrada.nextInt();
            Escolher_funcao(opcao);
        } while (opcao != 6);
    }

    private void Exibir_menu() {
        System.out.println("\n=== PROA BANK ===");
        System.out.println("1- Ver saldo");
        System.out.println("2- Sacar");
        System.out.println("3- Depositar");
        System.out.println("4- Solicitar empréstimo");
        System.out.println("5- Solicitar cartão de crédito");
        System.out.println("6- Sair");
        System.out.print("Escolha uma opção: ");
    }

    private void Escolher_funcao(int opcao) {
        double valor;

        switch (opcao) {
            case 1:
                VerSaldo();
                break;
            case 2:
                System.out.print("Digite o valor a ser sacado: R$ ");
                valor = entrada.nextDouble();
                Saque(valor);
                break;
            case 3:
                System.out.print("Digite o valor a ser depositado: R$ ");
                valor = entrada.nextDouble();
                Deposito(valor);
                break;
            case 4:
                System.out.print("Digite o valor do empréstimo: R$ ");
                valor = entrada.nextDouble();
                Emprestimo(valor);
                break;
            case 5:
                Liberar_cartao();
                break;
            case 6:
                System.out.println("Obrigado por usar o Proa Bank! Até logo!");
                break;
            default:
                System.out.println("Opção inválida! Tente novamente.");
        }
    }
}