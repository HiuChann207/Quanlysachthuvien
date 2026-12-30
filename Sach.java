import java.time.Year;
import java.util.Scanner;

public abstract class Sach implements ITinhTien {
    private String maSach;
    private String tenSach;
    private String tacGia;
    private String nhaXuatBan;
    private int namXuatBan;
    private double donGia;
    private int soLuong;
    /* Getter & Setter */
    public String getMaSach() {
        return maSach;
    }
    public void setMaSach(String maSach) {
        this.maSach = maSach;
    }

    public String getTenSach() {
        return tenSach;
    }
    public void setTenSach(String tenSach) {
        this.tenSach = tenSach;
    }

    public String getTacGia() {
        return tacGia;
    }
    public void setTacGia(String tacGia) {
        this.tacGia = tacGia;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }
    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }
    public void setNamXuatBan(int namXuatBan) {
        int namHienTai = Year.now().getValue();
        if (namXuatBan < 1000 || namXuatBan > namHienTai) {
            throw new IllegalArgumentException("Nam xuat ban phai nam trong khoang 1000 - " + namHienTai);
        }
        this.namXuatBan = namXuatBan;
    }

    public double getDonGia() {
        return donGia;
    }
    public void setDonGia(double donGia) {
        if (donGia <= 0) {
            throw new IllegalArgumentException("Don gia phai lon hon 0");
        }
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }
    public void setSoLuong(int soLuong) {
        if (soLuong <= 0) {
            throw new IllegalArgumentException("So luong phai lon hon 0");
        }
        this.soLuong = soLuong;
    }

    /* Constructors */
    public Sach() {
    }

    public Sach(String maSach, String tenSach, String tacGia, String nhaXuatBan, int namXuatBan, double donGia, int soLuong) {
        this.maSach = maSach;
        this.tenSach = tenSach;
        this.tacGia = tacGia;
        this.nhaXuatBan = nhaXuatBan;
        setNamXuatBan(namXuatBan);
        setDonGia(donGia);
        setSoLuong(soLuong);
    }


    /* Phuong thuc */
    public void nhap(Scanner sc) {
        System.out.print("Nhap ma sach: ");
        setMaSach(sc.nextLine());
        System.out.print("Nhap ten sach: ");
        setTenSach(sc.nextLine());
        System.out.print("Nhap tac gia: ");
        setTacGia(sc.nextLine());
        System.out.print("Nhap nha xuat ban: ");
        setNhaXuatBan(sc.nextLine());
        System.out.print("Nhap nam xuat ban: ");
        setNamXuatBan(Integer.parseInt(sc.nextLine()));
        System.out.print("Nhap don gia: ");
        setDonGia(Double.parseDouble(sc.nextLine()));
        System.out.print("Nhap so luong: ");
        setSoLuong(Integer.parseInt(sc.nextLine()));
    }

    public void xuat() {
        System.out.println(this.toString());
    }

    @Override
    public String toString() {
        return getMaSach() + "," + getTenSach() + "," + getTacGia() + "," + getNhaXuatBan() + "," + getNamXuatBan() + "," + getDonGia() + "," + getSoLuong();
    }
    @Override
    public abstract double tinhThanhTien();
}