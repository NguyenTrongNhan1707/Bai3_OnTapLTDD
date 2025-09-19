package Class;

import java.util.Scanner;

public class Sach extends TaiLieu {
    private String tenTacGia125;
    private int soTrang125;
    public Sach(){

    }
    public Sach(String maTaiLieu125, String tenNXB125, int soBanPH125, String tenTacGia125, int soTrang125){
        super(maTaiLieu125,tenNXB125,soBanPH125);
        this.tenTacGia125=tenTacGia125;
        this.soTrang125=soTrang125;
    }
    public void nhapThongTin125(Scanner sc){
        super.nhapThongTin125(sc);
        System.out.println("Nhap ten tac gia: ");
        tenTacGia125=sc.nextLine();
        System.out.println("Nhap so trang: ");
        soTrang125=sc.nextInt();
        sc.nextLine();
    }
    public void hienThiThongTin125(){
        super.hienThiThongTin125();
        System.out.println("\tTen tac gia la: "+tenTacGia125);
        System.out.println("\tSo trang la: "+soTrang125);
    }

}
