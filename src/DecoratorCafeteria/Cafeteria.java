package DecoratorCafeteria;

public class Cafeteria {

    static void main(String[] args) {
        Cafe mocha = new Leite(new Canela(new Chocolate(new TorraMedia(new Espresso()))));
        System.out.print("O Mocha é preparado com " + mocha.getDescricao());
        System.out.println(" Ele custa " + mocha.getCusto() + " reais.");

        Cafe mochaDecaf = new Leite(new Canela(new TorraEscura(new Decaf())));
        System.out.print("Sua versão descafeinada é preparada com uma versão do espresso " + mochaDecaf.getDescricao());
        System.out.print(" Ela custa " + mochaDecaf.getCusto() + " reais.");
    }

}
