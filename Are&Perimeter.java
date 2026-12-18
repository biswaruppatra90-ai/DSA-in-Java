import java.util.Scanner;
class triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter length of the rectangle: ");
        int L = sc.nextInt();
        System.out.print("Enter breadth of the rectangle: ");
        int B = sc.nextInt();
        int Area = L*B;
        int Peri = 2*(L+B);
        if(Area>Peri)
            System.out.println("Area of the rectangle is greater than it's perimeter.");
        else
            System.out.println("Area of the rectangle is less than it's perimeter.");
    }
}
