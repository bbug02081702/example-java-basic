package org.example;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class SinhVien {
    String ten;
    double diem;

    public SinhVien(String ten, double diem) {
        this.ten = ten;
        this.diem = diem;
    }

    public String getTen() { return ten; }
    public double getDiem() { return diem; }

    @Override
    public String toString() {
        return "SinhVien{ten='" + ten + "', diem=" + diem + '}';
    }
}

public class LambdaSortDemo {
    public static void main(String[] args) {
        List<SinhVien> danhSachSV = new ArrayList<>();
        danhSachSV.add(new SinhVien("An", 8.5));
        danhSachSV.add(new SinhVien("Binh", 7.0));
        danhSachSV.add(new SinhVien("Cuong", 9.2));
        danhSachSV.add(new SinhVien("Dung", 7.0)); // Có điểm trùng

        System.out.println("Danh sách SV ban đầu:");
        danhSachSV.forEach(System.out::println); // Method Reference

        // Sắp xếp theo điểm tăng dần bằng Lambda
        // (s1, s2) -> Double.compare(s1.getDiem(), s2.getDiem())
        Collections.sort(danhSachSV, (sv1, sv2) -> Double.compare(sv1.getDiem(), sv2.getDiem()));
        System.out.println("\nDanh sách SV sau khi sắp xếp theo điểm tăng dần:");
        danhSachSV.forEach(System.out::println);

        // Sắp xếp theo điểm giảm dần, nếu điểm bằng nhau thì sắp theo tên tăng dần
        Collections.sort(danhSachSV, (sv1, sv2) -> {
            int diemCompare = Double.compare(sv2.getDiem(), sv1.getDiem()); // Giảm dần
            if (diemCompare == 0) {
                return sv1.getTen().compareTo(sv2.getTen()); // Tên tăng dần
            }
            return diemCompare;
        });
        System.out.println("\nDanh sách SV sau khi sắp xếp điểm giảm dần, tên tăng dần:");
        danhSachSV.forEach(System.out::println);
    }
}
