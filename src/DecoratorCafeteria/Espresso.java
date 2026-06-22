package DecoratorCafeteria;

public class Espresso implements Cafe{

    public String getDescricao(){
        return "uma dose de espresso,";
    }

    public double getCusto(){
        return 5.0;
    }

}
