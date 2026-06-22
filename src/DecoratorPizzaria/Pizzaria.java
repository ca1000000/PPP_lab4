package DecoratorPizzaria;

public class Pizzaria {

    static void main(String[] args) {

        Pizza marguerita = new Tomate(new Queijo(new MassaFinaPizza()));
        System.out.print("A pizza MARGUERITA tem "+ marguerita.getDescricao());
        System.out.println(" Custa "+ marguerita.getPreco() + " reais!");

        Pizza portuguesa = new Tomate(new Queijo(new Presunto(new Ovo(new MassaEspessaPizza()))));
        System.out.print("A pizza PORTUGUESA tem "+ portuguesa.getDescricao());
        System.out.println("Custa "+ portuguesa.getPreco() + " reais!");

    }
}
