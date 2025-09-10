package Subjects;

public class InfoCafe {
    
    public String varietal;
    public String notasCata;
    public String lugarDeOrigen;
    public Double alturaCultivo;
    public String nombreProductor;
    public int stockDispo;

    public InfoCafe(String varietal,String notasCata,String lugarDeOrigen, Double alturaCultivo, String nombreProductor, int stockDispo){
        this.varietal = varietal;
        this.alturaCultivo = alturaCultivo;
        this.lugarDeOrigen = lugarDeOrigen;
        this.nombreProductor = nombreProductor;
        this.stockDispo = stockDispo;
        this.notasCata = notasCata;
    }
    
}
