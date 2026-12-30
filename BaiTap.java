import java.util.NoSuchElementException;
import java.util.Scanner;

public class BaiTap {
    private static void hienThiMenu() {
        System.out.println("\n========== QUAN LY THU VIEN SACH ==========");
        System.out.println("1.  Them sach moi (SGK / STK)");
        System.out.println("2.  Hien thi tat ca sach");
        System.out.println("3.  Tim sach theo ma");
        System.out.println("4.  Sua thong tin sach theo ma");
        System.out.println("5.  Xoa sach theo ma");
        System.out.println("6.  Thong ke tong tien tung loai va tat ca sach");
        System.out.println("7.  Tinh trung binh don gia sach tham khao");
        System.out.println("8.  Xuat sach giao khoa theo nha xuat ban");
        System.out.println("9.  Ghi danh sach ra file SACH.TXT");
        System.out.println("10. Doc danh sach tu file SACH.TXT");
        System.out.println("0.  Thoat chuong trinh");
        System.out.print("Chon chuc nang (0 - 10): ");
    }

    private static boolean coSachThamKhao(DSSach dsSach) {
        for (Sach s : dsSach.getDanhSach()) {
            if (s instanceof SachThamKhao) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        DSSach dsSach = new DSSach();
        int chon = -1;

        try (Scanner sc = new Scanner(System.in)) {
            do {
                hienThiMenu();
                try {
                    chon = Integer.parseInt(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("Loi: Vui long nhap mot so nguyen tu 0 den 10.");
                    chon = -1;
                    continue;
                }

                switch (chon) {
                    case 1:
                        dsSach.themSach(sc);
                        break;
                    case 2:
                        dsSach.hienThiTatCa();
                        break;
                    case 3:
                        System.out.print("Nhap ma sach can tim: ");
                        String maTim = sc.nextLine();
                        try {
                            Sach ketQua = dsSach.timSach(maTim);
                            System.out.println("Tim thay sach:");
                            ketQua.xuat();
                        } catch (NoSuchElementException | IllegalArgumentException e) {
                            System.out.println("Loi: " + e.getMessage());
                        }
                        break;
                    case 4:
                        System.out.print("Nhap ma sach can sua: ");
                        String maSua = sc.nextLine();
                        try {
                            dsSach.suaSach(maSua, sc);
                        } catch (NoSuchElementException | IllegalArgumentException e) {
                            System.out.println("Loi: " + e.getMessage());
                        }
                        break;
                    case 5:
                        System.out.print("Nhap ma sach can xoa: ");
                        String maXoa = sc.nextLine();
                        try {
                            dsSach.xoaSach(maXoa);
                        } catch (NoSuchElementException | IllegalArgumentException e) {
                            System.out.println("Loi: " + e.getMessage());
                        }
                        break;
                    case 6:
                        dsSach.thongKeTongTien();
                        break;
                    case 7:
                        if (!coSachThamKhao(dsSach)) {
                            System.out.println("Chua co sach tham khao trong danh sach.");
                        } else {
                            double tbDonGia = dsSach.tinhTrungBinhDonGiaSTK();
                            System.out.printf("Trung binh don gia sach tham khao: %,.2f%n", tbDonGia);
                        }
                        break;
                    case 8:
                        System.out.print("Nhap ten nha xuat ban: ");
                        String nxb = sc.nextLine();
                        dsSach.xuatSGKTheoNXB(nxb);
                        break;
                    case 9:
                        dsSach.ghiFile();
                        break;
                    case 10:
                        dsSach.docFile();
                        break;
                    case 0:
                        System.out.println("Da thoat chuong trinh. Tam biet!");
                        break;
                    default:
                        System.out.println("Lua chon khong hop le! Vui long chon tu 0 den 10.");
                        break;
                }
            } while (chon != 0);
        }
    }
}
