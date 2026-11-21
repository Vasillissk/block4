package block4;

import java.util.Scanner;

class InvalidINNException extends RuntimeException {
    public InvalidINNException(String message) {
        super(message);
    }
}

class Client {
    String fullName;
    String inn;

    public Client(String fullName, String inn) {
        this.fullName = fullName;
        this.inn = inn;
    }

    public void validate() {
        if (inn == null || !inn.matches("\\d{12}")) {
            throw new InvalidINNException("Недействительный ИНН для клиента: " + fullName);
        }
        System.out.println("Заказ успешно оформлен для " + fullName);
    }
}

public class lab19_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите ФИО: ");
        String name = sc.nextLine();
        System.out.print("Введите ИНН (12 цифр): ");
        String inn = sc.nextLine();

        try {
            Client client = new Client(name, inn);
            client.validate();
        } catch (InvalidINNException e) {
            System.out.println(e.getMessage());
        }
    }
}
