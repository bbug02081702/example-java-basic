package org.example;

import java.util.Arrays;

public class TrangThaiDonHang {
    public static void main(String[] args) {
        String orderStatus = "PENDING"; // Ví dụ: PENDING, PROCESSING, SHIPPED, DELIVERED, CANCELED
        int[][] multiArray = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}
        };

//        System.out.println(Arrays.sort());
        switch (orderStatus) {
            case "PENDING":
                System.out.println("Đơn hàng đang chờ xử lý.");
                // Gửi email xác nhận
                break;
            case "PROCESSING":
                System.out.println("Đơn hàng đang được đóng gói.");
                break;
            case "SHIPPED":
                System.out.println("Đơn hàng đã được vận chuyển.");
                // Cập nhật thông tin tracking
                break;
            case "DELIVERED":
                System.out.println("Đơn hàng đã giao thành công.");
                // Yêu cầu đánh giá sản phẩm
                break;
            case "CANCELED":
                System.out.println("Đơn hàng đã bị hủy.");
                break;
            default:
                System.out.println("Trạng thái đơn hàng không xác định.");
        }
    }
}
