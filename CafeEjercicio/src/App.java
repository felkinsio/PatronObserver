import Observer.Barista;
import Subjects.CooperativaCafeEsp;
import Subjects.InfoCafe;

public class App {
    public static void main(String[] args) throws Exception {
        InfoCafe infoCafe = new InfoCafe("geisha", "bourboun rosado", "colombia", 7.58, "aguilaroja", 100);
        CooperativaCafeEsp coperativa = new CooperativaCafeEsp(infoCafe);

        Barista barista1 = new Barista()


    }
}
