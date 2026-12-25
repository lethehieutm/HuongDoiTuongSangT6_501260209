package chuong2_phan2;

import java.util.ArrayList;
import java.util.Scanner;

public class bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> dsSinhVien = new ArrayList<>();

        System.out.print("Nhap so luong sinh vien n: ");
        int n = Integer.parseInt(sc.nextLine().trim());

        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten sinh vien thu " + (i + 1) + ": ");
            dsSinhVien.add(sc.nextLine());
        }

        System.out.println("\n=== Danh sach sinh vien ===");
        for (int i = 0; i < dsSinhVien.size(); i++) {
            System.out.println((i + 1) + ". " + dsSinhVien.get(i));
        }
        System.out.println("Tong so sinh vien: " + dsSinhVien.size());
        sc.close();
    }
}
