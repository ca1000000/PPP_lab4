package DecoratorCafeteria;

public class Leite extends CafeDecorator {

    public Leite(Cafe cafe){
        super(cafe);
    }

    public String getDescricao(){
        String descSemLeite = cafe.getDescricao();
        return descSemLeite + "e leite!";
    }

    public double getCusto(){
        double precoSemLeite = cafe.getCusto();
        return precoSemLeite + 2.50;
    }
}
