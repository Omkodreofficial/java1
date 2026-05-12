import java.util.Scanner;

class Shape {
    void area() {

    }
}

class Circle extends Shape {

    double r;

    Circle(double r) {
        this.r = r;
    }

    void area() {
        System.out.println("Area = " + (3.14*r*r));
    }
}

class Rectangle extends Shape {

    double l,b;

    Rectangle(double l,double b) {
        this.l=l;
        this.b=b;
    }

    void area() {
        System.out.println("Area = " + (l*b));
    }
}

public class ShapeCalculator_5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("1.Circle 2.Rectangle");
        int choice = sc.nextInt();

        Shape s;

        if(choice==1) {

            System.out.print("Radius: ");
            double r=sc.nextDouble();

            s=new Circle(r);

        } else {

            System.out.print("Length Width: ");
            double l=sc.nextDouble();
            double b=sc.nextDouble();

            s=new Rectangle(l,b);
        }

        s.area();
    }
}