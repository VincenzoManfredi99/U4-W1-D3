package Esercizio1;

public class Rettangolo {

    public double h;
    public double b;

    public double getPerimeter() {
        return (h * 2) + (b * 2);
    }

    public double getArea() {
        return b * h;
    }

    public void printInfo() {
        System.out.println("Area:" + getArea());
        System.out.println("Perimetro:" + getPerimeter());
    }
}
