package FachadaCinema;

public class CinemaFach {

    Pipoqueira pip = new Pipoqueira();
    Luzes luz = new Luzes();
    Telao telao = new Telao();
    Projetor proj = new Projetor();
    Amplificador amp = new Amplificador();
    PlayerStreaming player = new PlayerStreaming();
    Filme filme = new Filme();

    public void ritualDeDomingo(){
        pip.ligaPipoqueira();
        pip.fazPipoca();
        luz.desligaLuzes();
        telao.abaixaTelao();
        proj.ligaProjetor();
        amp.liga();
        amp.volume(12);
        player.ligaPlayer();
        filme.setNomeFilme("Matrix [1999]");
        player.playFilme(filme);
    }

    public void fimFilme(){
        pip.desligaPipoqueira();
        luz.ligaLuz();
        telao.sobeTelao();
        proj.desligaProjetor();
        player.desligaPlayer();
        amp.desliga();
    }
}
