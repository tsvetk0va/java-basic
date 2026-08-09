import java.util.ArrayList;
import java.util.List;

public class ProductPrices {

//Задача 3. Условия и математика
//Создай список List<Double> prices и добавь туда цены 5 товаров (любые числа с копейками, например 199.99). Создай переменную double budget.
//Программа должна:
//Посчитать общую сумму всех товаров
//Вывести, хватает ли бюджета
//Если хватает - вывести остаток
//Если не хватает - вывести, сколько не хватает


    public static void main(String[] args) {
        double budget = 3000.00;

        List<Double> prices = new ArrayList<>();
        prices.add(900.99);
        prices.add(666.66);
        prices.add(1500.00);
        prices.add(2999.00);
        prices.add(1400.50);

        double totalSum = 0;
        for (Double price : prices) {
            totalSum += price;
        }
        System.out.println("Общая сумма товаров: " + totalSum);

        if (budget >= totalSum) {
            System.out.println("Бюджета хватает! Остаток: " + (budget - totalSum) + " рублей.");
        } else {
            System.out.println("Бюджета не хватает. Не хватает: " + (totalSum - budget) + " рублей.");
        }

        /*Задача 4. Цикл с условием
Напиши программу, которая находит, сколько товаров из списка prices (из задачи 3) можно купить, не выходя за бюджет.
Товары "покупаются" по порядку: первый, второй, третий - пока хватает денег.
Программа должна вывести:
Куплено: 3 товара на сумму 849.97
Остаток бюджета: 150.03
Не куплено: 2 товара*/

        int productCount = 1;
        int productIndex = 0;
        double totalPrice = prices.get(productIndex);

        while (budget >= totalPrice && productIndex < prices.size()) {
            System.out.println("Куплено: " + productCount + " товар(а) на сумму " + totalPrice);
            System.out.println("Остаток бюджета: " + (budget - totalPrice));
            System.out.println("Не куплено: " + ((prices.size() - 1) - productIndex) + " товара");
            productCount++;
            productIndex++;
            totalPrice += prices.get(productIndex);
        }
    }
}
