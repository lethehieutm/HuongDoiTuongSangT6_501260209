package chuong2;

import java.util.Scanner;

public class bai3 {
    private int x;
    private int y;

    public bai3(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int tinhTong() {
        return x + y;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap x: ");
        int x = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Nhap y: ");
        int y = Integer.parseInt(sc.nextLine().trim());

        bai3 pt = new bai3(x, y);
        System.out.println("Tong " + x + " + " + y + " = " + pt.tinhTong());
        sc.close();
    }
}
