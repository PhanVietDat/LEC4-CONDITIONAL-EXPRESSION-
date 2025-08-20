package lec4_Exercise;
import java.util.Scanner;
public class ex5_DayoftheWeek {
     public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Nhap so (1-7): ");
        int d = scanner.nextInt();
        String day;
        switch (d) {
            case 1 -> day = "Chu Nhat";
            case 2 -> day = "Thu Hai";
            case 3 -> day = "Thu Ba";
            case 4 -> day = "Thu Tu";
            case 5 -> day = "Thu Nam";
            case 6 -> day = "Thu Sau";
            case 7 -> day = "Thu Bay";
            default -> day = "So khong hop le";
        }
        System.out.println(day);
    }
    
}
