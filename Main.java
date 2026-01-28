import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Address[] addresses = {
                new Address("Канада", "Торонто"),
                new Address("Франция", "Париж"),
                new Address("Канада", "Калгари"),
                new Address("Канада", "Монреаль"),
                new Address("Россия", "Москва"),
                new Address("Россия", "Казань")
        };

        Integer[] prices = {1200, 2000, 1910, 500, 1100, 1750};

        Map<String, Integer> countries = new HashMap<>();
        Map<Address, Integer> costPerAddress = new HashMap<>();


        String country, city, input;
        int weight, totalAll = 0, total;
        int counter;
        int i = 0;

        for (Address adr : addresses) {
            costPerAddress.put(adr, prices[i++]);
        }

        while (true) {
            System.out.println("Заполнение нового заказа или введите end, если хотите завершить программу.");
            System.out.print("Введите страну:");
            input = scanner.nextLine();

            if ("end".equals(input)) {

                for (Map.Entry<String, Integer> cntr : countries.entrySet()) {
                    System.out.println(cntr.getKey() + " = " + cntr.getValue());
                }
                break;
            }

            country = input;

            System.out.print("Введите город: ");
            input = scanner.nextLine();

            city = input;

            Address inpAddress = new Address(country, city);

            System.out.print("Введите вес (кг): ");
            input = scanner.nextLine();
            weight = Integer.parseInt(input);


            if (costPerAddress.containsKey(inpAddress)) {

                if (countries.containsKey(country)) {
                    counter = countries.get(country) + 1;
                    countries.replace(country, counter);
                } else {
                    countries.put(country, 1);
                }

                total = weight * costPerAddress.get(inpAddress);
                totalAll += total;
                System.out.printf("Стоимость доставки составит: %d\nОбщая стоимость всех доставок:%d\n", total, totalAll);

            } else {
                System.out.println("Нет адреса доставки!");
            }
        }
    }
}
