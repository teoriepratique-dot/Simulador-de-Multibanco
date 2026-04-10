import java.util.InputMismatchException;
import java.util.Scanner;
// criação da classe contaBancaria
public class ContaBancaria {

    private double saldo;
    private String numeroConta;

    public ContaBancaria(String numeroConta, double saldoInicial) {
        this.numeroConta = numeroConta;
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public void depositar(double valor) throws ValorInvalidoException { // método depositar lança uma exceção personalizada
        if (valor <= 0) {
               throw new ValorInvalidoException("Valor de depósito inválido!");
        }
        saldo += valor;
    }

    public void levantar(double valor) throws SaldoInsuficienteException, ValorInvalidoException {
        if (valor <= 0) { // método levantar, lança duas exceções personalizadas
            throw new ValorInvalidoException("Valor inválido para levantamento!");
        } // Exceção personalizada

        if (valor > saldo) {
            throw new SaldoInsuficienteException("Saldo insuficiente!"); // Exceção personalizada
        }

        saldo -= valor;
    }
}
// Exceção personalizada (Checked Exception)
 class SaldoInsuficienteException extends Exception { // bloco que trata a exceção
    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
// Exceção personalizada (Checked Exception)
 class ValorInvalidoException extends Exception {
    public ValorInvalidoException(String mensagem) {
        super(mensagem);
    }
}

// classe ATM simula a interface do multibanco
 class ATM {

    private ContaBancaria conta;
    private Scanner scanner;

    public ATM(ContaBancaria conta) {
        this.conta = conta;
        scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n=== ATM ===");
            System.out.println("1. Consultar Saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Levantar");
            System.out.println("0. Sair");
            System.out.print("Escolha: ");

            try { // bloco onde o código pode gerar exceção
                opcao = scanner.nextInt();

                switch (opcao) {
                    case 1:
                        consultarSaldo();
                        break;
                    case 2:
                        depositar();
                        break;
                    case 3:
                        levantar();
                        break;
                    case 0:
                        System.out.println("Obrigado por usar o ATM!");
                        break;
                    default:
                        System.out.println("Opção inválida!");
                }

            } catch (InputMismatchException e) { // bloco que captura e trata a exceção
                System.out.println("Erro: Digite um número válido!");
                scanner.next(); // limpa entrada inválida
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
            // Usando try-catch para lidar com a exceção
        }
    }

    private void consultarSaldo() {
        System.out.println("Saldo atual: " + conta.getSaldo());
    }

    private void depositar() throws ValorInvalidoException {
        System.out.print("Valor para depositar: ");
        double valor = scanner.nextDouble();
        conta.depositar(valor);
        System.out.println("Depósito realizado com sucesso!");
    }

    private void levantar() throws SaldoInsuficienteException, ValorInvalidoException {
        System.out.print("Valor para levantar: ");
        double valor = scanner.nextDouble();
        conta.levantar(valor);
        System.out.println("Levantamento realizado com sucesso!");
    } // throws foi usado para declarar exceção personalizada
}
// Método Main para execução do código, sem ele o código não funciona
 class Main {
    public static void main(String[] args) {

        ContaBancaria conta = new ContaBancaria("12345", 1000);
        ATM atm = new ATM(conta);

        atm.iniciar();
    }
}
