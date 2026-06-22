package FachadaCinema;

public class PlayerStreaming {

    public void ligaPlayer(){
        System.out.println("Acessando o streaming...");
    }

    public void playFilme(Filme f){
        System.out.println("Play no filme: " + f.getNomeFilme());
    }

    public void desligaPlayer(){
        System.out.println("Encerrando o streaming...");
    }
}
