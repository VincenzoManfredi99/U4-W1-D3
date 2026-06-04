package Esercizio1;

public class Main {
    public static void main(String[] args) {

        Rettangolo StampaRettangolo = new Rettangolo();

        StampaRettangolo.b = 5.0;
        StampaRettangolo.h = 3.0;

        StampaRettangolo.printInfo();

        Rettangolo SecondoRettangolo = new Rettangolo();

        SecondoRettangolo.b = 2.0;
        SecondoRettangolo.h = 3.0;

        SecondoRettangolo.printInfo();

        stampaSommaRettangoli(StampaRettangolo, SecondoRettangolo);
    }


    public static void stampaSommaRettangoli(Rettangolo r1, Rettangolo r2) {
        double sommaAree = r1.getArea() + r2.getArea();
        double sommaPerimetri = r1.getPerimeter() + r2.getPerimeter();

        System.out.println("La somma dei perimetri è: " + sommaPerimetri);
        System.out.println("LA somma delle aree è :" + sommaAree);
    }
}
