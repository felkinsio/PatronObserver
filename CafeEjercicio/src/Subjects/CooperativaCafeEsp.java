package Subjects;
import java.util.ArrayList;
import java.util.List;

import Observer.Observer;

public class CooperativaCafeEsp implements Subject{

    public  List<Observer> observers = new ArrayList<>();
    InfoCafe infoCafe;

    public CooperativaCafeEsp(InfoCafe infoCafe){
        this.infoCafe = infoCafe;
    }
    @Override
    public void notificarObserver() {

        for (Observer o : observers) {
        o.actualizarEstado(infoCafe);
        System.out.println("la altura del cultivo nuevo es: "+ infoCafe.alturaCultivo + 
                        "\nEl lugar de origen nuevo es: " + infoCafe.lugarDeOrigen + 
                        "\nEl nombre del productor nuevo es: "+ infoCafe.nombreProductor +
                        "\nLas nuevas notas son: " + infoCafe.notasCata + 
                        "\nEl stock disponible es: " + infoCafe.stockDispo +
                        "\nEl varietal es: "+ infoCafe.varietal);
        
    }

    }
   @Override
    public void quitarObserver(Observer observer) {
        observers.remove(observer);   
    }

    @Override
    public void agregarObserver(Observer observer) {
        observers.add(observer);
    }
    
}
