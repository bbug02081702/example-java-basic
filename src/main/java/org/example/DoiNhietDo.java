package org.example;

import java.util.Scanner;

public class DoiNhietDo {
    public static void main(String[] args) {
        System.out.println("CHƯƠNG TRÌNH ĐỔI NHIỆT ĐỘ TỪ CELSIUS SANG FAHRENHEIT");
        // CÔNG THỨC: F = C * 9/5 + 32
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập nhiệt độ theo Celsius: ");
        double celsius = sc.nextDouble();
        double fahrenheit = (celsius * 1.8) + 32;
        System.out.println("Nhiệt độ " + celsius + " độ Celsius tương đương " + fahrenheit + " độ Fahrenheit.");
        sc.close();
    }
}
