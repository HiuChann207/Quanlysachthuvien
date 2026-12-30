import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class DSSach implements IDocGhi {
    private static final String TEN_FILE = "SACH.TXT";
    private ArrayList<Sach> danhSach;

    /* Constructor */
    public DSSach() {
        this.danhSach = new ArrayList<>();
    }

    public ArrayList<Sach> getDanhSach() {
        return danhSach;
    }

    /* Ham ho tro tim kiem noi bo (khong nem ngoai le) */
    private Sach timTrongDanhSach(ArrayList<Sach> list, String maSach) {
        if (maSach == null) {
            return null;
        }
        for (Sach s : list) {
            if (s.getMaSach() != null && s.getMaSach().equalsIgnoreCase(maSach)) {
                return s;
            }
        }
        return null;
    }

    /* Them sach tu doi tuong (Overloading 1) */
    public void themSach(Sach sach) {
        if (sach == null) {
            throw new IllegalArgumentException("Doi tuong sach khong duoc null");
        }
        if (sach.getMaSach() == null || sach.getMaSach().trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach khong duoc de trong");
        }
        if (timTrongDanhSach(danhSach, sach.getMaSach()) != null) {
            throw new IllegalArgumentException("Ma sach '" + sach.getMaSach() + "' da ton tai");
        }
        danhSach.add(sach);
    }

    /* Them sach tu ban phim (Overloading 2) */
    public void themSach(Scanner sc) {
        System.out.println("Chon loai sach can them:");
        System.out.println("1. Sach giao khoa");
        System.out.println("2. Sach tham khao");
        System.out.print("Lua chon: ");

        try {
            int loai = Integer.parseInt(sc.nextLine().trim());
            Sach sach;
            if (loai == 1) {
                sach = new SachGiaoKhoa();
            } else if (loai == 2) {
                sach = new SachThamKhao();
            } else {
                System.out.println("Lua chon khong hop le! Chi nhan 1 hoac 2.");
                return;
            }

            sach.nhap(sc);
            themSach(sach);
            System.out.println("Them sach thanh cong!");
        } catch (NumberFormatException e) {
            System.out.println("Loi: Vui long nhap dung dinh dang so.");
        } catch (IllegalArgumentException e) {
            System.out.println("Loi du lieu: " + e.getMessage());
        }
    }

    /* Hien thi tat ca sach (van dung da hinh) */
    public void hienThiTatCa() {
        if (danhSach.isEmpty()) {
            System.out.println("Danh sach sach dang trong.");
            return;
        }
        System.out.println("===== DANH SACH SACH =====");
        for (Sach s : danhSach) {
            s.xuat();
        }
    }

    /* Tim sach theo ma - nem ngoai le neu khong thay */
    public Sach timSach(String maSach) throws NoSuchElementException {
        if (maSach == null || maSach.trim().isEmpty()) {
            throw new IllegalArgumentException("Ma sach tim kiem khong duoc de trong");
        }
        Sach ketQua = timTrongDanhSach(danhSach, maSach);
        if (ketQua == null) {
            throw new NoSuchElementException("Khong tim thay sach co ma: " + maSach);
        }
        return ketQua;
    }

    /* Sua thong tin sach theo ma (giu nguyen ma sach) */
    public void suaSach(String maSach, Scanner sc) throws NoSuchElementException {
        Sach sachCu = timSach(maSach);
        int viTri = danhSach.indexOf(sachCu);

        System.out.println("Thong tin hien tai:");
        sachCu.xuat();
        System.out.println("Nhap thong tin moi (ma sach giu nguyen: " + sachCu.getMaSach() + "):");

        try {
            System.out.print("Nhap ten sach moi: ");
            String tenSach = sc.nextLine();
            System.out.print("Nhap tac gia moi: ");
            String tacGia = sc.nextLine();
            System.out.print("Nhap nha xuat ban moi: ");
            String nhaXuatBan = sc.nextLine();
            System.out.print("Nhap nam xuat ban moi: ");
            int namXuatBan = Integer.parseInt(sc.nextLine());
            System.out.print("Nhap don gia moi: ");
            double donGia = Double.parseDouble(sc.nextLine());
            System.out.print("Nhap so luong moi: ");
            int soLuong = Integer.parseInt(sc.nextLine());

            Sach sachMoi;
            if (sachCu instanceof SachGiaoKhoa) {
                System.out.print("Nhap tinh trang moi (moi/cu): ");
                String tinhTrang = sc.nextLine();
                sachMoi = new SachGiaoKhoa(sachCu.getMaSach(), tenSach, tacGia,
                        nhaXuatBan, namXuatBan, donGia, soLuong, tinhTrang);
            } else {
                System.out.print("Nhap thue moi (VD: 0.1 cho 10%): ");
                double thue = Double.parseDouble(sc.nextLine().trim());
                sachMoi = new SachThamKhao(sachCu.getMaSach(), tenSach, tacGia,
                        nhaXuatBan, namXuatBan, donGia, soLuong, thue);
            }

            danhSach.set(viTri, sachMoi);
            System.out.println("Cap nhat thong tin sach thanh cong!");
        } catch (NumberFormatException e) {
            System.out.println("Loi: Vui long nhap dung dinh dang so. Thong tin cu duoc giu nguyen.");
        } catch (IllegalArgumentException e) {
            System.out.println("Loi du lieu: " + e.getMessage() + " Thong tin cu duoc giu nguyen.");
        }
    }

    /* Xoa sach theo ma */
    public void xoaSach(String maSach) throws NoSuchElementException {
        Sach sach = timSach(maSach);
        danhSach.remove(sach);
        System.out.println("Da xoa sach co ma: " + sach.getMaSach());
    }

    /* Thong ke tong tien tung loai va tat ca sach */
    public double tinhTongTienSGK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienSTK() {
        double tong = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tong += s.tinhThanhTien();
            }
        }
        return tong;
    }

    public double tinhTongTienTatCa() {
        double tong = 0;
        for (Sach s : danhSach) {
            tong += s.tinhThanhTien();
        }
        return tong;
    }

    public void thongKeTongTien() {
        System.out.printf("Tong tien sach giao khoa: %,.2f%n", tinhTongTienSGK());
        System.out.printf("Tong tien sach tham khao: %,.2f%n", tinhTongTienSTK());
        System.out.printf("Tong tien tat ca sach:    %,.2f%n", tinhTongTienTatCa());
    }

    /* Tinh trung binh don gia sach tham khao */
    public double tinhTrungBinhDonGiaSTK() {
        double tongDonGia = 0;
        int dem = 0;
        for (Sach s : danhSach) {
            if (s instanceof SachThamKhao) {
                tongDonGia += s.getDonGia();
                dem++;
            }
        }
        if (dem == 0) {
            return 0;
        }
        return tongDonGia / dem;
    }

    /* Xuat sach giao khoa theo nha xuat ban */
    public void xuatSGKTheoNXB(String nhaXuatBan) {
        if (nhaXuatBan == null || nhaXuatBan.trim().isEmpty()) {
            System.out.println("Ten nha xuat ban khong duoc de trong.");
            return;
        }
        boolean timThay = false;
        for (Sach s : danhSach) {
            if (s instanceof SachGiaoKhoa && s.getNhaXuatBan() != null
                    && s.getNhaXuatBan().equalsIgnoreCase(nhaXuatBan.trim())) {
                s.xuat();
                timThay = true;
            }
        }
        if (!timThay) {
            System.out.println("Khong tim thay sach giao khoa cua NXB: " + nhaXuatBan);
        }
    }

    /* Ghi danh sach ra file SACH.TXT */
    @Override
    public void ghiFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(TEN_FILE))) {
            for (Sach s : danhSach) {
                bw.write(s.toString());
                bw.newLine();
            }
            System.out.println("Ghi " + danhSach.size() + " sach vao file " + TEN_FILE + " thanh cong!");
        } catch (IOException e) {
            System.out.println("Loi khi ghi file " + TEN_FILE + ": " + e.getMessage());
        }
    }

    /* Doc danh sach tu file SACH.TXT va kiem tra du lieu tung dong */
    @Override
    public void docFile() {
        ArrayList<Sach> dsTam = new ArrayList<>();
        int soDong = 0;
        int soHopLe = 0;
        int soLoi = 0;

        try (BufferedReader br = new BufferedReader(new FileReader(TEN_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                soDong++;
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(",", -1);
                if (parts.length != 9) {
                    System.out.println("Dong " + soDong + " loi: Can dung 9 truong du lieu (hien co " + parts.length + ").");
                    soLoi++;
                    continue;
                }

                try {
                    String loai = parts[0].trim();
                    String maSach = parts[1].trim();
                    String tenSach = parts[2].trim();
                    String tacGia = parts[3].trim();
                    String nhaXuatBan = parts[4].trim();
                    int namXuatBan = Integer.parseInt(parts[5].trim());
                    double donGia = Double.parseDouble(parts[6].trim());
                    int soLuong = Integer.parseInt(parts[7].trim());
                    String thuocTinhRieng = parts[8].trim();

                    if (maSach.isEmpty()) {
                        throw new IllegalArgumentException("Ma sach bi trong");
                    }
                    if (timTrongDanhSach(dsTam, maSach) != null) {
                        throw new IllegalArgumentException("Trung ma sach '" + maSach + "' trong file");
                    }

                    Sach sach;
                    if ("SGK".equalsIgnoreCase(loai)) {
                        sach = new SachGiaoKhoa(maSach, tenSach, tacGia, nhaXuatBan,
                                namXuatBan, donGia, soLuong, thuocTinhRieng);
                    } else if ("STK".equalsIgnoreCase(loai)) {
                        double thue = Double.parseDouble(thuocTinhRieng);
                        sach = new SachThamKhao(maSach, tenSach, tacGia, nhaXuatBan,
                                namXuatBan, donGia, soLuong, thue);
                    } else {
                        throw new IllegalArgumentException("Loai sach khong hop le '" + loai + "' (chi nhan SGK hoac STK)");
                    }

                    dsTam.add(sach);
                    soHopLe++;
                } catch (NumberFormatException e) {
                    System.out.println("Dong " + soDong + " loi: Sai dinh dang so (" + e.getMessage() + ").");
                    soLoi++;
                } catch (IllegalArgumentException e) {
                    System.out.println("Dong " + soDong + " loi: " + e.getMessage());
                    soLoi++;
                }
            }

            if (soHopLe > 0 || soLoi == 0) {
                danhSach.clear();
                danhSach.addAll(dsTam);
            }
            System.out.println("Doc file " + TEN_FILE + " xong: " + soHopLe + " sach hop le, " + soLoi + " dong loi.");
        } catch (FileNotFoundException e) {
            System.out.println("Khong tim thay file " + TEN_FILE + ".");
        } catch (IOException e) {
            System.out.println("Loi khi doc file " + TEN_FILE + ": " + e.getMessage());
        }
    }
}
