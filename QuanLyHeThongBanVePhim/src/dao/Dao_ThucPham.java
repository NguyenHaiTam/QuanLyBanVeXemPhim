package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.Ghe;
import entity.Phim;
import entity.PhongChieu;
import entity.SanPham;
import entity.SuatChieu;
import entity.ThucPham;
import entity.VePhim;

public class Dao_ThucPham {
	private ArrayList<ThucPham> dstp;
//	ArrayList<ThucPham> dstp = new ArrayList<ThucPham>();
//	ArrayList<VePhim> dsvp = new ArrayList<VePhim>();

	public Dao_ThucPham() {
		dstp = new ArrayList<ThucPham>();
	} 

	public int tinhTongThucPham() {
		return dstp.size();
	}
	
//	public int tinhTongVePhim() {
//		return dsvp.size();
//	}

	public ArrayList<ThucPham> layDanhSachThucPham() {

		try {
			Connection con = ConnectDB.getInstance().getConnection();
//			String sql = "select s.maSanPham, s.tenSanPham, s.donGia, t.soLuongTonKho, t.ngaySanXuat, t.hanSuDung, t.nhaCungCap, t.loai from SanPham s"
//					+ "join ThucPham t on s.maSanPham = t.maSanPham";
			String sql = "select * from ThucPham";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maTP = rs.getString(1);
				String tenTP = rs.getString(2);
				LocalDate ngaySanXuat = rs.getDate(3).toLocalDate();
				LocalDate hanSuDung = rs.getDate(4).toLocalDate();
				int soLuongTonKho = rs.getInt(5);
				double donGia = rs.getDouble(6);
				String nhaCungCap = rs.getString(7);
				Boolean loai = rs.getBoolean(8);
				ThucPham tp = new ThucPham(maTP, tenTP, ngaySanXuat, hanSuDung, soLuongTonKho, donGia, nhaCungCap, loai);
				dstp.add(tp);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return dstp;
	}

//	public ArrayList<VePhim> layDanhSachVePhim() {
//
//		try {
//			Connection con = ConnectDB.getInstance().getConnection();
//			String sql = "select s.maSanPham, s.tenSanPham, s.donGia, v.moTa, v.tenPhim, v.maPhong, v.maGhe, v.thoiGianBatDau, v.thoiGianKetThuc from SanPham s"
//					+ "join VePhim v on s.maSanPham = v.maSanPham";
//			Statement statement = con.createStatement();
//			ResultSet rs = statement.executeQuery(sql);
//			while (rs.next()) {
//				String maSP = rs.getString(1);
//				String tenSP = rs.getString(2);
//				double donGia = rs.getDouble(3);
//				String moTa = rs.getString(4);
//				Phim phim = new Phim(rs.getString(5));
//				PhongChieu phongChieu = new PhongChieu(rs.getString(6));
//				Ghe ghe = new Ghe(rs.getString(7));
//				SuatChieu suatChieu = new SuatChieu(rs.getString(8), rs.getString(9));
//				VePhim vp = new VePhim(maSP, tenSP, donGia, moTa, phim, phongChieu, ghe, suatChieu);
//				dssp.add(vp);
//				dsvp.add(vp);
//			}
//		} catch (Exception e) {
//			// TODO: handle exception
//			e.printStackTrace();
//		}
//		return dsvp;
//	}

	public boolean themThucPham(ThucPham tp) {
		Connection con = ConnectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			stmt = con.prepareStatement("insert into " + "ThucPham values(?, ?, ?, ?, ?, ?, ?, ?)");
			stmt.setString(1, tp.getMaThucPham());
			stmt.setString(2, tp.getTenThucPham());
			stmt.setDate(3, Date.valueOf(tp.getNgaySanXuat()));
			stmt.setDate(4, Date.valueOf(tp.getHanSuDung()));
			stmt.setDouble(6, tp.getDonGia());
			stmt.setInt(5, tp.getSoLuongTonKho());
			stmt.setString(7, tp.getNhaCungCap());
			stmt.setBoolean(8, tp.isLoai());
			n = stmt.executeUpdate();
			dstp.add(tp);
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	public boolean themVePhim(VePhim vp) {
//		Connection con = ConnectDB.getInstance().getConnection();
//		PreparedStatement stmt = null;
//		int n = 0;
//		try {
//			stmt = con.prepareStatement(
//					"insert into" + " SanPham values(?, ?, ?)" + "insert into" + " VePhim values(?, ?, ?, ?, ?, ?)");
//			stmt.setString(1, vp.getMaSanPham());
//			stmt.setString(2, vp.getTenSanPham());
//			stmt.setDouble(3, vp.getDonGia());
//			stmt.setString(4, vp.getMoTa());
//			stmt.setString(5, vp.getPhim().getTenPhim());
//			stmt.setString(6, vp.getPhongChieu().getMaPhong());
//			stmt.setString(7, vp.getGhe().getMaGhe());
//			stmt.setString(8, vp.getSuatChieu().getThoiGianBatDau());
//			stmt.setString(9, vp.getSuatChieu().getThoiGianKetThuc());
//			n = stmt.executeUpdate();
//			dssp.add(vp);
//			dsvp.add(vp);
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return n > 0;
//	}

	public boolean capNhatThucPham(ThucPham tp) {
		Connection con = ConnectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		System.err.println(dstp.size());
		System.err.println(dstp.indexOf(tp));
		try {
		    // Prepare the SQL statement for updating the ThucPham table
		    stmt = con.prepareStatement(
		        "UPDATE ThucPham SET TenThucPham=?, Dongia=?, SoLuongTonKho=?, NgaySanSuat=?, HanSuDung=?, NhaCungCap=?, Loai=? WHERE MaThucPham=?"
		    );

		    // Set parameters for the prepared statement
		    stmt.setString(1, tp.getTenThucPham());
		    stmt.setDouble(2, tp.getDonGia());
		    stmt.setInt(3, tp.getSoLuongTonKho());
		    stmt.setDate(4, Date.valueOf(tp.getNgaySanXuat())); // Ensure this method is correct
		    stmt.setDate(5, Date.valueOf(tp.getHanSuDung()));
		    stmt.setString(6, tp.getNhaCungCap());
		    stmt.setBoolean(7, tp.isLoai()); // Assuming Loai is a boolean
		    stmt.setString(8, tp.getMaThucPham());

		    n = stmt.executeUpdate();

		    dstp.set(dstp.indexOf(tp), tp);
		} catch (SQLException e) {
		    e.printStackTrace();
		}
		return n > 0;
	}

//	public boolean capNhatVePhim(VePhim vp) {
//		Connection con = ConnectDB.getInstance().getConnection();
//		PreparedStatement stmt = null;
//		int n = 0;
//		try {
//			stmt = con.prepareStatement("update SanPham set tenSP=?, donGia=? where maSP=?"
//					+ "update SanPham set soLuongTonKho=?, ngaySanXuat=?, hanSuDung=?, nhaCungCap=?, loai=? where maSP=?");
//			stmt.setString(1, vp.getTenSanPham());
//			stmt.setDouble(2, vp.getDonGia());
//			stmt.setString(3, vp.getMaSanPham());
//
//			stmt.setString(4, vp.getMoTa());
//			stmt.setString(5, vp.getPhim().getTenPhim());
//			stmt.setString(6, vp.getPhongChieu().getMaPhong());
//			stmt.setString(7, vp.getGhe().getMaGhe());
//			stmt.setString(8, vp.getSuatChieu().getThoiGianBatDau());
//			stmt.setString(9, vp.getSuatChieu().getThoiGianKetThuc());
//			stmt.setString(10, vp.getMaSanPham());
//			n = stmt.executeUpdate();
//			dssp.set(dssp.indexOf(vp), vp);
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return n > 0;
//	}

	public boolean xoaThucPham(String maThucPham) {
		Connection con = ConnectDB.getInstance().getConnection();
		PreparedStatement stmt = null;
		int n = 0;
		try {
			stmt = con.prepareStatement("delete from ThucPham where MaThucPham = ?");
			stmt.setString(1, maThucPham);
			n = stmt.executeUpdate();
			dstp.removeIf(ph -> ph.getMaThucPham().equals(maThucPham));
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return n > 0;
	}

//	public boolean xoaVePhim(String maSanPham) {
//		Connection con = ConnectDB.getInstance().getConnection();
//		PreparedStatement stmt = null;
//		int n = 0;
//		try {
//			stmt = con.prepareStatement("delete from VePhim where maSP = ?" + "delete from SanPham where maSP = ?");
//			stmt.setString(1, maSanPham);
//			stmt.setString(2, maSanPham);
//			n = stmt.executeUpdate();
//			dssp.removeIf(ph -> ph.getMaSanPham().equals(maSanPham));
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return n > 0;
//	}

	public ArrayList<ThucPham> timThucPhamTheoTen(String tenThucPham) {
		Dao_ThucPham dao = new Dao_ThucPham();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement(
					"select * from ThucPham where TenThucPham LIKE ?");
			stmt.setString(1, tenThucPham+"%");
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maSP = rs.getString(1);
				String tenSP = rs.getString(2);
				LocalDate ngaySanXuat = rs.getDate(3).toLocalDate();
				LocalDate hanSuDung = rs.getDate(4).toLocalDate();
				double donGia = rs.getDouble(6);
				int soLuongTonKho = rs.getInt(5);
				String nhaCungCap = rs.getString(7);
				Boolean loai = rs.getBoolean(8);
				ThucPham tp = new ThucPham(maSP, tenSP, ngaySanXuat, hanSuDung, soLuongTonKho, donGia, nhaCungCap, loai);
				dao.dstp.add(tp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dstp;
	}
	
	public ArrayList<ThucPham> timThucPhamTheoNCC(String nhaCC) {
		Dao_ThucPham dao = new Dao_ThucPham();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			PreparedStatement stmt = con.prepareStatement(
					"select * from ThucPham where NhaCungCap LIKE ?");
			stmt.setString(1, "%"+nhaCC+"%");
			ResultSet rs = stmt.executeQuery();
			while (rs.next()) {
				String maSP = rs.getString(1);
				String tenSP = rs.getString(2);
				LocalDate ngaySanXuat = rs.getDate(3).toLocalDate();
				LocalDate hanSuDung = rs.getDate(4).toLocalDate();
				double donGia = rs.getDouble(6);
				int soLuongTonKho = rs.getInt(5);
				String nhaCungCap = rs.getString(7);
				Boolean loai = rs.getBoolean(8);
				ThucPham tp = new ThucPham(maSP, tenSP, ngaySanXuat, hanSuDung, soLuongTonKho, donGia, nhaCungCap, loai);
				dao.dstp.add(tp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dstp;
	}
	
	public ArrayList<ThucPham> timThucPhamTheoLoai(String loaiTP) throws SQLException {
		Dao_ThucPham dao = new Dao_ThucPham();
		Connection con = ConnectDB.getInstance().getConnection();
		PreparedStatement stmt = con.prepareStatement("Select * from ThucPham where Loai = 0");
//		stmt.setString(1, loaiTP);
		ResultSet rs = stmt.executeQuery();
		if(loaiTP.equals("Đồ ăn")) {
			stmt = con.prepareStatement("Select * from ThucPham where Loai = 1");
//			stmt.setString(1, loaiTP);
			rs = stmt.executeQuery();
		}
		try {	
			while (rs.next()) {
				String maSP = rs.getString(1);
				String tenSP = rs.getString(2);
				LocalDate ngaySanXuat = rs.getDate(3).toLocalDate();
				LocalDate hanSuDung = rs.getDate(4).toLocalDate();
				double donGia = rs.getDouble(6);
				int soLuongTonKho = rs.getInt(5);
				String nhaCungCap = rs.getString(7);
				Boolean loai = rs.getBoolean(8);
				ThucPham tp = new ThucPham(maSP, tenSP, ngaySanXuat, hanSuDung, soLuongTonKho, donGia, nhaCungCap, loai);
				dao.dstp.add(tp);
//				dao.dstp.add(tp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dstp;
	}

//	public ArrayList<VePhim> timVePhimTheoMa(String maSanPham) {
//		Dao_ThucPham dao = new Dao_ThucPham();
//		try {
//			Connection con = ConnectDB.getInstance().getConnection();
//			PreparedStatement stmt = con.prepareStatement(
//					"select s.maSanPham, s.tenSanPham, s.donGia, v.moTa, v.tenPhim, v.maPhong, v.maGhe, v.thoiGianBatDau, v.thoiGianKetThuc from SanPham s"
//							+ "join VePhim v on s.maSanPham = v.maSanPham where s.maSanPham=?");
//			stmt.setString(1, maSanPham);
//			ResultSet rs = stmt.executeQuery();
//			while (rs.next()) {
//				String maSP = rs.getString(1);
//				String tenSP = rs.getString(2);
//				double donGia = rs.getDouble(3);
//				String moTa = rs.getString(4);
//				Phim phim = new Phim(rs.getString(5));
//				PhongChieu phongChieu = new PhongChieu(rs.getString(6));
//				Ghe ghe = new Ghe(rs.getString(7));
//				SuatChieu suatChieu = new SuatChieu(rs.getString(8), rs.getString(9));
//				VePhim vp = new VePhim(maSP, tenSP, donGia, moTa, phim, phongChieu, ghe, suatChieu);
//				dao.dsvp.add(vp);
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return dao.dsvp;
//	}

	public ArrayList<ThucPham> sapXepThucPhamTheoTen() {
		Dao_ThucPham dao = new Dao_ThucPham();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			String sql = "SELECT * FROM ThucPham ORDER BY TenThucPham ASC";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maSP = rs.getString(1);
				String tenSP = rs.getString(2);
				LocalDate ngaySanXuat = rs.getDate(3).toLocalDate();
				LocalDate hanSuDung = rs.getDate(4).toLocalDate();
				double donGia = rs.getDouble(6);
				int soLuongTonKho = rs.getInt(5);
				String nhaCungCap = rs.getString(7);
				Boolean loai = rs.getBoolean(8);
				ThucPham tp = new ThucPham(maSP, tenSP, ngaySanXuat, hanSuDung, soLuongTonKho, donGia, nhaCungCap, loai);
				dao.dstp.add(tp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dstp;
	}
	
	public ArrayList<ThucPham> sapXepThucPhamTheoGia() {
		Dao_ThucPham dao = new Dao_ThucPham();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			String sql = "SELECT * FROM ThucPham ORDER BY Dongia ASC";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maSP = rs.getString(1);
				String tenSP = rs.getString(2);
				LocalDate ngaySanXuat = rs.getDate(3).toLocalDate();
				LocalDate hanSuDung = rs.getDate(4).toLocalDate();
				double donGia = rs.getDouble(6);
				int soLuongTonKho = rs.getInt(5);
				String nhaCungCap = rs.getString(7);
				Boolean loai = rs.getBoolean(8);
				ThucPham tp = new ThucPham(maSP, tenSP, ngaySanXuat, hanSuDung, soLuongTonKho, donGia, nhaCungCap, loai);
				dao.dstp.add(tp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dstp;
	}
	
	public ArrayList<ThucPham> sapXepThucPhamTheoSoLuongTonKho() {
		Dao_ThucPham dao = new Dao_ThucPham();
		try {
			Connection con = ConnectDB.getInstance().getConnection();
			String sql = "SELECT * FROM ThucPham ORDER BY SoLuongTonKho ASC";
			Statement statement = con.createStatement();
			ResultSet rs = statement.executeQuery(sql);
			while (rs.next()) {
				String maSP = rs.getString(1);
				String tenSP = rs.getString(2);
				LocalDate ngaySanXuat = rs.getDate(3).toLocalDate();
				LocalDate hanSuDung = rs.getDate(4).toLocalDate();
				double donGia = rs.getDouble(6);
				int soLuongTonKho = rs.getInt(5);
				String nhaCungCap = rs.getString(7);
				Boolean loai = rs.getBoolean(8);
				ThucPham tp = new ThucPham(maSP, tenSP, ngaySanXuat, hanSuDung, soLuongTonKho, donGia, nhaCungCap, loai);
				dao.dstp.add(tp);
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return dao.dstp;
	}

//	public ArrayList<VePhim> sapXepVePhimTheoMa() {
//		Dao_ThucPham dao = new Dao_ThucPham();
//		try {
//			Connection con = ConnectDB.getInstance().getConnection();
//			String sql = "select s.maSanPham, s.tenSanPham, s.donGia, v.moTa, v.tenPhim, v.maPhong, v.maGhe, v.thoiGianBatDau, v.thoiGianKetThuc from SanPham s"
//					+ "join VePhim v on s.maSanPham = v.maSanPham order by s.maSanPham";
//			Statement statement = con.createStatement();
//			ResultSet rs = statement.executeQuery(sql);
//			while (rs.next()) {
//				String maSP = rs.getString(1);
//				String tenSP = rs.getString(2);
//				double donGia = rs.getDouble(3);
//				String moTa = rs.getString(4);
//				Phim phim = new Phim(rs.getString(5));
//				PhongChieu phongChieu = new PhongChieu(rs.getString(6));
//				Ghe ghe = new Ghe(rs.getString(7));
//				SuatChieu suatChieu = new SuatChieu(rs.getString(8), rs.getString(9));
//				VePhim vp = new VePhim(maSP, tenSP, donGia, moTa, phim, phongChieu, ghe, suatChieu);
//				dao.dsvp.add(vp);
//				;
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return dao.dsvp;
//	}
	
//	public ArrayList<VePhim> sapXepVePhimGia() {
//		Dao_ThucPham dao = new Dao_ThucPham();
//		try {
//			Connection con = ConnectDB.getInstance().getConnection();
//			String sql = "select s.maSanPham, s.tenSanPham, s.donGia, v.moTa, v.tenPhim, v.maPhong, v.maGhe, v.thoiGianBatDau, v.thoiGianKetThuc from SanPham s"
//					+ "join VePhim v on s.maSanPham = v.maSanPham order by s.donGia";
//			Statement statement = con.createStatement();
//			ResultSet rs = statement.executeQuery(sql);
//			while (rs.next()) {
//				String maSP = rs.getString(1);
//				String tenSP = rs.getString(2);
//				double donGia = rs.getDouble(3);
//				String moTa = rs.getString(4);
//				Phim phim = new Phim(rs.getString(5));
//				PhongChieu phongChieu = new PhongChieu(rs.getString(6));
//				Ghe ghe = new Ghe(rs.getString(7));
//				SuatChieu suatChieu = new SuatChieu(rs.getString(8), rs.getString(9));
//				VePhim vp = new VePhim(maSP, tenSP, donGia, moTa, phim, phongChieu, ghe, suatChieu);
//				dao.dsvp.add(vp);
//				;
//			}
//		} catch (SQLException e) {
//			e.printStackTrace();
//		}
//		return dao.dsvp;
//	}
}
