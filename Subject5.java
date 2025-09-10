import java.util.*;

public class Subject5 {
    int S1, S2, S3, S4, S5;
    int avg;

    Subject5(int a, int b, int c, int d, int e) {
        S1 = a;
        S2 = b;
        S3 = c;
        S4 = d;
        S5 = e;
        avg = (a + b + c + d + e) / 5;
    }


    void display() {
        System.out.println("Avg is " + avg);
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 1st sub marks");
        int s1 = sc.nextInt();
        System.out.println("Enter 2nd sub marks");
        int s2 = sc.nextInt();
        System.out.println("Enter 3rd sub marks");
        int s3 = sc.nextInt();
        System.out.println("Enter 4th sub marks");
        int s4 = sc.nextInt();
        System.out.println("Enter 5th sub marks");
        int s5 = sc.nextInt();

       
        Subject5 c = new Subject5(s1, s2, s3, s4, s5);
        c.display();
    }
}
