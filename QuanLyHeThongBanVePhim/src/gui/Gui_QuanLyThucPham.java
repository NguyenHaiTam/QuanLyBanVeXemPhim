package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.Date;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.JToolBar;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;
import javax.swing.event.MenuEvent;
import javax.swing.event.MenuListener;
import javax.swing.table.DefaultTableModel;

import com.toedter.calendar.JDateChooser;

import connectDB.ConnectDB;
import dao.Dao_Phim;
import dao.Dao_ThucPham;
import entity.Phim;
import entity.ThucPham;

public class Gui_QuanLyThucPham extends JFrame implements ActionListener, MenuListener,MouseListener {

	private JMenu quanLyMenu;
	private JMenu banHangMenu;
	private JMenu thongKeMenu;
	private JMenu dangXuatMenu;
	private JToolBar toolBar = new JToolBar();
	private JButton btnPhim;
	private JButton btnSuatChieu;
	private JButton btnThucPham;
	private JButton btnKhachHang;
	private JButton btnNhanVien;
	private JButton btnHoaDon;
	private JButton btnVe;
	private JLabel lblTimTheoTen;
	private JTextField txtTimTen;
	private JButton btnTimKiemTen;
	private JLabel lblTimTheoTenNhaCC;
	private JButton btnTimKiemTenNhaCC;
	private JComboBox<String> cboLoai;
	private JButton btnTim;
	private JRadioButton radSapXepTen;
	private JRadioButton radSapXepGia;
	private JRadioButton radSapXepTonKho;
	private JButton btnSapXep;
	private JTextField txtMa;
	private JTextField txtTen;
	private JTextField txtDonGia;
	private JTextField txtSoLuongTonKho;
	private JTextField txtNgaySuDung;
	private JTextField txtHanSuDung;
	private JTextField txtNhaCungCap;
	private JButton btnThem;
	private JButton btnCapNhat;
	private JButton btnXoa;
	private DefaultTableModel tableModel;
	private JTable table;
	private JButton btnTaiKhoan;
	private JDateChooser ngaySuDung;
	private JDateChooser hanSuDung;

	private Dao_ThucPham dstp = new Dao_ThucPham();
	private SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
	private JTextField txtTimTenNhaCC;
	private JComboBox<String> cboLoai1;
	private JButton btnDoanhThu;;

