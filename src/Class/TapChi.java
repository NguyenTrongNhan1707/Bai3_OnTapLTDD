package Class;

import java.util.Scanner;

public class TapChi extends TaiLieu{
    private int soPhatHanh125;
    private int thangPhatHanh125;
    public TapChi(){

    }
    public TapChi(String maTaiLieu125, String tenNXB125, int soBanPH125, int soPhatHanh125, int thangPhatHanh125){
        super(maTaiLieu125,tenNXB125,soBanPH125);
        this.soPhatHanh125=soPhatHanh125;
        this.thangPhatHanh125=thangPhatHanh125;
    }
    public void nhapThongTin125(Scanner sc){
        super.nhapThongTin125(sc);
        System.out.println("Nhap so phat hanh: ");
        soPhatHanh125=sc.nextInt();
        System.out.println("Nhap thang phat hanh: ");
        thangPhatHanh125=sc.nextInt();
        sc.nextLine();
    }
    public void hienThiThongTin125(){
        super.hienThiThongTin125();
        System.out.println("\tSo phat hanh la: "+soPhatHanh125);
        System.out.println("\tThang phat hanh la: "+thangPhatHanh125);
    }


}
