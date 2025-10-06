package org.example;
import java.util.List;
import java.util.stream.Collectors; // Cần import
import org.example.SinhVien;

// Sử dụng lớp SinhVien từ ví dụ trên

public class StreamFilterDemo {
    public static void main(String[] args) {
        List<SinhVien> danhSachSV = List.of( // List.of tạo ImmutableList (Java 9+)
                new SinhVien("An", 8.5),
                new SinhVien("Binh", 7.0),
                new SinhVien("Cuong", 9.2),
                new SinhVien("Dung", 7.0),
                new SinhVien("Hoa", 8.8),
                new SinhVien("Khanh", 6.5)
        );

        System.out.println("Danh sách SV ban đầu:");
        danhSachSV.forEach(System.out::println);

        // Lọc sinh viên có điểm trên 8.0
        List<SinhVien> svDiemCao = danhSachSV.stream() // Tạo stream từ danh sách
                .filter(sv -> sv.getDiem() > 8.0) // Intermediate operation: lọc
                .collect(Collectors.toList()); // Terminal operation: thu thập kết quả vào List

        System.out.println("\nSinh viên có điểm trên 8.0:");
        svDiemCao.forEach(System.out::println);

        // Tìm tên của sinh viên có điểm cao nhất
        danhSachSV.stream()
                .max((sv1, sv2) -> Double.compare(sv1.getDiem(), sv2.getDiem())) // Terminal operation
                .ifPresent(sv -> System.out.println("\nSinh viên có điểm cao nhất: " + sv.getTen() + " (" + sv.getDiem() + ")"));
    }
}
