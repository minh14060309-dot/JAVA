package onTapJava;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;
import javax.swing.text.SimpleAttributeSet;
import Dao.SinhVienDao;
import java.sql.Connection;
import java.sql.Date;
import Utils.DBUtils;
import Utils.kiemTra;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Main {
	private static Connection connection=null;
	public static void main(String[] args) {
		QuanLySinhVien quanLy=new QuanLySinhVien();
		Scanner sc=new Scanner(System.in);
		 

		 do {
			    System.out.println("---QUẢN LÝ SINH VIÊN---");
			    System.out.println("1. Thêm sinh viên");
			    System.out.println("2. Xóa sinh viên theo MSV");
			    System.out.println("3. Sửa thông tin sinh viên theo mã sinh viên");
			    System.out.println("4. In sinh viên cùng lớp sinh hoạt");
			    System.out.println("5. In tất cả sinh viên");
			    System.out.println("6. In danh sách sinh viên cùng ngành");
			    System.out.println("7. In danh sách sinh viên sắp xếp theo điểm trung bình");
			    System.out.println("8. In danh sách sinh viên theo tháng nhập từ bàn phím");
			    System.out.println("9. Lưu trữ xuống cơ sở dữ liệu");
			    System.out.println("0. Thoát");
			    System.out.print("Chọn chức năng: ");

			    int chon = sc.nextInt();
			    sc.nextLine();

			    switch (chon) {
			    case 1: 
			    {
			        SinhVien sv = new SinhVien().nhapSinhVien();
			        if (sv != null) {
			            quanLy.danhSach.add(sv);
			        }
			    }
			            break;
			        case 2:
			        {
			        	System.out.println("Xóa sinh viên theo MSV");
			        	System.out.print("Nhập MSV cần xóa:");
			        	String mSV=sc.nextLine();
			        	quanLy.xoaSinhVien(mSV);
			        }
			            break;
			        case 3:
			        {
			        	 System.out.println("Sửa thông tin sinh viên");
			        	 System.out.println("Nhập thông tin mới:");
				            SinhVien a=new SinhVien();
				            a=a.nhapSinhVien();
				            quanLy.suaSinhVien(a.getMSV(), a.getHoVaTen(),a.getNgayThangNam(),a.getNganh(),a.getDiemTrungBinh(),a.getLop());
			        }
			           
			            break;
			        case 4:
			        {
			        	  System.out.println("In sinh viên cùng lớp");
			        	  System.out.print("Nhập lớp cần in:");
			        	  String lopIn=sc.nextLine();
			        	  for(SinhVien c:quanLy.danhSach) {
			        		  if(c.getLop().equalsIgnoreCase(lopIn))
			        			  c.inThongTin();
			        	  }
			        }
			            break;
			        case 5:
			            System.out.println("In tất cả sinh viên");
			            {
			            	for(SinhVien b:quanLy.danhSach) {
			       			 b.inThongTin();
			       		 }
			            }
			            break;
			        case 6:
			            {
			            	System.out.println("In sinh viên cùng ngành");
			            	System.out.print("Nhập ngành cần in:");
				        	  String nganhIn=sc.nextLine();
				        	  for(SinhVien c:quanLy.danhSach) {
				        		  if(c.getNganh().equalsIgnoreCase(nganhIn))
				        			  c.inThongTin();
				        	  }
			            }
			            break;
			        case 7:
			            {
			            	System.out.println("Sắp xếp theo điểm trung bình");
			            	 Collections.sort(quanLy.danhSach, new Comparator<SinhVien>() {
			                     @Override
			                     public int compare(SinhVien sv1, SinhVien sv2) {
			                         return Double.compare(sv2.getDiemTrungBinh(), sv1.getDiemTrungBinh());
			                     }
			                 });
			                 for (SinhVien sv : quanLy.danhSach) {
			                     sv.inThongTin();
			                 }
			            }
			            break;
			        case 8:
			        {
			        	System.out.println("In sinh viên theo tháng sinh");
			        	System.out.print("Nhập tháng cần in: ");
			        	int thang = sc.nextInt();
			        	sc.nextLine(); 
			        	for (SinhVien c : quanLy.danhSach) {
			        	    Calendar cal = Calendar.getInstance();
			        	    cal.setTime(c.getNgayThangNam());
			        	    int thangSinh = cal.get(Calendar.MONTH) + 1; // Calendar.MONTH bắt đầu từ 0
			        	    if (thangSinh == thang) {
			        	        c.inThongTin();
			        	    }
			        	    else
			        	    	System.out.println("khong co sinh vien sinh thang nay!");
			        	}
		            }
			           
			            break;
			        case 9:
			        {
			        	 SinhVienDao dao = SinhVienDao.getInstance();
			    		 int ketQua=0;
			    	        for(SinhVien a:quanLy.danhSach) {
			    	        	a.inThongTin();
			    	 	        ketQua = dao.themSinhVien(a);
			    	        }
			    	        if (ketQua > 0) {
			    	            System.out.println("Thêm sinh viên thành công!");
			    	        } else {
			    	            System.out.println("Thêm sinh viên thất bại!");
			    	        }
			    	        break;
			        }
			        case 0:
			            System.out.println("Thoát chương trình");
			            System.exit(0);
			            break;
			    }
			} while (true);
	        

	   //   kiem tra ket noi
//			try {
//				 connection=DBUtils.getInstance().getConnection();
//				System.out.println("da ket noi thanh cong");
//			} catch (Exception e) {
//				System.out.println("khong ket noi duoc");
//			}finally {
//						if(connection!=null)
//							try {
//								connection.close();
//								System.out.println("da ngat ket noi");
//							} catch (SQLException e) {
//								// TODO Auto-generated catch block
//								e.printStackTrace();
//							}
//						
//		}

	}

}
