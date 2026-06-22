package DecoratorCafeteria;

public class Canela extends CafeDecorator {

    public Canela(Cafe cafe){
        super(cafe);
    }

    public String getDescricao(){
        String descSemCanela = super.getDescricao();
        return descSemCanela + "canela ";
    }

    public double getCusto(){
        double custoSemCanela = super.getCusto();
        return custoSemCanela + 1.0;
    }
}
