package chuong2;

public class bai1 {
    int x;
    int y;

    public bai1() {
        this.x = 0;
        this.y = 0;
    }

    public void khoi_gan(int a, int b) {
        this.x = a;
        this.y = b;
    }

    public void di_chuyen(int dx, int dy) {
        this.x += dx;
        this.y += dy;
    }

    public void hien_thi() {
        System.out.println("Toa do (x, y) = (" + x + ", " + y + ")");
    }

    public static void main(String[] args) {
        bai1 p1 = new bai1();
        p1.hien_thi();
        p1.khoi_gan(3, 5);
        p1.hien_thi();
        p1.di_chuyen(2, 5);
        p1.hien_thi();
    }
}
