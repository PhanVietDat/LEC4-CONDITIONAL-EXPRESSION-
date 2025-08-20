package lec4_Exercise;
import java.util.Scanner;
public class ex1_EvenorOddChecker {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Nhap mot so nguyen: ");
            int number = scanner.nextInt();
            
            if (number % 2 == 0) {
                System.out.println(number + " la so chan.");
            } else {
                System.out.println(number + " la so le.");
            }
        }
    
}
}    
