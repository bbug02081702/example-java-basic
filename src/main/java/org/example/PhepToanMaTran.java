package org.example;

public class PhepToanMaTran {
    public static void main(String[] args) {
        int[][] matrixA = {
                {1,2,3},
                {4,5,6}
        };
        int[][] matrixB = {
                {7,8,9},
                {10,11,12}
        };
        int rows = matrixA.length; // số hàng
        int cols = matrixB[0].length; // số cột

        // khai báo ma trận kết quả
        int[][] sumMatrix = new int[rows][cols];
        int[][] diffMatrix = new int[rows][cols];

        System.out.println("Tổng ma trận (A + B): ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sumMatrix[i][j] = matrixA[i][j] + matrixB[i][j];
                System.out.print(sumMatrix[i][j] + " "); // in phần tử
            }
            System.out.println(); // xuống dòng sau mỗi hàng
        }
        System.out.println("Hiệu ma trận (A - B): ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                sumMatrix[i][j] = matrixA[i][j] - matrixB[i][j];
                System.out.print(sumMatrix[i][j] + " "); // in phần tử
            }
            System.out.println(); // xuống dòng sau mỗi hàng
        }

    }
}
