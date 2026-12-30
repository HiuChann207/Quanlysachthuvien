import java.util.Scanner;
public class SachThamKhao extends Sach {
    private double thue;

    /* Getter & Setter */
    public double getThue() {
        return thue;
    }
    public void setThue(double thue) {
        if (thue < 0 || thue > 1) {
            throw new IllegalArgumentException("Thue phai nam trong khoang 0 - 1");
        }
        this.thue = thue;
    }

    /* Constructors */
    public SachThamKhao() {
        super();
    }

    public SachThamKhao(String maSach, String tenSach, String tacGia, String nhaXuatBan, int namXuatBan, double donGia, int soLuong, double thue) {
        super(maSach, tenSach, tacGia, nhaXuatBan, namXuatBan, donGia, soLuong);
        setThue(thue);
    }

    /* Phuong thuc */
    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap thue: ");
        setThue(Double.parseDouble(sc.nextLine()));
    }

    @Override
    public void xuat() {
        System.out.println(this.toString() + " | Thanh tien: " + tinhThanhTien());
    }

    @Override
    public double tinhThanhTien() {
        return getSoLuong() * getDonGia() * (1 + thue);
    }

    @Override
    public String toString() {
        return "STK," + super.toString() + "," + thue;
    }
    
}
