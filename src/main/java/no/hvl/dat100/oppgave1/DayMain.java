package no.hvl.dat100.oppgave1;

public class DayMain {

    public static void main(String[] args) {

        // test av data
        double[] powerusage_day = DayPowerData.powerusage_day;
        double[] powerprices_day = DayPowerData.powerprices_day;

        System.out.println("==============");
        System.out.println("OPPGAVE 1");
        System.out.println("==============");
        System.out.println();

        System.out.println("Oppgave a) ");
        System.out.println("Strømpriser for døgnet: ");
        DailyPower.printPowerPrices(powerprices_day);

        System.out.println();
        System.out.println("Oppgave b) ");
        System.out.println("Strømforbruk i kwh: ");
        DailyPower.printPowerUsage(powerusage_day);


        System.out.println();
        System.out.println("Oppgave c) ");
        System.out.println("Totalt strømforbruk i kwh: ");
        double totalUsage = DailyPower.computePowerUsage(powerusage_day);
        System.out.printf("%.2f kw%n", totalUsage);


        System.out.println();
        System.out.println("Oppgave d) ");
        System.out.println("Totalt strømforbruk i NOK: ");
        double totalPrice = DailyPower.computeSpotPrice(powerusage_day, powerprices_day);
        System.out.printf("%.2f NOK", totalPrice);


        /*
        System.out.println();
        System.out.println();
        System.out.println("Oppgave e) ");
        System.out.println("Total strømstøtte: ");
        double testSupport = DailyPower.getSupport(1.0, 1.5);
        System.out.printf("Støtte ved 1kwh forbruk, og 1.5 NOK strømpris = %.4f NOK%n", testSupport);
        */


        System.out.println();
        System.out.println();
        System.out.println("Oppgave f) ");
        System.out.println("Total strømstøtte: ");
        double totalStromstotte = DailyPower.computePowerSupport(powerusage_day, powerprices_day);
        System.out.printf("%.4f NOK%n", totalStromstotte);



        System.out.println();
        System.out.println("Oppgave g) ");
        System.out.println("Total strømrpis med Norgespris: ");
        double totalNorge = DailyPower.computeNorgesPrice(powerusage_day);
        System.out.printf("%.4f NOK%n", totalNorge);




        System.out.println();
        System.out.println("Oppgave h) ");
        System.out.println("Høyeste strømforbruk over en time: ");
        double totalMax = DailyPower.findPeakUsage(powerusage_day);
        System.out.printf("%.2f kw%n", totalMax);


        System.out.println();
        System.out.println("Oppgave i) ");
        System.out.println("Gjennomsnittlig strømforbruk per time: ");
        double averageUsage = DailyPower.findAvgPower(powerusage_day);
        System.out.printf("%.2f kw%n", averageUsage);



    /*
         Write code that tests the methods you implement in the DailyPower class
         Remember to teste the methods as you implement them
         Remember to also to check that you get the expected results
         */

    }
}