package no.hvl.dat100.javel.oppgave4;

import no.hvl.dat100.oppgave3.Customer;
import no.hvl.dat100.oppgave3.PowerAgreementType;

public class CustomersMain {

    public static void main(String[] args) {



        System.out.println("==============");
        System.out.println("OPPGAVE 4");
        System.out.println("==============");
        System.out.println();

        // a) Test konstruktøren
        Customers kunderegister = new Customers(5);
        System.out.println("Kunderegister opprettet med plass til 5 kunder.");

        // b) Test countNonNull()
        System.out.println("Antall kunder ved oppstart: " + kunderegister.countNonNull());
        System.out.println();

        // Opprett kunder
        Customer c1 = new Customer("Hans Hansen", "hansehans@gmail.com", 112, PowerAgreementType.SPOTPRICE);
        Customer c2 = new Customer("Kari Olsen", "kari@gmail.com", 2, PowerAgreementType.NORGESPRICE);
        Customer c3 = new Customer("Ola Nordmann", "ola@gmail.com", 3, PowerAgreementType.POWERSUPPORT);

        // d) Test addCustomer()
        kunderegister.addCustomer(c1);
        kunderegister.addCustomer(c2);
        kunderegister.addCustomer(c3);

        System.out.println("Antall kunder etter innlegging: " + kunderegister.countNonNull());
        System.out.println();

        // c) Test getCustomer()
        System.out.println("Tester getCustomer():");
        Customer funnet = kunderegister.getCustomer(2);
        if (funnet != null) {
            System.out.println("Fant kunde:\n" + funnet.toString());
        } else {
            System.out.println("Fant ingen kunde med ID 2");
        }

        Customer ikkeFunnet = kunderegister.getCustomer(99);
        if (ikkeFunnet == null) {
            System.out.println("\nFant ingen kunde med ID 99");
        }
        System.out.println();

        // e) Test removeCustomer()
        System.out.println("Tester removeCustomer():");
        Customer fjernet = kunderegister.removeCustomer(112);
        if (fjernet != null) {
            System.out.println("Fjernet kunde:\n" + fjernet.toString());
        } else {
            System.out.println("Fant ingen kunde å fjerne med ID 112");
        }

        System.out.println("Antall kunder etter sletting: " + kunderegister.countNonNull());
        System.out.println();

        // f) Test getCustomers()
        System.out.println("Tester getCustomers():");
        Customer[] aktive = kunderegister.getCustomers();

        System.out.println("Aktive kunder i registeret:");
        for (Customer c : aktive) {
            System.out.println();
            System.out.println(c.toString());
        }

        System.out.println();
        System.out.println("==============");
        System.out.println("TEST FERDIG");
        System.out.println("==============");
    }

}