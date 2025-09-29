import java.util.Scanner;
public class Task22 {
    public static int sum(int a, int b) {
        return a + b;
    }
    public static int sum(int a, int b, int c) {
        return a + b + c;
    }
    public static int sum(int a, int b, int c, int d) {
        return a + b + c + d;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Введите 2 числа: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        System.out.println("Сумма = " + sum(a, b));

        System.out.print("Введите 3 числа: ");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();
        System.out.println("Сумма = " + sum(x, y, z));

        System.out.print("Введите 4 числа: ");
        int p = sc.nextInt();
        int q = sc.nextInt();
        int r = sc.nextInt();
        int t = sc.nextInt();
        System.out.println("Сумма = " + sum(p, q, r, t));
    }
}
