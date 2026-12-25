package chuong2_phan2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class bai5 {
    private static ArrayList<String> list = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    private static void nhap() {
        System.out.print("Nhap so luong ho ten can them: ");
        int n = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < n; i++) {
            System.out.print("Nhap ho ten thu " + (i + 1) + ": ");
            list.add(sc.nextLine());
        }
    }

    private static void xuat() {
        System.out.println("Danh sach ho ten: " + list);
    }

    private static void xuatNgauNhien() {
        ArrayList<String> copy = new ArrayList<>(list);
        Collections.shuffle(copy);
        System.out.println("Danh sach ngau nhien: " + copy);
    }

    private static void sapXepGiamDan() {
        Collections.sort(list);
        Collections.reverse(list);
        System.out.println("Danh sach giam dan: " + list);
    }

    private static void timVaXoa() {
        System.out.print("Nhap ho ten can xoa: ");
        String tenCanXoa = sc.nextLine();
        boolean daXoa = false;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equalsIgnoreCase(tenCanXoa)) {
                list.remove(i);
                daXoa = true;
                break;
            }
        }
        if (daXoa) {
            System.out.println("Da xoa '" + tenCanXoa + "' khoi danh sach.");
        } else {
            System.out.println("Khong tim thay '" + tenCanXoa + "' trong danh sach.");
        }
    }

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Nhap danh sach ho va ten");
            System.out.println("2. Xuat danh sach vua nhap");
            System.out.println("3. Xuat danh sach ngau nhien");
            System.out.println("4. Sap xep giam dan va xuat danh sach");
            System.out.println("5. Tim va xoa ho ten nhap tu ban phim");
            System.out.println("6. Ket thuc");
            System.out.print("Chon chuc nang (1-6): ");

            int chon = Integer.parseInt(sc.nextLine().trim());
            switch (chon) {
                case 1: nhap(); break;
                case 2: xuat(); break;
                case 3: xuatNgauNhien(); break;
                case 4: sapXepGiamDan(); break;
                case 5: timVaXoa(); break;
                case 6:
                    System.out.println("Ket thuc chuong trinh.");
                    sc.close();
                    return;
                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }
}
