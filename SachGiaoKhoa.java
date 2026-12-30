import java.util.Scanner;
public class SachGiaoKhoa extends Sach {
    private String tinhTrang;

    /* Getter & Setter */
    public String getTinhTrang() {
        return tinhTrang;
    }
    public void setTinhTrang(String tinhTrang) {
        if (tinhTrang == null || (!tinhTrang.equalsIgnoreCase("moi") && !tinhTrang.equalsIgnoreCase("cu"))) {
            throw new IllegalArgumentException("Tinh trang sach chi nhan 'moi' hoac 'cu'");
        }
        this.tinhTrang = tinhTrang;
    }

    /* Constructors */
    public SachGiaoKhoa() {
        super();
    }

    public SachGiaoKhoa(String maSach, String tenSach, String tacGia, String nhaXuatBan, int namXuatBan, double donGia, int soLuong, String tinhTrang) {
        super(maSach, tenSach, tacGia, nhaXuatBan, namXuatBan, donGia, soLuong);
        setTinhTrang(tinhTrang);
    }

    /* Phuong thuc */
    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap tinh trang sach (moi/cu): ");
        setTinhTrang(sc.nextLine());
    }

    @Override
    public void xuat() {
        System.out.println(this.toString() + " | Thanh tien: " + tinhThanhTien());
    }

    @Override
    public double tinhThanhTien() {
        if ("moi".equalsIgnoreCase(tinhTrang)) {
            return getSoLuong() * getDonGia();
        }
        return getSoLuong() * getDonGia() * 0.5;
    }

    @Override
    public String toString() {
        return "SGK," + super.toString() + "," + tinhTrang;
    }
}