import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 3 numbers:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        System.out.println("Greatest is:");
        System.out.println((a>=b) ? ((a>=c) ? a : c) : ((b>=c) ? b : c));
    }
}
