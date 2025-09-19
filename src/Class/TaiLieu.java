package Class;

import java.util.Scanner;

public class TaiLieu {
    private String maTaiLieu125;
    private String tenNXB125;
    private int soBanPH125;
    public TaiLieu(){

    }
    public TaiLieu(String maTaiLieu125, String tenNXB125, int soBanPH125){
        this.maTaiLieu125=maTaiLieu125;
        this.tenNXB125=tenNXB125;
        this.soBanPH125=soBanPH125;
    }
    public void nhapThongTin125(Scanner sc){
        System.out.println("Nhap ma tai lieu: ");
        maTaiLieu125=sc.nextLine();
        System.out.println("Nhap ten Nha Xuat Ban: ");
        tenNXB125=sc.nextLine();
        System.out.println("Nhap so ban phat hanh: ");
        soBanPH125=sc.nextInt();
        sc.nextLine();
    }
    public void hienThiThongTin125(){
        System.out.println("\tMa tai lieu la: "+maTaiLieu125);
        System.out.println("\tTen Nha Xuat Ban la: "+tenNXB125);
        System.out.println("\tSo ban phat hanh la: "+soBanPH125);
    }
    public String getMataiLieu125(){
        return maTaiLieu125;
    }

}
