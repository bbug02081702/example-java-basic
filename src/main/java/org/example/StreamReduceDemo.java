package org.example;

import java.util.Arrays;
import java.util.List;

public class StreamReduceDemo {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Tính tổng các số chẵn
        int sumOfEvens = numbers.stream()
                .filter(n -> n % 2 == 0) // Lọc các số chẵn
                .mapToInt(Integer::intValue) // Chuyển từ Stream<Integer> sang IntStream để dùng sum()
                .sum(); // Terminal operation: tính tổng

        System.out.println("Tổng các số chẵn: " + sumOfEvens); // Output: 30

        // Hoặc dùng reduce
        int sumOfEvensReduce = numbers.stream()
                .filter(n -> n % 2 == 0)
                .reduce(0, (accumulator, current) -> accumulator + current); // Khởi tạo 0, và cộng dồn
        System.out.println("Tổng các số chẵn (dùng reduce): " + sumOfEvensReduce); // Output: 30

        // In bình phương của các số lẻ
        System.out.println("Bình phương của các số lẻ:");
        numbers.stream()
                .filter(n -> n % 2 != 0) // Lọc số lẻ
                .map(n -> n * n)         // Ánh xạ (map) sang bình phương
                .forEach(System.out::println); // In ra từng kết quả
    }
}
