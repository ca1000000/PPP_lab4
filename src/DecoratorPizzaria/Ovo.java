package DecoratorPizzaria;

public class Ovo extends PizzaDecorator {

    public Ovo (Pizza pizza){
        super(pizza);
    }

    public String getDescricao(){
       String descSemOvos = super.getDescricao();
       return descSemOvos + " ovos,";
    }

    public double getPreco(){
        double precoSemOvos = super.getPreco();
        return precoSemOvos + 2.00;
    }

}
