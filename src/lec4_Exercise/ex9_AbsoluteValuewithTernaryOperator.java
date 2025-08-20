package lec4_Exercise;
import java.util.Scanner;
public class ex9_AbsoluteValuewithTernaryOperator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so: ");
        double n = scanner.nextDouble();
        double abs = (n >= 0) ? n : -n;
        System.out.println("Gia tri tuyet doi = " + abs);
        scanner.close();
    }
    
}
