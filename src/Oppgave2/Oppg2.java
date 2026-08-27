package Oppgave2;

import java.util.Arrays;
import java.util.List;

public class Oppg2 {

    static public void main() {
        Ansatt a1 = new Ansatt("Olaus","Bo",Kjonn.MANN,"Student",150000);
        Ansatt a2 = new Ansatt("Are","Thoresen",Kjonn.MANN,"Student",140000);
        Ansatt a3 = new Ansatt("Gunnar","Gustad",Kjonn.MANN,"Student",200000);
        Ansatt a4 = new Ansatt("Lisa","Gikktilskolen",Kjonn.KVINNE,"Laerer",450000);
        Ansatt a5 = new Ansatt("Mann","Herr",Kjonn.MANN,"Sjef",1000000);
        List<Ansatt> ansatte = Arrays.asList(a1,a2,a3,a4,a5);

        skrivUt(ansatte);

        //i
        System.out.println("Et fast kronetillegg på 10000kr:");
        lonnsoppgjor(ansatte,x -> x.getAarslonn() + 10000);
        skrivUt(ansatte);

        //ii
        System.out.println("Et fast prosenttillegg på 1%:");
        lonnsoppgjor(ansatte,x -> {
            double d = x.getAarslonn();
            d = d * 1.01;
            int svar = (int) d;
            return svar;
        });
        skrivUt(ansatte);

        //iii
        System.out.println("Et fast kronetillegg for med under 160000 lønn:");
        lonnsoppgjor(ansatte,x -> {
            if (x.getAarslonn() < 160000) {
                x.setAarslonn(x.getAarslonn()+50000);
            }
            return x.getAarslonn();
        });
        skrivUt(ansatte);

        //iv
        System.out.println("Et fast prosenttillegg hvis du er mann:");
        lonnsoppgjor(ansatte,x -> {
            int svar = x.getAarslonn();
            if (x.getKjonn() == Kjonn.MANN) {
               double d = x.getAarslonn();
               d = d * 1.1;
               svar = (int) d;
           }
            return svar;
        });
        skrivUt(ansatte);
        
    }

    private static void lonnsoppgjor(List<Ansatt> ansatte, Endring endringIListe) {
        for (Ansatt i : ansatte) {
            i.setAarslonn(endringIListe.endring(i));
        }
    }

    interface Endring {
        int endring(Ansatt ansatt);
    }

    private static void skrivUt(List<Ansatt> ansatte) {
        for (Ansatt i : ansatte) {
            System.out.println("Fornavn = " + i.getFornavn() + ", Etternavn = " + i.getEtternavn() +
                    ", Kjonn = " + i.getKjonn() + ", Stilling = " + i.getStilling()
                    + ", Aarslonn = " + i.getAarslonn());
        }
        System.out.println();
    }
}
