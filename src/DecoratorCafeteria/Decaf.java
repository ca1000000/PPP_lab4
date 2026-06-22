package DecoratorCafeteria;

public class Decaf implements Cafe{

    public String getDescricao(){
        return "descafeinado,";
    }

    public double getCusto() {
        return 6.50;
    }
}
