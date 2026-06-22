package DecoratorPizzaria;

public class Queijo extends PizzaDecorator{

    public Queijo(Pizza pizza){
        super(pizza);
    }

    public String getDescricao(){
        String descSemQueijo = super.getDescricao();
        return descSemQueijo + " queijo e";
    }

    public double getPreco(){
        double precoSemQueijo = super.getPreco();
        return precoSemQueijo + 6.0;
    }
}
