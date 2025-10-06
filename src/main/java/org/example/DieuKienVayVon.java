package org.example;

public class DieuKienVayVon {
    public static void main(String[] args) {
        System.out.println("Dieu Kiem vay von ngan hàng");
        double inCome = 1000000; // Thu nhap
        double creditScore = 400;
        int age = 5;
        if(inCome >= 10000000 && creditScore >= 650 && age >= 22) {
            System.out.println("Khách hàng đủ điều kiện vay vốn.");
        }else{
            if(inCome < 10000000){
                System.out.println(" - Thu nhập chưa đạt yêu cầu.");
            }
            if(creditScore < 650){
                System.out.println(" - Điểm tín dụng chưa đạt yêu cầu.");
            }
            if(age < 22){
                System.out.println(" - Tuổi chưa đủ điều kiện.");
            }
        }
    }
}
