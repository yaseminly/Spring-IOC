package pres;
import dao.CalculV1;
import Metier.Gestion;

public class PresStatique {
    public static void main(String[] args) {

            Gestion gestion = new Gestion();
            CalculV1 cal = new CalculV1();

            gestion.setCalcul(cal);
            System.out.println("Résultat: " + gestion.calcul());
        }
}
