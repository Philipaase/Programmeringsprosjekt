package no.hvl.dat100.oppgave2;

public class MonthlyPower {

    // a) print power usage for a month
    public static void print_PowerUsage(double[][] usage) {

    for(int i = 0; i < usage.length; i++) {
        System.out.println();
        System.out.println("dag " + (i + 1) + ": ");
        for(int j = 0; j < usage[j].length;j++) {
            System.out.print(usage[i][j] + "kwh ");
        }
        System.out.println();
    }
    }

    // b) print power prices for a month
    public static void print_PowerPrices(double[][] prices) {

    for(int i = 0; i < prices.length; i++) {
        System.out.println();
        System.out.println("Dag " + (i+1) + ": ");
        for(int j = 0; j < prices[i].length; j++) {
            System.out.print(prices[i][j] + "NOK ");
        }
        System.out.println();
    }
    }

    // c) compute total power usage for a month
    public static double computePowerUsage(double[][] usage) {
        double sum = 0;

        for(int i = 0; i < usage.length; i++) {
            for(int j = 0; j < usage[i].length; j++) {
                sum += usage[i][j];
            }
        }
        return sum;
    }

    // d) determine whether a given threshold in powerusage for the month has been exceeded
    public static boolean exceedThreshold(double[][] powerusage, double threshold) {

        boolean exceeded = false;
        double usage = 0;
        int i = 0;

        while(i < powerusage.length && !exceeded){
            int j = 0;

            while(j < powerusage[i].length && !exceeded){
                usage += powerusage[i][j];

                if(usage > threshold){
                    exceeded = true;
                }
            j++;
            }
        i++;
        }
        return exceeded;
    }

    // e) compute spot price
    public static double computeSpotPrice(double[][] usage, double[][] prices) {

        double price = 0;

        for(int i = 0; i < usage.length; i++){
            for(int j = 0; j < usage[i].length; j++){
                price += usage[i][j] * prices[i][j];
            }
        }return price;
    }



    // f) power support for the month
    public static double computePowerSupport(double[][] usage, double[][] prices) {
        final double THRESHOLD = 0.9375;
        final double PERCENTAGE = 0.9;
        double support = 0;
        int i = 0;

        while(i < usage.length) {
            int j = 0;
            while(j < usage[i].length) {
                if(prices[i][j] > THRESHOLD) {
                    double diff = prices[i][j] - THRESHOLD;
                    support += diff * PERCENTAGE * usage[i][j];
                }j++;
            } i++;
        }return support;
    }

    // g) Norgesprice for the month
    public static double computeNorgesPrice(double[][] usage) {

        double price = 0;
        double NorgesPris = 0.5;

        for(int i = 0; i < usage.length; i++) {
            for (int j = 0; j < usage[i].length; j++) {
                price += usage[i][j] * NorgesPris;
            }
        }return price;
    }

}
