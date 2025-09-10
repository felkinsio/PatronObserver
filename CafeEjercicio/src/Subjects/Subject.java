package Subjects;
import Observer.Observer;

public interface Subject {

    public void notificarObserver();
    public void quitarObserver(Observer observer);
    public void agregarObserver(Observer observer);
} 

