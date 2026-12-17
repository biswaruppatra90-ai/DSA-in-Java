import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter cost peice: ");
        int c = sc.nextInt();
        System.out.print("Enter selling price: ");
        int s = sc.nextInt();
        if(s>c){
            int p = s - c;
        System.out.println("Ammount of profit is "+p);
        }
        else if(c>s){
            int l = c - s;
        System.out.println("Ammount of loss is "+l);
        }
        else{
            System.out.print("No profit and No loss.");
        }
    }
}
