import java.util.Scanner;
class triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 1st number: ");
        int x = sc.nextInt();
        System.out.print("Enter 2nd number: ");
        int y = sc.nextInt();
        System.out.print("Enter 3rd number: ");
        int z = sc.nextInt();
        if(x+y>z && y+z>x && z+x>y){
            System.out.println("These three numbers can be the sides of a triangle.");
        }
        else
            System.out.println("These three numbers can not be the sides of a triangle.");
    }
}
