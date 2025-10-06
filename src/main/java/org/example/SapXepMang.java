package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class SapXepMang{
    public static void main(String args[]){
        int[] numbers = {2,4,1,8,88,5,22};
        System.out.println("Mảng ban đầu: " + Arrays.toString(numbers)); // dùng Arrays.toString() để chuyển đổi mảng thành chuôi
        // sắp xếp mảng
        Arrays.sort(numbers);
        System.out.println("Mảng sau khi sắp xếp (tăng dần): " + Arrays.toString(numbers));

        // ví dụ sắp xếp chuỗi
        String[] names= {"Nguyễn Xuân Tài", "Nguyễn Anh Tuấn", "Lê Thị Hương", "Nguyễn Xuân Ngõ"};
        // sắp xếp mảng
        System.out.println("Mảng ban đầu: " + Arrays.toString(names));
        Arrays.sort(names);
        System.out.println("Mảng sau khi sắp xếp (tăng dần): " + Arrays.toString(names));
    }
}
