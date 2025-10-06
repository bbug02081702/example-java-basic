package org.example;
public class Car {
    String brand;
    String model;
    int year;
    boolean isRunning; // Thuộc tính để kiểm tra trạng thái động cơ

    // Constructor
    public Car(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.isRunning = false; // Mặc định động cơ chưa chạy khi tạo xe
        System.out.println("Xe " + brand + " " + model + " (" + year + ") đã được tạo.");
    }

    // Phương thức khởi động động cơ
    public void startEngine() {
        if (!isRunning) {
            System.out.println(brand + " " + model + ": Động cơ đang khởi động...");
            isRunning = true;
            System.out.println(brand + " " + model + ": Động cơ đã khởi động.");
        } else {
            System.out.println(brand + " " + model + ": Động cơ đã chạy rồi.");
        }
    }

    // Phương thức dừng động cơ
    public void stopEngine() {
        if (isRunning) {
            System.out.println(brand + " " + model + ": Động cơ đang dừng...");
            isRunning = false;
            System.out.println(brand + " " + model + ": Động cơ đã dừng.");
        } else {
            System.out.println(brand + " " + model + ": Động cơ chưa chạy.");
        }
    }

    // Phương thức hiển thị thông tin xe
    public void displayInfo() {
        System.out.println("--- Thông tin xe ---");
        System.out.println("Thương hiệu: " + brand);
        System.out.println("Model: " + model);
        System.out.println("Năm sản xuất: " + year);
        System.out.println("Trạng thái động cơ: " + (isRunning ? "Đang chạy" : "Đã tắt"));
        System.out.println("--------------------");
    }

    public static void main(String[] args) {
        Car myCar = new Car("Toyota", "Camry", 2020);
        myCar.displayInfo();
        myCar.startEngine();
        myCar.displayInfo();
        myCar.startEngine(); // Thử khởi động lại
        myCar.stopEngine();
        myCar.displayInfo();
        myCar.stopEngine(); // Thử dừng lại lần nữa

        Car anotherCar = new Car("Honda", "Civic", 2022);
        anotherCar.startEngine();
    }
}
