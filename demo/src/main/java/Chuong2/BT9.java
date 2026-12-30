package Chuong2;

public class BT9 {
   private String tenSp;
   private double donGia;
   private double giamGia;

   public BT9(String tenSp,double donGia,double giamGia){
    this.tenSp = tenSp;
    this.donGia = donGia;
    this.giamGia = giamGia;

   }
   public BT9(String tenSp,double donGia){
    this(tenSp,donGia, 0);
   }
   public String getTenSp(){
    return this.tenSp;
   }
   public void setTenSp(String tenSp){
    this.tenSp = tenSp;
   }
   public double getDonGia(){
    return this.donGia;
   }
   public void setDonGia(double donGia){
    this.donGia = donGia;
   }
   public double getGiamGia(){
    return this.giamGia;
   }
   public void setGiamGia(double giamGia){
    this.giamGia = giamGia;
   }
   private double getThueThuNhap(){
    return donGia * 0.1;
   }
   public void xuat() {
        System.out.println("Tên sản phẩm: " + tenSp);
        System.out.printf("Đơn giá: "+ donGia);
        System.out.printf("Giảm giá: "+ giamGia);
        System.out.printf("Thuế thu nhập: "+ getThueThuNhap());
    }
    public static void main(String[] args){
        BT9 sp1 = new BT9("Laptop", 15000000,500000);
        BT9 sp2 = new BT9("Chuot", 2000000, 0);
        sp2.setTenSp("Chuột không dây");
        sp2.setDonGia(250000);

        System.out.println("--- Sản phẩm 1 ---");
        sp1.xuat();
        System.out.println("--- Sản phẩm 2 ---");
        sp2.xuat();
        System.out.println("Tên sản phẩm 2: " + sp2.getTenSp());
    }

    
}
