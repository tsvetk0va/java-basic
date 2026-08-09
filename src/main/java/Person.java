public class Person {

//Задача 1. Знакомство с классами и переменными
    String firstName;
    String lastName;
    int age;

    public void introduce() {
        System.out.println("Привет, меня зовут " + firstName + " " + lastName + ". Мне " + age + " лет.");
    }

    public static void main(String[] args) {
        Person person = new Person();
        person.firstName = "Nicolay";
        person.lastName = "Baskov";
        person.age = 25;

        person.introduce();

    }

}
