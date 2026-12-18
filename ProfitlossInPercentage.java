import java.util.Scanner;
class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter cost peice: ");
        int c = sc.nextInt();
        System.out.print("Enter selling price: ");
        int s = sc.nextInt();
        if(s>c){
            int p = ((s - c)*100)/c;
        System.out.println(p+"% profit.");
        }
        else if(c>s){
            int l = ((c - s)*100)/c;
        System.out.println(l+"% loss.");
        }
        else{
            System.out.print("No profit and No loss.");
        }
    }
}
