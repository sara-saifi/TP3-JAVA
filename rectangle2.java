class Rectangle {

    private double width;
    private double height;

    public double getWidth() { return width; }
    public double getHeight() { return height; }

    public void setWidth(double w) {
        if (w < 0) throw new IllegalArgumentException("Largeur négative");
        this.width = w;
    }

    public void setHeight(double h) {
        if (h < 0) throw new IllegalArgumentException("Hauteur négative");
        this.height = h;
    }

    public double area() {
        return width * height;
    }
}

class Main {
    public static void main(String[] args) {

        Rectangle r = new Rectangle();
        r.setWidth(4);
        r.setHeight(6);

        System.out.println("Aire = " + r.area());
    }
}
