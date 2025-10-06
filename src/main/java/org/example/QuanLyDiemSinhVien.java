package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class QuanLyDiemSinhVien{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng sinh viên:");
        int numStudents = sc.nextInt();
        double[] scores = new double[numStudents]; // khai báo mảng để lưu trữ điểm sv
        String[] studentNames = new String[numStudents]; // Khai báo mảng để lưu trữ tên sinh viên

        for(int i=0;i<numStudents;i++){
            sc.nextLine(); // Đọc bỏ dòng trống sau nextLine()
            System.out.println(" Nhập tên sinh viên thứ: " + (i + 1) + ":");
            studentNames[i] = sc.nextLine();
            System.out.println("Nhập điểm của: " + studentNames[i]);
            scores[i] = sc.nextDouble();
        }

        // IN danh sách điểm
        System.out.println("----Danh sách điểm sinh viên----");
        for(int i=0;i<numStudents;i++){
            System.out.println("Sinh viên: " + studentNames[i] + "- Điểm: " + scores[i]);
        }
        // Tính điểm trung bình
        double totalScore   = 0;
        for(double score: scores){
            totalScore += score;
        }
        double averageScore = totalScore / numStudents;
        System.out.println("Điểm trung bình: " + String.format("%.2f", averageScore));
        // Sắp xếp và tìm điểm cao nhất/thấp nhất (cần sao chép mảng nếu muốn giữ mảng gốc)
        double[] sortedScore = Arrays.copyOf(scores, scores.length);
        Arrays.sort(sortedScore); // sắp xếp mảng điểm
        System.out.println("Điểm cao nhất: " + sortedScore[sortedScore.length-1]);
        System.out.println("Điểm thấp nhất: " + sortedScore[0]);
        sc.close();

    }
}
