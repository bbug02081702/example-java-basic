package org.example;
public class NhanVien {
    // Thuộc tính private để đóng gói dữ liệu
    private String maNV;
    private String hoTen;
    private double luong;
    private int tuoi;

    // Constructor
    public NhanVien(String maNV, String hoTen, double luong, int tuoi) {
        this.maNV = maNV;
        this.hoTen = hoTen;
        // Sử dụng setter để áp dụng logic kiểm tra ngay khi khởi tạo
        setLuong(luong);
        setTuoi(tuoi);
    }

    // Getter cho maNV
    public String getMaNV() {
        return maNV;
    }

    // Setter cho maNV (có thể không cần nếu maNV không thay đổi)
    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    // Getter cho hoTen
    public String getHoTen() {
        return hoTen;
    }

    // Setter cho hoTen
    public void setHoTen(String hoTen) {
        this.hoTen = hoTen;
    }

    // Getter cho luong
    public double getLuong() {
        return luong;
    }

    // Setter cho luong với logic kiểm tra
    public void setLuong(double luong) {
        if (luong >= 0) { // Lương không thể âm
            this.luong = luong;
        } else {
            System.out.println("Lương không hợp lệ. Phải lớn hơn hoặc bằng 0.");
        }
    }

    // Getter cho tuoi
    public int getTuoi() {
        return tuoi;
    }

    // Setter cho tuoi với logic kiểm tra
    public void setTuoi(int tuoi) {
        if (tuoi >= 18 && tuoi <= 65) { // Tuổi phải trong khoảng hợp lệ
            this.tuoi = tuoi;
        } else {
            System.out.println("Tuổi không hợp lệ. Phải từ 18 đến 65.");
        }
    }

    // Phương thức hiển thị thông tin
    public void hienThiThongTin() {
        System.out.println("Mã NV: " + maNV + ", Tên: " + hoTen + ", Lương: " + luong + ", Tuổi: " + tuoi);
    }

    public static void main(String[] args) {
        NhanVien nv1 = new NhanVien("NV001", "Nguyễn A", 5000000, 25);
        nv1.hienThiThongTin();

        // Thử thay đổi lương và tuổi
        nv1.setLuong(6000000);
        nv1.setTuoi(26);
        nv1.hienThiThongTin();

        // Thử gán giá trị không hợp lệ
        nv1.setLuong(-1000000); // Sẽ in ra lỗi và lương không đổi
        nv1.setTuoi(15);      // Sẽ in ra lỗi và tuổi không đổi
        nv1.hienThiThongTin(); // Lương và tuổi vẫn là giá trị hợp lệ cuối cùng
    }
}
