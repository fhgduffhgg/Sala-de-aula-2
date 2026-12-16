package atividade01;

public class Main {
    public static void main(String[] args) {
        ContaBancaria conta1 = new ContaBancaria();
        conta1.titular = "Luiz Felipe";
        conta1.numeroConta = 12345;
        conta1.saldo = 500.00;

        System.out.println("=== Situação inicial ===");
        conta1.exibirSaldo();

        System.out.println("\n=== Operações ===");
        conta1.depositar(250.00);
        conta1.sacar(100.00);
        conta1.sacar(1000.00); // saldo insuficiente

        System.out.println("\n=== Saldo atualizado ===");
        conta1.exibirSaldo();
    }
}
