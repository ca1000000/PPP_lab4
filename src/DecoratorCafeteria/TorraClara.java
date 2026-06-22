package DecoratorCafeteria;

public class TorraClara extends CafeDecorator{

    public TorraClara(Cafe cafe){
        super(cafe);
    }

    public String getDescricao(){
        return super.getDescricao() + " torra clara";
    }

}