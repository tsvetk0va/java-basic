public class Main {

    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        bankAccount.setOwnerName("Nikki Jordan");
        bankAccount.setBalance(-500);

        System.out.println("Итоговый баланс: " + bankAccount.getBalance() + ".");

        Person person1 = new Person("Ivan", "Bulgakov", 27);
        Person person2 = new Person("Anna", "Chapman", 32);
        Person person3 = new Person("Paul", "Van-Duke", 40);

        person1.introduce();
        person2.introduce();
        person3.introduce();


        MathHelper.sum(54, 99);
        MathHelper.max(1024, -2014);
        MathHelper.isEven(29);

        Visitor visitor1 = new Visitor();
        System.out.println("После создания 1-го посетителя: " + Visitor.getTotalVisitors());

        Visitor visitor2 = new Visitor();
        System.out.println("После создания 2-го посетителя: " + Visitor.getTotalVisitors());

        Visitor visitor3 = new Visitor();
        System.out.println("После создания 3-го посетителя: " + Visitor.getTotalVisitors());

        Visitor visitor4 = new Visitor();
        System.out.println("После создания 4-го посетителя: " + Visitor.getTotalVisitors());

        Visitor visitor5 = new Visitor();
        System.out.println("После создания 5-го посетителя: " + Visitor.getTotalVisitors());

        // Почему значение одинаковое при вызове через любой объект?
        // Потому что переменная totalVisitors объявлена как static -
        // она принадлежит классу, а не конкретному объекту.
        // Все объекты класса Visitor используют одну и ту же переменную,
        // поэтому getTotalVisitors() вернет одно и то же значение,
        // независимо от того, через какой объект мы его вызываем.


        Product product1 = new Product("milk", 119.99);
        Product product2 = new Product("water", 80.00);
        Product product3 = new Product("apple", 89.5);
        Product product4 = new Product("bread", 119.99);

        Cart cart = new Cart();
        cart.addProduct(product1, 3);
        cart.addProduct(product3, 1);
        cart.addProduct(product4, 2);

        System.out.println("Товаров всего: " + cart.getProductCount());
        System.out.println("Общая сумма товаров в корзине: " + cart.getTotalPrice());



    }
}
