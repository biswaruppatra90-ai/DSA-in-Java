import java.util.Scanner;
class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = sc.nextInt();
        
        if(n%5==0){
            if(n%3==0){   
        System.out.println(n+" is divisible by both 5 & 3.");
            }
            else System.out.println(n+" is only divisible by 5 between 5 & 3.");
        }
        else if(n%3==0){   
        System.out.println(n+" is only divisible by 3 between 5 & 3.");
        }
        else{
            System.out.print(n+" is not divisible by 5 or 3.");
        }
    }
}
