class BankAccount {

    private String iban;
    private long balanceInCents;

    public BankAccount(String iban, long initialBalance) {
        if (iban == null || iban.trim().isEmpty()) // <- remplacement ici
            throw new IllegalArgumentException("IBAN invalide");
        if (initialBalance < 0)
            throw new IllegalArgumentException("Solde négatif interdit");

        this.iban = iban;
        this.balanceInCents = initialBalance;
    }

    public void deposit(long amount) {
        if (amount <= 0) throw new IllegalArgumentException("Montant invalide");
        balanceInCents += amount;
    }

    public void withdraw(long amount) {
        if (amount <= 0 || amount > balanceInCents)
            throw new IllegalArgumentException("Retrait impossible");
        balanceInCents -= amount;
    }

    public long getBalanceInCents() {
        return balanceInCents;
    }

    public String getFormattedBalance() {
        return String.format("%.2f EUR", balanceInCents / 100.0);
    }
}

class Main {
    public static void main(String[] args) {

        BankAccount acc = new BankAccount("MA123", 10000);
        acc.deposit(500);
        acc.withdraw(200);

        System.out.println(acc.getFormattedBalance());
    }
}
