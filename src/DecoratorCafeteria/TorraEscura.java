package DecoratorCafeteria;

public class TorraEscura extends CafeDecorator{

    public TorraEscura(Cafe cafe){
        super(cafe);
    }

    public String getDescricao(){
        return super.getDescricao() + " grão de torra escura, ";
    }

}
