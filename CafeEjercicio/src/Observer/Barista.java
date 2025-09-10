package Observer;

import Subjects.InfoCafe;

public class Barista implements Observer{

    public String nombre;
    public int identificacion;
    InfoCafe infoCafe;

    public Barista(String){

    }

    @Override
    public void actualizarEstado(InfoCafe infoCafe) {
        this.infoCafe = infoCafe;

    }
}