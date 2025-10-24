/*
 * Classe Retangulo herda da classe poligono porque tem as carateristica e metodos
 *  mas eu sobreescrevo o metodo getArea da classe pai porque o o calculo da area é unico para cada classe filha Retangulo
 *
 */
package src_heranca_polimorfismo_cAbstrata;

public class Retangulo extends Poligono {
    
    public Retangulo(int altura, int largura) {//No Java super() invoca o constructor, sem argumentos, da classe pai.
        super(altura, largura);
    }

    @Override//Reescrever um método que foi herdado, aonde seu comportamento na classe Pai, se difere do seu comportamento na classe filha. Ou seja, eles possuem o mesmo nome, mas, funcionalidades ou ações diferentes. 
    public float getArea() {
        return getAltura() * getLargura(); // Área diferente do triângulo
    }
}    