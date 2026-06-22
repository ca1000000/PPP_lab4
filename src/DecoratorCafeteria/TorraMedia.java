package DecoratorCafeteria;

public class TorraMedia extends CafeDecorator{

    public TorraMedia(Cafe cafe){
        super(cafe);
    }

    public String getDescricao(){
        return super.getDescricao() + " grão de torra média,";
    }

}

