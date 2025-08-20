package lec4_Exercise;
import java.util.Scanner;
public class ex2_AgeGroupCategorization {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap tuoi: ");
        int age = scanner.nextInt();

        if (age < 0) {
            System.out.println("Tuoi khong hop le.");
        } else if (age <= 12) {
            System.out.println("Tre em");
        } else if (age <= 19) {
            System.out.println("Thanh thieu nien");
        } else if (age <= 59) {
            System.out.println("Nguoi truong thanh");
        } else {
            System.out.println("Nguoi cao tuoi");
        }
        scanner.close();
    }

    
}
