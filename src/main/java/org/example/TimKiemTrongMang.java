package org.example;

import java.util.Scanner;

public class TimKiemTrongMang {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Tim Kiem Trong Mang");
        int[] numbers = {1,2,15,8,6,4,3,9,22,8,56,90};
        System.out.print("Nhập số cần tìm: ");
        int searchNumber = sc.nextInt();
        boolean found = false;
        for (int i = 0; i < numbers.length; i++) {
            if (numbers[i] == searchNumber) {
                System.out.println("Đã tìm thấy: " + numbers[i] + " tại vị trí: " + i );
                found = true;
                break;
            }
        }
        if (!found) {
            System.out.println("Không tìm thấy: " + searchNumber + " trong mảng");
        }
        // Sử dụng for-each để duyệt mảng
        System.out.println("Các phần tử trong mảng");
        for(int num:numbers){
            System.out.print(num + " ");
        }
        System.out.println("");
        sc.close();

    }
}
