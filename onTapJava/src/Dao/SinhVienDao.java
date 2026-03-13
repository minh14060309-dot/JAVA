package Dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import Utils.CauLenh;
import Utils.DBUtils;
import onTapJava.SinhVien;

public class SinhVienDao {
	private Connection connection=null;
	private PreparedStatement ps=null;
	public SinhVienDao() {
		// TODO Auto-generated constructor stub
	}
	
	
	public static SinhVienDao getInstance() {
		return new SinhVienDao();
	}
	public int themSinhVien(SinhVien a) {
		int ketQua=0;
		try {
			 connection=DBUtils.getInstance().getConnection();
			ps=connection.prepareStatement(CauLenh.SINHVIEN);
			//them du lieu
			ps.setString(1,a.getMSV());
			ps.setString(2,a.getHoVaTen());
			ps.setDate(3,a.getNgayThangNam());
			ps.setString(4,a.getNganh());
			ps.setDouble(5,a.getDiemTrungBinh());
			ps.setString(6,a.getLop());
			ketQua=ps.executeUpdate();
			System.out.println("so dong da cap nhat "+ketQua);
		} catch (Exception e) {
			System.out.println("loi kho chay duoc");
			e.printStackTrace();
		}finally {
			try {
				if(ps!=null)
					ps.close();
				if(connection!=null)
					connection.close();
			} catch (SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	}
		return ketQua;
	}

}
