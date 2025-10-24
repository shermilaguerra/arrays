
package src_conta_bancaria;
public class ContaCorrente extends ContaBancaria {
    private double limite;
    private double taxaManutencao;
    
    public ContaCorrente(String numero, String cliente, double limite, double taxaManutencao) {
        super(numero, cliente);
        this.limite = limite;
        this.taxaManutencao = taxaManutencao;
    }

    @Override
    public boolean sacar(double valor) {
        // numero e cliente são acessíveis diretamente (porque são protected)
        // saldo precisa de getter/setter (private)
        if (valor > 0 && (getSaldo() + limite) >= valor) {
            setSaldo(getSaldo() - valor);
            System.out.println("Saque de R$ " + valor + " realizado da conta " + numero); // numero direto!
            return true;
        } else {
            System.out.println("Saldo insuficiente para " + cliente + "! Limite disponível: R$ " + (getSaldo() + limite));
            return false;
        }
    }
         
    };

