package Oppgave1;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Oppg1a {

    public static void main() {
        List<String> listen = Arrays.asList("10", "1", "20", "110", "21", "12");

        Collections.sort(listen, (x, y) -> Integer.compare(Integer.parseInt(x), Integer.parseInt(y)));

        System.out.print(listen.toString());

    }


}
