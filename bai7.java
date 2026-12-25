package chuong2;

import java.util.Scanner;

public class bai7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        bai6 sp1 = new bai6();
        bai6 sp2 = new bai6();

        System.out.println("=== Nhap thong tin san pham 1 ===");
        sp1.nhap(sc);
        System.out.println("=== Nhap thong tin san pham 2 ===");
        sp2.nhap(sc);

        System.out.println("\n=== Thong tin san pham 1 ===");
        sp1.xuat();
        System.out.println("\n=== Thong tin san pham 2 ===");
        sp2.xuat();

        sc.close();
    }
}
