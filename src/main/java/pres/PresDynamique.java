package pres;

import Metier.Gestion;
import dao.ICalcul;

public class PresDynamique {
    public static void main(String[] args) throws Exception {
        Class c1 = Class.forName("dao.CalculV2");
        ICalcul cal = (ICalcul) c1.getDeclaredConstructor().newInstance();

        Class c2 = Class.forName("Metier.Gestion");
        Gestion gestion = (Gestion) c2.getDeclaredConstructor().newInstance();

        gestion.setCalcul(cal);
        System.out.println("Résultat: " + gestion.calcul());
    }
}