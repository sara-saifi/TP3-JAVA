class Rectangle {
    double width;
    double height;
}

class Main {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle();

        r1.width = 5;
        r1.height = 3;

        r2.width = 10;
        r2.height = 2.5;

        System.out.println("Aire r1 = " + (r1.width * r1.height));
        System.out.println("Aire r2 = " + (r2.width * r2.height));
    }
}
