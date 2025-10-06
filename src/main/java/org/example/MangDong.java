package org.example;

import java.util.ArrayList;

public class MangDong  {
    public static void main(String[] args) {
        // Tạo 1 mảng ArrayList rỗng
        ArrayList<String> studentName = new ArrayList<>();
        studentName.add("Nguyễn Xuân Tài");
        studentName.add("Nguyễn Thị Hải Yến");
        studentName.add("Nguyễn Văn A");
        studentName.add("Nguyễn Thị Kim");
        studentName.add("Nguyễn Đăng Tài");
        studentName.add("Nguyễn Viết Tài");
        studentName.add("Nguyễn Xuân Tuấn");
        studentName.add("Nguyễn Xuân Anh");
        System.out.println(studentName.size()); // Kiểm tra kích thước mảng
        System.out.println(studentName);
        studentName.remove(0); // Xóa phần tử trong mảng tại vị trí 0
        System.out.println(studentName);
    }
}
