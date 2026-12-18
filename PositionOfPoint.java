import java.util.Scanner;
class triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter X-coordinate of the point: ");
        int x = sc.nextInt();
        System.out.print("Enter Y-coordinate of the point: ");
        int y = sc.nextInt();
        if(x>0){
            if(y>0)
                System.out.println("point at 1st quadrant.");
            else if(y<0)
                System.out.println("point at 4th quadrant.");
            else if(y==0)
                System.out.println("point at X-axis.");
        }
        else if(x<0){
            if(y>0)
                System.out.println("point at 2nd quadrant.");
            else if(y<0)
                System.out.println("point at 3rd quadrant.");
            else if(y==0)
                System.out.println("point at X-axis.");
        }
        else if(x==0){
            if(y==0)
                System.out.println("point at origin.");
            else if(y>0 || y<0)
                System.out.println("point at Y-axis.");
        }
    }
}
