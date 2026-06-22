package FachadaCarro;

public class CarroFach {

    Motor motor = new Motor();
    Porta porta = new Porta();
    Radio radio = new Radio();
    Farol farol = new Farol();
    CintoSeguranca cinto = new CintoSeguranca();

    public void dirige(){
        porta.abrePorta();
        porta.fechaPorta();
        motor.partidaMotor();
        farol.ligaFarois();
        cinto.poeCinto();
        radio.ligaRadio();
        radio.sintonizaEstacao("CAFÉ COM BIT FM");
    }

    public void fimDirecao(){
        farol.desligaFarois();
        radio.desligaRadio();
        cinto.tiraCinto();
        motor.desligaMotor();
        porta.abrePorta();
        porta.fechaPorta();
    }

}
