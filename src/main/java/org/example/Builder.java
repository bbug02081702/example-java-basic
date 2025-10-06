package org.example;
public class Builder {
    private String data;
    public Builder() {

    }
    public Builder setData(String data) {
        this.data = data;
        return this; // Trả về chính đối tượng Builder
    }
    public Builder build() {
        System.out.println("Đang xây dựng với dữ liệu: " + data);
        return this; }
    public static void main(String[] args) {
       Builder b = new Builder().setData("Hello").build();
    }

}
