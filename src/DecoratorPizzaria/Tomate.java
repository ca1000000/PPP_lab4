package DecoratorPizzaria;

public class Tomate extends PizzaDecorator{

    public Tomate(Pizza pizza){
        super(pizza);
    }

    public String getDescricao(){
        String descSemTomate = super.getDescricao();
        return descSemTomate + " tomates.";
    }

    public double getPreco(){
        double precoSemTomate = super.getPreco();
        return precoSemTomate + 1.0;
    }
}
