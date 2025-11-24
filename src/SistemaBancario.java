class Conta {
    private String titular;
    private int numero;
    private String agencia;
    private double saldo;
    private String dataAbertura;

    public Conta(String titular, int numero, String agencia, double saldo, String dataAbertura) {
        this.titular = titular;
        this.numero = numero;
        this.agencia = agencia;
        this.saldo = saldo;
        this.dataAbertura = dataAbertura;
    }
}

public class SistemaBancario {
    public static void main(String[] args) {
        Conta minhaConta = new Conta("Roseane Silva", 123456, "001-B", 1000.50, "2023-01-15");
    }
}
