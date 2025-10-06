package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
//        IO.println(String.format("Hello and welcome!"));
//
//        for (int i = 1; i <= 5; i++) {
//            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
//            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
//            IO.println("i = " + i);
//        }
        System.out.println("----CHƯƠNG TRÌNH TÍNH TÊN TUỔI----");
        Scanner sc = new Scanner(System.in); // Tạo 1 đối tượng Scanner
        System.out.println("Nhập tên của bạn: ");
        String name = sc.nextLine(); // Đọc 1 dòng văn bản
        System.out.println("Nhập tuổi của bạn: ");
        int age = sc.nextInt(); // Đọc 1 số nguyên
        System.out.println("Tên của bạn là:" + name );
        System.out.println("Tổi của bạn là:" + age );
        sc.close(); // Đóng Scanner khi không còn sử dụng
//      Các phương thức phổ biến: nextInt(), nextDouble(), nextBoolean(), next(), nextLine().
    }
}
