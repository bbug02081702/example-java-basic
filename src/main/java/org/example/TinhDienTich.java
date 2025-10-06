package org.example;

import java.util.Scanner;

public class TinhDienTich {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        final double PI = 3.14159; // Hằng số PI
        // Tính diện tích hình tròn
        System.out.print("Nhập bán kính hình tròn: ");
        double banKinh = input.nextDouble();
        double dienTichHinhTron = PI * banKinh * banKinh;
        System.out.println("Diện tích hình tròn là: " + dienTichHinhTron);
        System.out.println("---");

        // Tính diện tích hình chữ nhật
        System.out.print("Nhập chiều dài hình chữ nhật: ");
        double chieuDai =  input.nextDouble();
        System.out.print("Nhâ chiều rộng hình chữ nhật: ");
        double chieuRong = input.nextDouble();
        double dienTichHinhChuNhat = chieuRong * chieuDai;
        System.out.println("Diện tích hình chữ nhật là: " + dienTichHinhChuNhat);
        input.close();
    }
}
