
package src_conta_bancaria;

public abstract class ContaBancaria {// Classe abstrata chamada conta bancaria
    // Atributos com acessos diferentes
    protected String numero;     // Protected - acessível pelas classes filhas
    protected String cliente;    // Protected - acessível pelas classes filhas  
    private double saldo;        // Private - controle total sobre o saldo
    
    // Construtor
    public ContaBancaria(String numero, String cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = 0.0;
    }


// GETTERS E SETTERS APENAS PARA O SALDO ( é private)
    public double getSaldo() {
        return saldo;
    }
    
    // Setter protegido - só classes do mesmo pacote ou herdeiras podem usar
    protected void setSaldo(double saldo) {
        this.saldo = saldo;
    }

   
    // Métodos comuns a todas as contas
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$ " + valor + " realizado com sucesso!");
        } else {
            System.out.println("Valor de depósito inválido!");
        }
    }
    public void consultar_saldo() {
        System.out.println("Saldo atual: R$ " + saldo);
    }
    // Método abstrato - cada tipo de conta implementa seu próprio saque
    public abstract boolean sacar(double valor);
            
    public void mostrar_informacoes() {
    }
   
}