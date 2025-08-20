package lec4_Exercise;
import java.util.Scanner;
public class ex3_LeapYearChecker {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap nam: ");
        int year = scanner.nextInt();

        boolean isLeap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        if (isLeap) {
            System.out.println(year + " la nam nhuan.");
        } else {
            System.out.println(year + " khong phai nam nhuan.");
        }
    }
    
}
