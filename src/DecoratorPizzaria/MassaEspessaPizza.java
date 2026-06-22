package DecoratorPizzaria;

public class MassaEspessaPizza implements Pizza {

    @Override
    public String getDescricao(){
        return "massa espessa,";
    }

    @Override
    public double getPreco() {
        return 10.0;
    }

}
