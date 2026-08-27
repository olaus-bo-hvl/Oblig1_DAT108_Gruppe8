package Oppgave1;

import java.util.Comparator;

public class Oppg1b {

    public static int beregn(int a, int b, Regning c) {
        return c.regning(a,b);
    }

    public static void main() {
        Regning addere = (a, b) -> a+b;
        Regning storstAv = (a,b) -> Math.max(a,b);
        Regning differansen = (a,b) -> Math.abs(a-b);

        System.out.println("Adderer 12 og 13: " + beregn(12, 13, addere));
        System.out.println("Størst av -5 og 3: " + beregn(-5, 3, storstAv));
        System.out.println("Absoluttverdien til differansen mellom 54 og 45: " + beregn(54,45,differansen));
    }


}

interface Regning {
    int regning(int a, int b);
}
