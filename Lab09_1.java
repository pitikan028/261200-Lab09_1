package oop.ocp;

public class Lab09_1 {
    public static void main(String[] args) {
        AreaCalculator calculator = new AreaCalculator();

        Shape rect = new Rectangle(5, 10);
        Shape circle = new Circle(7);
        Shape ellipse = new Ellipse(4, 2);

        System.out.println("Rectangle area: " + calculator.calculateArea(rect));
        System.out.println("Circle area: " + calculator.calculateArea(circle));
        System.out.println("Ellipse area: " + calculator.calculateArea(ellipse));

        Shape triangle = new Shape() {
            private double base = 6;
            private double height = 4;

            @Override
            public double calculateArea() {
                return 0.5 * base * height;
            }
        };

        System.out.println("Triangle area: " + calculator.calculateArea(triangle));
    }
}
