import java.util.*;

class User {
    String username;
    String password;
    double balance;
    List<String> history = new ArrayList<>();

    User(String username, String password) {
        this.username = username;
        this.password = password;
        this.balance = 0.0;
        history.add("Utworzono konto");
    }

    void deposit(double amount) {
        balance += amount;
        history.add("Wpłata: +" + amount + " zł | Saldo: " + balance + " zł");
    }

    boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) return false;
        balance -= amount;
        history.add("Wypłata: -" + amount + " zł | Saldo: " + balance + " zł");
        return true;
    }
}

public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Map<String, User> users = new HashMap<>();

    public static void main(String[] args) {
        users.put("admin", new User("admin", "1234"));

        while (true) { // pętla rob dopóki prawda
            System.out.println("=== SYSTEM BANKOWY ===");
            System.out.println("1. Zaloguj się");
            System.out.println("2. Zarejestruj konto");
            System.out.println("0. Wyjście");
            System.out.print("Wybór: ");
            int choice = scanner.nextInt(); // pobieranie znaku
            scanner.nextLine();

            switch (choice) { //funckja switcha
                case 1 -> login();
                case 2 -> register();
                case 0 -> System.exit(0);
                default -> System.out.println("Nieprawidłowy wybór");
            }
        }
    }

    static void login() {
        System.out.print("Login: ");
        String username = scanner.nextLine();
        System.out.print("Hasło: ");
        String password = scanner.nextLine();

        User user = users.get(username);
        if (user != null && user.password.equals(password)) {
            userMenu(user);
        } else {
            System.out.println("Błędne dane logowania");
        }
    }

    static void register() {
        System.out.print("Nowy login: ");
        String username = scanner.nextLine();
        if (users.containsKey(username)) {
            System.out.println("Użytkownik już istnieje");
            return;
        }
        System.out.print("Hasło: ");
        String password = scanner.nextLine();
        users.put(username, new User(username, password));
        System.out.println("Konto utworzone");
    }

    static void userMenu(User user) {
        while (true) {
            System.out.println("\n=== KONTO: " + user.username + " ===");
            System.out.println("Saldo: " + user.balance + " zł");
            System.out.println("[1] Wpłata");
            System.out.println("[2] Wypłata");
            System.out.println("[3] Historia konta");
            System.out.println("[0]. Wyloguj");
            System.out.print("Wybór: ");
            int choice = scanner.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Kwota wpłaty: ");
                    double amount = scanner.nextDouble();
                    if (amount > 0) user.deposit(amount);
                    else System.out.println("Nieprawidłowa kwota");
                }
                case 2 -> {
                    System.out.print("Kwota wypłaty: ");
                    double amount = scanner.nextDouble();
                    if (!user.withdraw(amount))
                        System.out.println("Brak środków lub błędna kwota");
                }
                case 3 -> {
                    System.out.println("--- HISTORIA ---");
                    user.history.forEach(System.out::println);
                }
                case 0 -> {
                    return;
                }
                default -> System.out.println("Nieprawidłowy wybór");
            }
        }
    }
}
