/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package src_arrays;

/**
 *
 * @author usuario
 */
public class MainArrays {

    public static void main(String[] args){   // Cria um array de figuras (usando a classe mãe)
        Figura[] figuras = new Figura[2];

        // Armazena objetos diferentes no mesmo array
        figuras[0] = new TrianguloRetangulo(2, 5);
        figuras[1] = new Retangulo(5, 10);

        // Percorre o array e imprime as áreas
        for (int i = 0; i < figuras.length; i++) {
            System.out.println("Área da figura " + (i + 1) + ": " + figuras[i].getArea());
        }
    }
    
}
