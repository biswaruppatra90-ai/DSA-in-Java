import java.util.Scanner;
class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
if(n>=1000 && n<=9999)
            System.out.println("Entered number is a four digit number.");
        else System.out.print("This is not a four digit number.");
    }
}