	public Gui_QuanLyThucPham() {
		setTitle("Quản lý thực phẩm");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(new Color(104, 109, 224));

		// Thêm các JMenu
		quanLyMenu = new JMenu("Quản lý");
		banHangMenu = new JMenu("Bán hàng");
		thongKeMenu = new JMenu("Thống kê");
		dangXuatMenu = new JMenu("Đăng xuất");

		quanLyMenu.setPreferredSize(new Dimension(150, 40));
		quanLyMenu.setBorder(new EmptyBorder(0, 45, 0, 50));
		quanLyMenu.setBackground(Color.white);
		quanLyMenu.setForeground(Color.black);
		quanLyMenu.setOpaque(true);

//		banHangMenu.setPreferredSize(new Dimension(150, 40));
//		banHangMenu.setBorder(new EmptyBorder(0, 45, 0, 50));
//		banHangMenu.setForeground(Color.white);

		thongKeMenu.setPreferredSize(new Dimension(150, 40));
		thongKeMenu.setBorder(new EmptyBorder(0, 45, 0, 50));
		thongKeMenu.setForeground(Color.white);

		dangXuatMenu.setPreferredSize(new Dimension(150, 40));
		dangXuatMenu.setBorder(new EmptyBorder(0, 25, 0, 50));
		dangXuatMenu.setForeground(Color.white);
		dangXuatMenu.setIcon(resizeImage("image//dangXuat-icon.jpg", 40, 40));

		menuBar.add(quanLyMenu);
//		menuBar.add(banHangMenu);
		menuBar.add(thongKeMenu);
		menuBar.add(Box.createHorizontalGlue());
		menuBar.add(dangXuatMenu);

		setJMenuBar(menuBar);

		// Tạo JPanel cố định cho các nút điều khiển

		// Thêm các nút điều khiển
		toolBar.add(btnPhim = createControlButton("Phim", "image//movie-icon.png", 40, 40));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnSuatChieu = createControlButton("Suất chiếu", "image//suatChieu-icon.png", 40, 40));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnThucPham = createControlButton("Thực phẩm", "image//bap-icon.png", 40, 40));
		btnThucPham.setBackground(new Color(104, 109, 224));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnKhachHang = createControlButton("Khách hàng", "image//customer-icon.png", 40, 40));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnNhanVien = createControlButton("Nhân viên", "image//employee-icon.png", 40, 40));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnHoaDon = createControlButton("Hóa đơn", "image//hoaDon-icon.png", 40, 40));
		toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
		toolBar.add(btnVe = createControlButton("Vé", "image//ticket-icon.png", 40, 40));

		// Đặt controlPanel ở phía trên cùng (giống như thanh công cụ cố định)
		add(toolBar, BorderLayout.NORTH);

		// Thêm logo Cineplex
		JPanel jpWest = new JPanel();
		Box bWest = Box.createVerticalBox();
		Box bWest1, bWest2, bWest3, bWest4, bWest5, bWest6, bWest7, bWest8, bWest9, bWest10, bWest11;
		bWest.setBackground(Color.lightGray);
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest1 = Box.createHorizontalBox());
		JLabel lblTitle;
		bWest1.add(lblTitle = new JLabel("Tra cứu thực phẩm"));
		lblTitle.setForeground(new Color(104, 109, 224));
		lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest2 = Box.createHorizontalBox());
		bWest2.add(lblTimTheoTen = new JLabel("Tìm kiếm theo tên: "));
		bWest2.add(txtTimTen = new JTextField());
		bWest2.add(btnTimKiemTen = new JButton("Tìm"));
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest3 = Box.createHorizontalBox());
		bWest3.add(lblTimTheoTenNhaCC = new JLabel("Tìm kiếm theo nhà cung cấp: "));
		bWest3.add(txtTimTenNhaCC = new JTextField());
		bWest3.add(btnTimKiemTenNhaCC = new JButton("Tìm"));
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest4 = Box.createHorizontalBox());
		bWest4.add(new JLabel("Tìm kiếm theo loại sản phẩm"));
		bWest.add(Box.createVerticalStrut(5));

		lblTimTheoTen.setPreferredSize(lblTimTheoTenNhaCC.getPreferredSize());

		bWest.add(bWest5 = Box.createHorizontalBox());
		bWest5.add(cboLoai1 = new JComboBox<String>());
		cboLoai1.addItem("Đồ ăn");
		cboLoai1.addItem("Đồ uống");
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest6 = Box.createHorizontalBox());
		bWest6.add(btnTim = new JButton("Tìm"));
		bWest.add(Box.createVerticalStrut(30));

		bWest.add(bWest7 = Box.createHorizontalBox());
		JLabel lblSapXep;
		bWest7.add(lblSapXep = new JLabel("Sắp xếp thực phẩm theo tiêu chí"));
		lblSapXep.setForeground(new Color(104, 109, 224));
		lblSapXep.setFont(new Font("Arial", Font.BOLD, 20));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest8 = Box.createHorizontalBox());
		bWest8.add(radSapXepTen = new JRadioButton("Sắp xếp theo tên thực phẩm"));
		bWest8.add(Box.createHorizontalStrut(100));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest9 = Box.createHorizontalBox());
		bWest9.add(radSapXepGia = new JRadioButton("Sắp xếp theo giá"));
		bWest9.add(Box.createHorizontalStrut(170));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest10 = Box.createHorizontalBox());
		bWest10.add(radSapXepTonKho = new JRadioButton("Sắp xếp theo số lượng tồn kho "));
		bWest10.add(Box.createHorizontalStrut(88));
		ButtonGroup groupSapXep = new ButtonGroup();
		groupSapXep.add(radSapXepTen);
		groupSapXep.add(radSapXepTonKho);
		groupSapXep.add(radSapXepGia);
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest11 = Box.createHorizontalBox());
		bWest11.add(btnSapXep = new JButton("Sắp xếp"));

		jpWest.add(bWest);
		jpWest.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(jpWest, BorderLayout.WEST);

		JPanel jpCenter = new JPanel();
		jpCenter.setBackground(Color.white);
		Box bCenter = Box.createVerticalBox();
		bCenter.setBackground(Color.blue);
		Box bCenter1, bCenter2, bCenter3, bCenter4, bCenter5, bCenter6;
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter1 = Box.createHorizontalBox());
		bCenter1.add(Box.createHorizontalStrut(30));
		JLabel lblMa;
		bCenter1.add(lblMa = new JLabel("Mã thực phẩm: "));
		bCenter1.add(txtMa = new JTextField());
		bCenter1.add(Box.createHorizontalStrut(30));
		JLabel lblTen;
		bCenter1.add(lblTen = new JLabel("Tên thực phẩm: "));
		bCenter1.add(txtTen = new JTextField());
		bCenter.add(Box.createVerticalStrut(30));
		
		bCenter.add(bCenter2 = Box.createHorizontalBox());
		bCenter2.add(Box.createHorizontalStrut(30));
		JLabel lblNgaySuDung;
		bCenter2.add(lblNgaySuDung = new JLabel("Ngày sản xuất: "));
		ngaySuDung = new JDateChooser();
		ngaySuDung.setDateFormatString("dd-MM-yyyy");
		bCenter2.add(ngaySuDung);
		bCenter2.add(Box.createHorizontalStrut(30));
		JLabel lblHanSuDung;
		bCenter2.add(lblHanSuDung = new JLabel("Hạn sử dụng: "));
		hanSuDung = new JDateChooser();
		hanSuDung.setDateFormatString("dd-MM-yyyy");
		bCenter2.add(hanSuDung);
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter3 = Box.createHorizontalBox());
		bCenter3.add(Box.createHorizontalStrut(30));
		JLabel lblDonGia;
		bCenter3.add(lblDonGia = new JLabel("Đơn giá: "));
		bCenter3.add(txtDonGia = new JTextField());
		bCenter3.add(Box.createHorizontalStrut(30));
		JLabel lblSoLuongTonKho;
		bCenter3.add(lblSoLuongTonKho = new JLabel("Số lượng tồn kho: "));
		bCenter3.add(txtSoLuongTonKho = new JTextField());
		bCenter.add(Box.createVerticalStrut(30));

		
		bCenter.add(bCenter4 = Box.createHorizontalBox());
		bCenter4.add(Box.createHorizontalStrut(30));
		JLabel lblNhaCungCap;
		bCenter4.add(lblNhaCungCap = new JLabel("Nhà cung cấp: "));
		bCenter4.add(txtNhaCungCap = new JTextField(38));
		txtNhaCungCap.setMaximumSize(new Dimension(2500, 20));
		bCenter4.add(Box.createHorizontalStrut(30));
		JLabel lblLoaiThucPham;
		bCenter4.add(lblLoaiThucPham = new JLabel("Loại thực phảm: "));
		bCenter4.add(cboLoai = new JComboBox<String>());
		bCenter4.add(cboLoai);
		cboLoai.addItem("Đồ ăn");
		cboLoai.addItem("Đồ uống");
		bCenter.add(Box.createVerticalStrut(30));

		lblDonGia.setPreferredSize(lblMa.getPreferredSize());
		lblNgaySuDung.setPreferredSize(lblMa.getPreferredSize());
		lblNhaCungCap.setPreferredSize(lblMa.getPreferredSize());

		lblTen.setPreferredSize(lblSoLuongTonKho.getPreferredSize());
		lblHanSuDung.setPreferredSize(lblSoLuongTonKho.getPreferredSize());
		lblLoaiThucPham.setPreferredSize(lblSoLuongTonKho.getPreferredSize());

		bCenter.add(bCenter5 = Box.createHorizontalBox());
		bCenter5.add(btnThem = new JButton("Thêm"));
		bCenter5.add(Box.createHorizontalStrut(20));
		bCenter5.add(btnCapNhat = new JButton("Cập nhật"));
		bCenter5.add(Box.createHorizontalStrut(20));
		bCenter5.add(btnXoa = new JButton("Xóa"));
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter6 = Box.createVerticalBox());
		String[] row = { "STT", "Mã thực phẩm", "Tên thực phẩm", "Ngày sản xuất", "Hạn sử dụng", "Đơn giá",
				"Số lượng tồn kho", "Nhà cung cấp", "Loại" };
		tableModel = new DefaultTableModel(row, 0);
		JScrollPane scroll = new JScrollPane();
		scroll.setViewportView(table = new JTable(tableModel));
		table.setAutoCreateRowSorter(true);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_NEXT_COLUMN);
		table.setPreferredScrollableViewportSize(new Dimension(1050, 350));
		bCenter.add(bCenter5 = Box.createHorizontalBox());
		bCenter6.add(Box.createHorizontalStrut(30));
		bCenter6.add(scroll);
		bCenter.add(Box.createVerticalStrut(30));

		jpCenter.add(bCenter);
		add(jpCenter, BorderLayout.CENTER);

		btnPhim.addActionListener(this);
		btnSuatChieu.addActionListener(this);
		btnThucPham.addActionListener(this);
		btnKhachHang.addActionListener(this);
		btnNhanVien.addActionListener(this);
		btnHoaDon.addActionListener(this);
		btnVe.addActionListener(this);

		btnThem.addActionListener(this);
		btnCapNhat.addActionListener(this);
		btnXoa.addActionListener(this);
		btnTimKiemTen.addActionListener(this);
		btnTimKiemTenNhaCC.addActionListener(this);
		btnTim.addActionListener(this);
		btnSapXep.addActionListener(this);

		quanLyMenu.addMenuListener(this);
		banHangMenu.addMenuListener(this);
		thongKeMenu.addMenuListener(this);
		dangXuatMenu.addMenuListener(this);
		
		table.addMouseListener(this);
		
		DocDuLieuDatabaseVaoTable();
	}

	private static void chinhMauMenu(JMenu menu1, JMenu menu2) {
		menu2.setForeground(Color.white);
		menu2.setBackground(new Color(104, 109, 224));
		menu2.setOpaque(true);

		menu1.setBackground(Color.white);
		menu1.setForeground(Color.black);
		menu1.setOpaque(true);
	}

	private static JButton createControlButton(String text, String iconPath, int width, int height) {
		JButton button = new JButton(text);
		ImageIcon icon = new ImageIcon(iconPath);
		Image img = icon.getImage();
		Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
		icon = new ImageIcon(scaledImg);
		button.setIcon(icon); // Đường dẫn tới file icon
		button.setFocusable(false);
		return button;
	}

	private static ImageIcon resizeImage(String iconPath, int width, int height) {
		ImageIcon icon = new ImageIcon(iconPath);
		Image img = icon.getImage();
		Image scaledImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
		icon = new ImageIcon(scaledImg);
		return icon;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		Object o = e.getSource();
		if (o.equals(btnPhim)) {
			new Gui_QuanLyPhim().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnSuatChieu)) {
			new Gui_QuanLySuatChieu().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnThucPham)) {
			new Gui_QuanLyThucPham().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnKhachHang)) {
			new Gui_QuanLyKhachHang().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnNhanVien)) {
			new Gui_QuanLyNhanVien().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnHoaDon)) {
			new Gui_QuanLyHoaDon().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnVe)) {
			new Gui_QuanLyVe().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnDoanhThu)) {
			new Gui_ThongKeDoanhThu().setVisible(true);
			this.setVisible(false);
		}
		if (o.equals(btnThem))
			actionThem();
		if (o.equals(btnCapNhat))
			actionCapNhat();
		if (o.equals(btnXoa))
			actionXoa();
		if (o.equals(btnTimKiemTen))
			actionTimTheoTen();
		if (o.equals(btnTimKiemTenNhaCC))
			actionTimTheoTenNCC();
		if (o.equals(btnTim))
			try {
				actionTimLoaiSP();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
		if (o.equals(btnSapXep))
			actionSapXep();
	}

	private void actionSapXep() {
		// TODO Auto-generated method stub
		if(radSapXepTen.isSelected()) {
			XoaDataTrenModel();
			ArrayList<ThucPham> list = dstp.sapXepThucPhamTheoTen();
			int i = 0;
			for (ThucPham tp : list) {
				String loai = "Đồ uống";
				String sltk = tp.getSoLuongTonKho()+" ml";
				if(tp.isLoai()) {
					loai = "Đồ ăn";
					sltk = tp.getSoLuongTonKho()+" kg";
				}
				tableModel.addRow(new Object[] { i + 1, tp.getMaThucPham(), tp.getTenThucPham(),
						tp.getNgaySanXuat(), tp.getHanSuDung(), tp.getDonGia(), sltk, tp.getNhaCungCap(),
						loai });
				i++;
			}
		}
		if(radSapXepGia.isSelected()) {
			XoaDataTrenModel();
			ArrayList<ThucPham> list = dstp.sapXepThucPhamTheoGia();
			int i = 0;
			for (ThucPham tp : list) {
				String loai = "Đồ uống";
				String sltk = tp.getSoLuongTonKho()+" ml";
				if(tp.isLoai()) {
					loai = "Đồ ăn";
					sltk = tp.getSoLuongTonKho()+" kg";
				}
				tableModel.addRow(new Object[] { i + 1, tp.getMaThucPham(), tp.getTenThucPham(),
						tp.getNgaySanXuat(), tp.getHanSuDung(), tp.getDonGia(), sltk, tp.getNhaCungCap(),
						loai });
			}
		}
		if(radSapXepTonKho.isSelected()) {
			XoaDataTrenModel();
			ArrayList<ThucPham> list = dstp.sapXepThucPhamTheoSoLuongTonKho();
			int i = 0;
			for (ThucPham tp : list) {
				String loai = "Đồ uống";
				String sltk = tp.getSoLuongTonKho()+" ml";
				if(tp.isLoai()) {
					loai = "Đồ ăn";
					sltk = tp.getSoLuongTonKho()+" kg";
				}
				tableModel.addRow(new Object[] { i + 1, tp.getMaThucPham(), tp.getTenThucPham(),
						tp.getNgaySanXuat(), tp.getHanSuDung(), tp.getDonGia(), sltk, tp.getNhaCungCap(),
						loai });
				i++;
			}
		}
	}

	private void actionTimLoaiSP() throws SQLException {
		// TODO Auto-generated method stub
		String timLoai = cboLoai1.getSelectedItem().toString();
		ArrayList<ThucPham> list = dstp.timThucPhamTheoLoai(timLoai);
		if (timLoai.isBlank()) {
			DocDuLieuDatabaseVaoTable();
		} else {
			if (list != null) {
				XoaDataTrenModel();
				int i = 0;
				for (ThucPham tp : list) {
					String loai = "Đồ uống";
					String sltk = tp.getSoLuongTonKho()+" ml";
					if(tp.isLoai()) {
						loai = "Đồ ăn";
						sltk = tp.getSoLuongTonKho()+" kg";
					}
					tableModel.addRow(new Object[] { i + 1, tp.getMaThucPham(), tp.getTenThucPham(),
							tp.getNgaySanXuat(), tp.getHanSuDung(), tp.getDonGia(), sltk, tp.getNhaCungCap(),
							loai });
					i++;
				}
			} else {
				JOptionPane.showMessageDialog(null, "Không tìm thấy.");
				txtTimTen.requestFocus();
				txtTimTen.selectAll();
			}
		}
	}

	private void actionTimTheoTenNCC() {
		// TODO Auto-generated method stub
		String timNhaCungCap = txtTimTenNhaCC.getText().trim();
		ArrayList<ThucPham> list = dstp.timThucPhamTheoNCC(timNhaCungCap);
		if(list.size() > 0) {
			XoaDataTrenModel();
			int i = 1;
			for (ThucPham tp : list) {
				String loai = "Đồ uống";
				String sltk = tp.getSoLuongTonKho()+" ml";
				if(tp.isLoai()) {
					loai = "Đồ ăn";
					sltk = tp.getSoLuongTonKho()+" kg";
				}
				tableModel.addRow(new Object[] { i, tp.getMaThucPham(), tp.getTenThucPham(),
						tp.getNgaySanXuat(), tp.getHanSuDung(), tp.getDonGia(), sltk, tp.getNhaCungCap(),
						loai });
				i++;
			}
			 
		}else {
			JOptionPane.showMessageDialog(null, "Không tìm thấy.");
			txtTimTen.requestFocus();
			txtTimTen.selectAll();
		}
	}

	private void actionTimTheoTen() {
		// TODO Auto-generated method stub
		String timTenTP = txtTimTen.getText().trim();
		ArrayList<ThucPham> list = dstp.timThucPhamTheoTen(timTenTP);
		if(list.size() > 0) {
			XoaDataTrenModel();
			int i = 1;
			for (ThucPham tp : list) {
				String loai = "Đồ uống";
				String sltk = tp.getSoLuongTonKho()+" ml";
				if(tp.isLoai()) {
					loai = "Đồ ăn";
					sltk = tp.getSoLuongTonKho()+" kg";
				}
				tableModel.addRow(new Object[] { i, tp.getMaThucPham(), tp.getTenThucPham(),
						tp.getNgaySanXuat(), tp.getHanSuDung(), tp.getDonGia(), sltk, tp.getNhaCungCap(),
						loai });
				i++;
			}	
		}else {
			JOptionPane.showMessageDialog(null, "Không tìm thấy.");
			txtTimTen.requestFocus();
			txtTimTen.selectAll();
		}
	}

	private void DocDuLieuDatabaseVaoTable() {
		ConnectDB db = ConnectDB.getInstance();
        db.connect();
		ArrayList<ThucPham> list = dstp.layDanhSachThucPham();
		int i = 1;
		for (ThucPham tp : list) {
			String loai = "Đồ uống";
			String sltk = tp.getSoLuongTonKho()+" ml";
			if(tp.isLoai()) {
				loai = "Đồ ăn";
				sltk = tp.getSoLuongTonKho()+" kg";
			}
			tableModel.addRow(new Object[] { i, tp.getMaThucPham(), tp.getTenThucPham(),
					tp.getNgaySanXuat(), tp.getHanSuDung(), tp.getDonGia(), sltk, tp.getNhaCungCap(),
					loai });
			i++;
		}
		table.setModel(tableModel);
	}

	public void XoaDataTrenModel() {
		DefaultTableModel dtm = (DefaultTableModel) table.getModel();
		dtm.getDataVector().removeAllElements();
	}

	private void actionXoa() {
		// TODO Auto-generated method stub
		int row = table.getSelectedRow();
		if (row != -1) {
			String maThucPham = (String) table.getModel().getValueAt(row, 1);
			int hoiNhac = JOptionPane.showConfirmDialog(this, "Bạn có thật sự muốn xóa? ", "Chú ý",
					JOptionPane.YES_NO_OPTION);
			if (hoiNhac == JOptionPane.YES_OPTION)
				if (dstp.xoaThucPham(maThucPham)) {
					tableModel.removeRow(row);
				}
		}
	}

	private void actionCapNhat() {
		// TODO Auto-generated method stub
		int row = table.getSelectedRow();
		ThucPham tp = taoThucPhamMoi();
		if (row >= 0) {
			if (dstp.capNhatThucPham(tp)) {
				String sltk = txtSoLuongTonKho.getText().trim()+" kg";
				if(!tp.isLoai()) {
					sltk = txtSoLuongTonKho.getText().trim()+" ml";
				}
				table.setValueAt(txtTen.getText(), row, 2);
				String ngaySanXuatFormatted = dateFormat.format(ngaySuDung.getDate());
	            String hanSuDungFormatted = dateFormat.format(hanSuDung.getDate());
	            
				table.setValueAt(ngaySanXuatFormatted, row, 3);
				table.setValueAt(hanSuDungFormatted, row, 4);
				table.setValueAt(Double.parseDouble(txtDonGia.getText().trim()), row, 5);
				table.setValueAt(sltk, row, 6);
				table.setValueAt(txtNhaCungCap.getText(), row, 7);
				table.setValueAt(cboLoai.getSelectedItem().toString(), row, 8);
				JOptionPane.showMessageDialog(null, "Cập nhật thành công.");
				actionXoaTrang();
			}
		}
	}

	private void actionThem() {
		// TODO Auto-generated method stub
		if (kiemTraDuLieu()) {
			ThucPham tp = taoThucPhamMoi();
			
			if (dstp.themThucPham(tp)) {
				String loai = "Đồ ăn";
				String sltk = tp.getSoLuongTonKho()+" kg";
				if(!tp.isLoai()) {
					loai = "Đồ uống";
					sltk = tp.getSoLuongTonKho()+" ml";
				}
				tableModel.addRow(new Object[] { dstp.tinhTongThucPham() + 1, tp.getMaThucPham(), tp.getTenThucPham(),
						tp.getNgaySanXuat(), tp.getHanSuDung(), tp.getDonGia(), sltk, tp.getNhaCungCap(),
						loai });
				actionXoaTrang();
			} else {
				JOptionPane.showMessageDialog(null, "Trùng mã sản phẩm.");
				txtMa.requestFocus();
				txtMa.selectAll();
			}
		}
	}

	private void actionXoaTrang() {
		// TODO Auto-generated method stub
		txtMa.setText("");
		txtTen.setText("");
		txtNhaCungCap.setText("");
		txtDonGia.setText("");
		ngaySuDung.setDate(null);
		hanSuDung.setDate(null);
		txtSoLuongTonKho.setText("");
		cboLoai.setSelectedIndex(0);
	}

	private ThucPham taoThucPhamMoi() {
		String maThucPham = txtMa.getText().trim();
		String tenThucPham = txtTen.getText().trim();
		double donGia = Double.parseDouble(txtDonGia.getText().trim());
		int soLuongTonKho = Integer.parseInt(txtSoLuongTonKho.getText().trim());
		LocalDate ngaySD = ngaySuDung.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		LocalDate hanSD = hanSuDung.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		String nhaCungCap = txtNhaCungCap.getText().trim();
		String loaiThucPham = (String) cboLoai.getSelectedItem();
		boolean loai = false;
		if(loaiThucPham.equals("Đồ ăn")) {
			loai = true;
		}
		return new ThucPham(maThucPham, tenThucPham, ngaySD, hanSD, soLuongTonKho, donGia, nhaCungCap, loai);
	}

	private boolean kiemTraDuLieu() {
		String maThucPham = txtMa.getText().trim();
		String tenThucPham = txtTen.getText().trim();
		double donGia;
		int soLuongTonKho;
		LocalDate ngaySD = ngaySuDung.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		LocalDate hanSD = hanSuDung.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		String nhaCungCap = txtNhaCungCap.getText().trim();
		
		if(!maThucPham.matches("(TP){1}[0-9]{5}")) {
			JOptionPane.showMessageDialog(null, "Mã thực phẩm có dạng TP theo sau 5 số");
			txtMa.selectAll();
			txtMa.requestFocus();
			return false;
		}
		
		if(!tenThucPham.matches("[\\w\\s]+")) {
			JOptionPane.showMessageDialog(null, "Tên thực phẩm không chứa ký tự đặc biệt.");
			txtTen.selectAll();
			txtTen.requestFocus();
			return false;
		}
		
		try {
			if(txtDonGia.getText().trim().isBlank()) {
				JOptionPane.showMessageDialog(null, "Đơn giá không được rỗng.");
				txtDonGia.selectAll();
				txtDonGia.requestFocus();
				return false;
			}
			else {
				donGia = Double.parseDouble(txtDonGia.getText().trim());
				if(donGia<50000) {
					JOptionPane.showMessageDialog(null, "Đơn giá không bé hơn 50000.");
					txtDonGia.selectAll();
					txtDonGia.requestFocus();
					return false;
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
			JOptionPane.showMessageDialog(null, "Đơn giá phải là số.");
			txtDonGia.selectAll();
			txtDonGia.requestFocus();
		}
		
		try {
			if(txtSoLuongTonKho.getText().trim().isBlank()) {
				JOptionPane.showMessageDialog(null, "Số lượng tồn kho không được rỗng.");
				txtSoLuongTonKho.selectAll();
				txtSoLuongTonKho.requestFocus();
				return false;
			}
			else {
				soLuongTonKho = Integer.parseInt(txtSoLuongTonKho.getText().trim());
				if(soLuongTonKho<0) {
					JOptionPane.showMessageDialog(null, "Số lượng tồn kho không được âm.");
					txtSoLuongTonKho.selectAll();
					txtSoLuongTonKho.requestFocus();
					return false;
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
			JOptionPane.showMessageDialog(null, "Số lượng tồn kho phải là số.");
			txtSoLuongTonKho.selectAll();
			txtSoLuongTonKho.requestFocus();
		}
		
		if (ngaySuDung.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate() == null) {
			JOptionPane.showMessageDialog(null, "Ngày sản xuất không được rỗng.");
			return false;
		} else {
			ngaySD = ngaySuDung.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			if (hanSuDung.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate() == null) {
				JOptionPane.showMessageDialog(null, "Hạn sử dụng không được rỗng.");
				return false;
			} else {
				hanSD = hanSuDung.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
				if (ngaySD.isAfter(hanSD)) {
					JOptionPane.showMessageDialog(null, "Ngày sản xuất phải trước hạn sử dụng.");
					return false;
				}
			}
		}
		
		if(!nhaCungCap.matches("[\\w\\s]+")) {
			JOptionPane.showMessageDialog(null, "Nhà cung cấp không chứa ký tự đặc biệt.");
			txtNhaCungCap.selectAll();
			txtNhaCungCap.requestFocus();
			return false;
		}
		
		return true;
	}

	@Override
	public void menuSelected(MenuEvent e) {
		// TODO Auto-generated method stub
		JMenu sourceMenu = (JMenu) e.getSource();
		toolBar.removeAll();
		if (sourceMenu.getText().equals("Quản lý")) {
			chinhMauMenu(quanLyMenu, thongKeMenu);
			toolBar.add(btnPhim = createControlButton("Phim", "image//movie-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnSuatChieu = createControlButton("Suất chiếu", "image//suatChieu-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnThucPham = createControlButton("Thực phẩm", "image//bap-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnKhachHang = createControlButton("Khách hàng", "image//customer-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnNhanVien = createControlButton("Nhân viên", "image//employee-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnHoaDon = createControlButton("Hóa đơn", "image//hoaDon-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
			toolBar.add(btnVe = createControlButton("Vé", "image//ticket-icon.png", 40, 40));

			toolBar.revalidate();
			toolBar.repaint();

			btnPhim.addActionListener(this);
			btnSuatChieu.addActionListener(this);
			btnThucPham.addActionListener(this);
			btnKhachHang.addActionListener(this);
			btnNhanVien.addActionListener(this);
			btnHoaDon.addActionListener(this);
			btnVe.addActionListener(this);
		}
//		if (sourceMenu.getText().equals("Bán hàng")) {
//			chinhMauMenu(banHangMenu, thongKeMenu, quanLyMenu);
//			toolBar.add(btnPhim = createControlButton("Phim", "image//movie-icon.png", 40, 40));
//			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
//			toolBar.add(createControlButton("Suất chiếu", "image//suatChieu-icon.png", 40, 40));
//			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
//
//			toolBar.revalidate();
//			toolBar.repaint();
//
//			btnPhim.addActionListener(this);
//		}
		if (sourceMenu.getText().equals("Thống kê")) {
			chinhMauMenu(thongKeMenu, quanLyMenu);
			toolBar.add(btnDoanhThu = createControlButton("Doanh thu", "image//doanhthu-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
//			toolBar.add(btnSanPham = createControlButton("Sản phẩm", "image//sanpham-icon.png", 40, 40));
//			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
//			toolBar.add(btnKhachHang = createControlButton("Khách hàng", "image//customer-icon.png", 40, 40));
//			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));

			toolBar.revalidate();
			toolBar.repaint();

			btnDoanhThu.addActionListener(this);
//			btnSanPham.addActionListener(this);
//			btnKhachHang.addActionListener(this);
		}
		if (sourceMenu.getText().equals("Đăng xuất")) {
			new Gui_DangNhap().setVisible(true);
			this.setVisible(false);
		}
	}

	@Override
	public void menuDeselected(MenuEvent e) {
		// TODO Auto-generated method stub

	}

	@Override
	public void menuCanceled(MenuEvent e) {
		// TODO Auto-generated method stub

	}

	public static void main(String[] args) {
		new Gui_QuanLyThucPham().setVisible(true);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		int row = table.getSelectedRow();
	    // Thiết lập giá trị cho các trường
	    txtMa.setText(table.getValueAt(row, 1).toString());
	    txtTen.setText(table.getValueAt(row, 2).toString());
		ngaySuDung.setDate(Date.valueOf(tableModel.getValueAt(row, 3).toString()));
		hanSuDung.setDate(Date.valueOf(tableModel.getValueAt(row, 4).toString()));
	    txtDonGia.setText(table.getValueAt(row, 5).toString());
	    txtSoLuongTonKho.setText(table.getValueAt(row, 6).toString());
	    txtNhaCungCap.setText(table.getValueAt(row, 7).toString());
	    if(table.getValueAt(row, 8).equals("Đồ ăn")) {
	    	cboLoai.setSelectedItem("Đồ ăn");
	    }else if(table.getValueAt(row, 8).equals("Đồ uống")) {
	    	cboLoai.setSelectedItem("Đồ uống");
	    }
	    
		
	}

	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}
}
