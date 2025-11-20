class Temperature {

    private double value;

    public Temperature(double value) {
        setValue(value);
    }

    public double getValue() { 
        return value; 
    }

    public void setValue(double value) {
        if (value < -273.15)
            throw new IllegalArgumentException("Sous le zéro absolu");
        this.value = value;
    }
}

class Main {
    public static void main(String[] args) {

        Temperature t1 = new Temperature(20);
        System.out.println("Temp t1: " + t1.getValue());

        try {
            Temperature t2 = new Temperature(-300);
            System.out.println("Temp t2: " + t2.getValue());
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        try {
            Temperature t3 = new Temperature(-100);
            t3.setValue(-500);
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur lors de la modification : " + e.getMessage());
        }
    }
}
