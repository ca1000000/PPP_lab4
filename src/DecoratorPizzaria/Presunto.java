package DecoratorPizzaria;

public class Presunto extends PizzaDecorator{

    public Presunto (Pizza pizza){
        super(pizza);
    }

    public String getDescricao(){
        String descSemPresunto = super.getDescricao();
        return descSemPresunto + " presunto,";
    }
}
