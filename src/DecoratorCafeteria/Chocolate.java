package DecoratorCafeteria;

public class Chocolate extends CafeDecorator {

    public Chocolate(Cafe cafe){
        super(cafe);
    }

    public String getDescricao(){
        String descSemChocolate = cafe.getDescricao();
        return descSemChocolate + " chocolate(50%), ";
    }

    public double getCusto(){
        double custoSemChocolate = cafe.getCusto();
        return custoSemChocolate + 3.0;
    }
}
