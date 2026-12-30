package Chuong2;

public class BT8 {
    String tenSp;
    double donGia;
    double giamGia;

    public BT8(String tenSp, double donGia, double giamGia) {
        this.tenSp = tenSp;
        this.donGia = donGia;
        this.giamGia = giamGia;
    }

    public BT8(String tenSp, double donGia) {
        this(tenSp, donGia, 0);
    }

    private double getThueThuNhap() {
        return donGia * 0.1;
    }

    public void xuat() {
        System.out.println("Tên sản phẩm: " + tenSp);
        System.out.printf("Đơn giá: " + donGia);
        System.out.printf("Giảm giá:" + giamGia);
        System.out.printf("Thuế thu nhập: " + getThueThuNhap());
    }
    public class Main {
    public static void main(String[] args) {
        BT8 sp1 = new BT8("Laptop", 15000000, 500000);
        BT8 sp2 = new BT8("Chuột", 200000);

        System.out.println("--- Sản phẩm có giảm giá ---");
        sp1.xuat();
        System.out.println("--- Sản phẩm không giảm giá ---");
        sp2.xuat();
    }
}
}

