package kivetelek;

import java.io.IOException;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Kivetelek {

    public static void main(String[] args) {
        //kotelezoKivetel();
        //tulcsordulas();
        //nemEllenorzott();
        ellenorzott();

    }

    private static void kotelezoKivetel() {
        FileIO f = new FileIO();
        try {
            f.fajlMuvelet();
        } catch (IOException ex) {
            System.err.println(" hiba-->" + ex.getMessage());
            System.out.println("Hiba üzenet: (Exception objektum)");
            ex.printStackTrace();
        }
    }

    private static void tulcsordulas() {
        long eredmeny = Integer.MAX_VALUE + 1L;
    }

    private static void nemEllenorzott() {
        /*ezeket nem köteletzo try cathchbe rakni*/
        Muvelet m = new Muvelet();
        try {
            m.osztasNemEllenorzottKivetellel(3, 2);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private static void ellenorzott() {
        /*ezeket Kteletzo try cathchbe rakni*/
        try {
            Muvelet m = new Muvelet();
            m.osztasEllenorzottKivetellel(3, 0);
        } catch (Exception ex) {
            System.err.println("HIBA");
            System.out.println("");
        }

    }

    private static void sajatEllenerozott() {
        Muvelet m = new Muvelet();
        try {
            m.osztasEllenorzottKivetellel(3, 0)
        } catch (sajatEllenorzottException ex) {
            System.err.println("HIBA");
            System.out.println(ex.getMessage());
        }
    }
    catch (Exception ex) {
        System.err.println(" általános HIBA");
    }
}
}
