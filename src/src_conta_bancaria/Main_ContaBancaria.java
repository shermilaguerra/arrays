/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package src_conta_bancaria;

/**
 *
 * @author usuario
 */
public class Main_ContaBancaria {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //numero, cliente, limite,  taxaManutencao
        ContaCorrente cc = new ContaCorrente("12345", "Mila Pereira Lopez", 1000.0, 2.0);  
        System.out.println("====== TESTANDO CONTA CORRENTE ====");
        System.out.println( "Nome Cliente : " + cc.cliente);
        System.out.println( "Nro conta : " + cc.numero);
        cc.depositar(500.0);
        cc.sacar(200.0);
        cc.sacar(1500.0); // Testando o limite
        cc.consultar_saldo();
        cc.mostrar_informacoes();
     
    }
    
}
