package DecoratorPizzaria;

public class MassaFinaPizza implements Pizza {

    @Override
    public String getDescricao(){
        return "massa fina,";
    }

    @Override
    public double getPreco() {
        return 7.50;
    }

}
