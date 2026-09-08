public class MathHelper {
    public static int sum(int a, int b){
        int result = a + b;
        System.out.println("Сумма чисел: " + result);
        return result;
    }


    public static int max(int a, int b) {
        int result;
        if (a > b) {
            result = a;
        } else {
            result = b;
        }
        System.out.println("Максимальное число: " + result);
        return result;
    }

    public static boolean isEven(int number) {
        boolean result = number % 2 == 0;
        System.out.println(result);
        return result;
    }

}
