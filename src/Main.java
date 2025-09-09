import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input fra brugeren
        System.out.print("Indtast tid på dagen (dag, aften, nat): ");
        String time = input.nextLine();

        System.out.print("Indtast trafikmængde (høj/lav): ");
        String traffic = input.nextLine();

        System.out.print("Indtast områdets type (bolig, erhverv, blandet):");
        String areaType = input.nextLine();

        System.out.print("Er der en nødsituation? (ja/nej):");
        String nodsit = input.nextLine();

        // Bestem trafiklys
        String lysfarve;
        if (nodsit.equalsIgnoreCase("ja") || (time.equalsIgnoreCase("dag") && traffic.equalsIgnoreCase("lav"))) {
            lysfarve = "GRØNT - trafikken flyder frit!";
        } else if (time.equalsIgnoreCase("aften") || time.equalsIgnoreCase("nat") && traffic.equalsIgnoreCase("lav")) {
            lysfarve = "GULT - trafikken stopper/starter snart!";
        } else if (time.equalsIgnoreCase("nat") && traffic.equalsIgnoreCase("høj") || areaType.equalsIgnoreCase("bolig") && traffic.equalsIgnoreCase("høj"))   {
            lysfarve = "RØDT - trafikken er stoppet!";
        } else { // Hvis brugerens input ikke passer
            lysfarve = "UKENDT - ingen regel passer.";
        }

        // Bestem adgang
        String adgang;
        if (areaType.equalsIgnoreCase("erhverv") || (areaType.equalsIgnoreCase("blandet") && traffic.equalsIgnoreCase("lav"))) {
            adgang = "TILLADT - kørsel i området er tilladt";
        } else if (areaType.equalsIgnoreCase("bolig") && time.equalsIgnoreCase("nat")) {
            adgang = "FORBUDT - natlukning i boligområde.";
        } else {
            adgang = "FORBUDT - ingen adgang under disse forhold.";
        }

        // Udskriv resultat
        System.out.println("\uD83D\uDEA6 Trafiklysstatus: " + lysfarve);
        System.out.println("\uD83D\uDE97 Adgang: " + adgang);
        input.close();
    }
}