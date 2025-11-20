final class Email {

    private final String value;

    public Email(String value) {
        if (value == null || !value.contains("@"))
            throw new IllegalArgumentException("Email invalide");
        this.value = value;
    }

    public String getValue() { return value; }

    @Override
    public String toString() {
        return value;
    }
}

class Main {
    public static void main(String[] args) {

        Email e = new Email("test@mail.com");
        System.out.println(e);
    }
}
