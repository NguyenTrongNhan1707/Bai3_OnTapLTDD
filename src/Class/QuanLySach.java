package Class;

import java.lang.classfile.Signature.BaseTypeSig;
import java.util.ArrayList;
import java.util.Scanner;

public class QuanLySach {
    private ArrayList<TaiLieu> dstl125;
    public QuanLySach(){
        dstl125=new ArrayList<TaiLieu>(10);
    }
    public void themTaiLieu125(TaiLieu tl125){
        dstl125.add(tl125);
    }
    public void nhapDanhSachTaiLieu125(Scanner sc){
        int chon125;
        String stop;
        TaiLieu tl125;
        do{
            System.out.println("Chon loai sach can nhap: (1-Sach, 2-TapChi, 3-Bao)");
            chon125=sc.nextInt();
            sc.nextLine();
            switch (chon125) {
                case 1:
                    tl125=new Sach();
                    break;
                case 2:
                    tl125=new TapChi();
                    break;
                case 3:
                    tl125=new Bao();
                    break;
            
                default:
                    tl125=new Sach();
                    break;
            }
            tl125.nhapThongTin125(sc);
            themTaiLieu125(tl125);
            System.out.println("\nBan co muon them tai lieu nua khong? (Co=c, khong=k): ");
            stop=sc.nextLine();
        }while (stop.equals("c"));
    }
    public void timKiemtheomaTL125(String maTL){
        for(TaiLieu tl125: dstl125){
            if(maTL.equals(tl125.getMataiLieu125())){
                tl125.hienThiThongTin125();
            }
        }
    }
    public void timKiemtheoloai125(String Loai){
        for(TaiLieu tl125: dstl125){
            if(Loai.equals("Sach") && (tl125 instanceof Sach)){
                tl125.hienThiThongTin125();
            }
            else if(Loai.equals("TapChi") && (tl125 instanceof TapChi)){
                tl125.hienThiThongTin125();
            }
            else if(Loai.equals("Bao") && (tl125 instanceof Bao)){
                tl125.hienThiThongTin125();
            }
        }

    }

}
