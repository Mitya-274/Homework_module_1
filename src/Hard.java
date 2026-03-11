import java.util.Scanner;

public class Hard {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       /* System.out.println("Введите три числа");
        int pervoe = scanner.nextInt();
        int vtoroe = scanner.nextInt();
        int trete = scanner.nextInt();
        int a1 = Math.min(pervoe , vtoroe);
        System.out.println("Минимальное число: " + Math.min(a1,trete));
        */

        //-------2-------------------------------------------------------
        System.out.println("Введите зарплату четверых работников");
        int perviy = scanner.nextInt();
        int vtoroy = scanner.nextInt();
        int tretiy = scanner.nextInt();
        int chetvertiy = scanner.nextInt();

        int minZp = Math.min(Math.min(perviy , vtoroy) , Math.min(tretiy , chetvertiy));
        int maxZp = Math.max(Math.max(perviy , vtoroy) , Math.max(tretiy , chetvertiy));
        int raznicha = maxZp - minZp;
        System.out.println("Разница между самой большой и маленькой зп: " + raznicha);

    }
}
