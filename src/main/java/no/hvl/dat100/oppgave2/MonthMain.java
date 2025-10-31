package no.hvl.dat100.oppgave2;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MonthMain {
    public static void main(String[] args) {

        // test data
        double[][] power_prices_month = MonthPowerData.powerprices_month;

        double[][] power_usage_month = MonthPowerData.powerusage_month;

        System.out.println("==============");
        System.out.println("OPPGAVE 2");
        System.out.println("==============");
        System.out.println();


        System.out.println();
        System.out.print("Forbruket i kwh var: ");
        MonthlyPower.print_PowerUsage(power_usage_month);



        System.out.println();
        System.out.println();
        System.out.print("Forbruket i NOK var: ");
        MonthlyPower.print_PowerPrices(power_prices_month);


        //Testing av antall dager og timer
        System.out.println();
        System.out.println();
        System.out.println("Test av dager og timer: ");
        int days = MonthPowerData.powerusage_month.length;
        int hours = MonthPowerData.powerusage_month[0].length;
        System.out.println("Antall dager: " + days + ", timer per dag: " + hours);




        System.out.println();
        System.out.println();
        System.out.println("Totalt strømforbruk var: ");
        double totaltForbruk = MonthlyPower.computePowerUsage(MonthPowerData.powerusage_month);
        System.out.printf("%.2f kWh%n", totaltForbruk);


        System.out.println();
        System.out.println();
        System.out.println("Dersom det er en hytte, er øvre grense på 1000kwh. Overstiger forbruket grensen: ");
        boolean overskredetGrense1 = MonthlyPower.exceedThreshold(MonthPowerData.powerusage_month, 1000);
        System.out.println(overskredetGrense1);




        System.out.println();
        System.out.println();
        System.out.println("Dersom det er en primærbolig, er øvre grense grense på 5000kwh. Overstiger forbruket grensen: ");
        boolean overskredetGrense2 = MonthlyPower.exceedThreshold(MonthPowerData.powerusage_month, 5000);
        System.out.println(overskredetGrense2);



        System.out.println();
        System.out.println();
        System.out.println("Prisen for en mnd med strøm til spotpris er: ");
        double totalPris = MonthlyPower.computeSpotPrice(MonthPowerData.powerusage_month, MonthPowerData.powerprices_month);
        System.out.printf("%.2f NOK%n", totalPris);




        System.out.println();
        System.out.println();
        System.out.println("Strømstøtte for en mnd: ");
        double totalStotte = MonthlyPower.computePowerSupport(MonthPowerData.powerusage_month, MonthPowerData.powerprices_month);
        System.out.printf("%.2f NOK%n", totalStotte);



        System.out.println();
        System.out.println();
        System.out.println("Strømregning med Norgespris for en mnd: ");
        double totalNorgespris = MonthlyPower.computeNorgesPrice(MonthPowerData.powerusage_month);
        System.out.printf("%.2f NOK%n", totalNorgespris);



        System.out.println();



        /*


         Write code that tests the methods you implement in the MonthlyPower class
         Remember to teste the methods as you implement them
         Remember to also to check that you get the expected results
         */

    }
}