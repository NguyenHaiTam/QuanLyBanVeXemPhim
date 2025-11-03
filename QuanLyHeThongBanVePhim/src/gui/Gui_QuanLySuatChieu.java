package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.sql.Date;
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
import dao.Dao_PhongChieu;
import dao.Dao_SuatChieu;
import entity.*;

public class Gui_QuanLySuatChieu extends JFrame implements ActionListener, MenuListener, MouseListener {
	private JToolBar toolBar = new JToolBar();
	private JMenu quanLyMenu;
	private JMenu banHangMenu;
	private JMenu thongKeMenu;
	private JMenu dangXuatMenu;
	private JButton btnPhim;
	private JButton btnSuatChieu;
	private JButton btnThucPham;
	private JButton btnKhachHang;
	private JButton btnNhanVien;
	private JButton btnHoaDon;
	private JButton btnVe;
	private JLabel lblTimTheoMaSuatChieu;
	private JTextField txtTimMa;
	private JButton btnTimKiemMa;
	private JLabel lblTimTenPhim;
	private JTextField txtTimTenPhim;
	private JButton btnTimTenPhim;
	private JLabel lblTrangThai;
	private JComboBox<String> cboTrangThai;
	private JButton btnTim;
	private JDateChooser dateChooserTuNgay;
	private JDateChooser dateChooserDenNgay;
	private JRadioButton radSapXepTen;
	private JRadioButton radSapXepTheoTGChieu;
	private JRadioButton radSapXepSoGhe;
	private JButton btnSapXep;
	private DefaultTableModel tableModel;
	private JTable table;
	private AbstractButton btnTaiKhoan;
	private JButton btnThem;
	private JButton btnCapNhat;
	private JButton btnXoa;
	private JButton btnXoaRong;
	private JTextField txtMa;
	private JTextField txtHinhThucChieu;
	private JTextField txtThoiGianBatDau;
	private JTextField txtThoiGianKetThuc;
	private JTextField txtSoGheTrong;
	private JRadioButton radChuaChieu;
	private JRadioButton radDangChieu;
	private JRadioButton radDaChieu;
	private JComboBox<String> cboMaPhim;
	private JComboBox<String> cboMaPhongChieu;
	private JDateChooser ngayKhoiChieu;

	private Dao_SuatChieu dssc = new Dao_SuatChieu();
	private Dao_Phim dsp = new Dao_Phim();
	private Dao_PhongChieu dspc = new Dao_PhongChieu();
	private JLabel lblTimTheoMaPhong;
	private JTextField txtTimMaPhong;
	private JButton btnTimKiemMaPhong;
	private JButton btnDoanhThu;

	public Gui_QuanLySuatChieu() {
		setTitle("Quản lý phim");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(new Color(104, 109, 224));

		// Thêm các JMenu
		quanLyMenu = new JMenu("Quản lý");
//		banHangMenu = new JMenu("Bán hàng");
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
		btnSuatChieu.setBackground(new Color(104, 109, 224));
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

		// Đặt controlPanel ở phía trên cùng (giống như thanh công cụ cố định)
		add(toolBar, BorderLayout.NORTH);

		// Thêm logo Cineplex
		JPanel jpWest = new JPanel();
		Box bWest = Box.createVerticalBox();
		Box bWest1, bWest2, bWest3, bWest4, bWest5, bWest6, bWest7, bWest8, bWest9, bWest10, bWest11, bWest12, bWest13;
		bWest.setBackground(Color.lightGray);
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest1 = Box.createHorizontalBox());
		JLabel lblTitle;
		bWest1.add(lblTitle = new JLabel("Tra cứu suất chiếu"));
		lblTitle.setForeground(new Color(104, 109, 224));
		lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest2 = Box.createHorizontalBox());
		bWest2.add(lblTimTheoMaPhong = new JLabel("Tìm kiếm theo mã phòng:  "));
		bWest2.add(txtTimMaPhong = new JTextField());
		bWest2.add(btnTimKiemMaPhong = new JButton("Tìm"));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest3 = Box.createHorizontalBox());
		bWest3.add(lblTimTenPhim = new JLabel("Tìm kiếm theo tên phim: "));
		bWest3.add(txtTimTenPhim = new JTextField());
		bWest3.add(btnTimTenPhim = new JButton("Tìm"));
		bWest.add(Box.createVerticalStrut(20));

		lblTimTenPhim.setPreferredSize(lblTimTheoMaPhong.getPreferredSize());

		bWest.add(bWest4 = Box.createHorizontalBox());
		bWest4.add(lblTrangThai = new JLabel("Tìm kiếm theo trạng thái suất chiếu"));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest5 = Box.createHorizontalBox());
		bWest5.add(cboTrangThai = new JComboBox<String>());
		cboTrangThai.addItem("Sắp chiếu");
		cboTrangThai.addItem("Đang chiếu");
//		cboTrangThai.addItem("Đã chiếu");
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest6 = Box.createHorizontalBox());
		bWest6.add(btnTim = new JButton("Tìm"));
		bWest.add(Box.createVerticalStrut(30));

		bWest.add(bWest7 = Box.createHorizontalBox());
		JLabel lblNgayBatDau;
		bWest7.add(lblNgayBatDau = new JLabel("Từ ngày: "));
		dateChooserTuNgay = new JDateChooser();
		dateChooserTuNgay.setDateFormatString("dd-MM-yyyy");
		bWest7.add(dateChooserTuNgay);
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest8 = Box.createHorizontalBox());
		JLabel lblNgayKetThuc;
		bWest8.add(lblNgayKetThuc = new JLabel("Đến ngày: "));
		dateChooserDenNgay = new JDateChooser();
		dateChooserDenNgay.setDateFormatString("dd-MM-yyyy");
		bWest8.add(dateChooserDenNgay);
		bWest.add(Box.createVerticalStrut(10));

		lblNgayBatDau.setPreferredSize(lblNgayKetThuc.getPreferredSize());

		bWest.add(bWest9 = Box.createHorizontalBox());
		JLabel lblSapXep;
		bWest9.add(lblSapXep = new JLabel("Sắp xếp suất chiếu theo tiêu chí"));
		lblSapXep.setForeground(new Color(104, 109, 224));
		lblSapXep.setFont(new Font("Arial", Font.BOLD, 20));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest10 = Box.createHorizontalBox());
		bWest10.add(radSapXepTen = new JRadioButton("Sắp xếp theo tên"));
		bWest10.add(Box.createHorizontalStrut(154));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest11 = Box.createHorizontalBox());
		bWest11.add(radSapXepTheoTGChieu = new JRadioButton("Sắp xếp theo thời gian chiếu"));
		bWest11.add(Box.createHorizontalStrut(90));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest12 = Box.createHorizontalBox());
		bWest12.add(radSapXepSoGhe = new JRadioButton("Sắp xếp theo số ghế"));
		bWest12.add(Box.createHorizontalStrut(135));
		ButtonGroup groupSapXep = new ButtonGroup();
		groupSapXep.add(radSapXepTen);
		groupSapXep.add(radSapXepTheoTGChieu);
		groupSapXep.add(radSapXepSoGhe);
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest13 = Box.createHorizontalBox());
		bWest13.add(btnSapXep = new JButton("Sắp xếp"));

//		lblNgayBatDau.setPreferredSize(lblNgayKetThuc.getPreferredSize());

		jpWest.add(bWest);
		jpWest.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(jpWest, BorderLayout.WEST);

		JPanel jpCenter = new JPanel();
		jpCenter.setBackground(Color.white);
		Box bCenter = Box.createVerticalBox();
//		bCenter.setBackground(Color.blue);
		Box bCenter1, bCenter2, bCenter3, bCenter4, bCenter5, bCenter6;
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter1 = Box.createHorizontalBox());
		bCenter1.add(Box.createHorizontalStrut(30));
		JLabel lblMa;
		bCenter1.add(lblMa = new JLabel("Mã suất chiếu: "));
		bCenter1.add(txtMa = new JTextField());
		bCenter1.add(Box.createHorizontalStrut(30));
		JLabel lblHinhThucChieu;
		bCenter1.add(lblHinhThucChieu = new JLabel("Hình thức chiếu: "));
		bCenter1.add(txtHinhThucChieu = new JTextField());
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter2 = Box.createHorizontalBox());
		bCenter2.add(Box.createHorizontalStrut(30));
		JLabel lblThoiGianBatDau;
		bCenter2.add(lblThoiGianBatDau = new JLabel("Ngày khởi chiếu: "));
		ngayKhoiChieu = new JDateChooser();
		ngayKhoiChieu.setDateFormatString("yyyy-MM-dd");
		ngayKhoiChieu.setPreferredSize(new Dimension(10, 5));
		bCenter2.add(ngayKhoiChieu);
		bCenter2.add(Box.createHorizontalStrut(30));
		JLabel lblThoiGianKetThuc;
		bCenter2.add(lblThoiGianKetThuc = new JLabel("Thời gian bắt đầu: "));
		bCenter2.add(txtThoiGianBatDau = new JTextField());
		bCenter.add(Box.createVerticalStrut(30));

//		bCenter.add(bCenter3 = Box.createHorizontalBox());
//		bCenter3.add(Box.createHorizontalStrut(30));
//		JLabel lblSoGheTrong; 
//		bCenter3.add(lblSoGheTrong = new JLabel("Số ghế trống: "));
//		bCenter3.add(txtSoGheTrong = new JTextField(50));
//		txtSoGheTrong.setMaximumSize(new Dimension(2600,20));
//		bCenter3.add(Box.createHorizontalStrut(30));
//		JLabel lblTrangThai;
//		bCenter3.add(lblTrangThai = new JLabel("Trạng thái: "));
//		bCenter3.add(radChuaChieu = new JRadioButton("Chưa chiếu"));
//		bCenter3.add(Box.createHorizontalStrut(30));
//		bCenter3.add(radDangChieu = new JRadioButton("Đang chiếu"));
//		bCenter3.add(Box.createHorizontalStrut(30));
//		bCenter3.add(radDaChieu = new JRadioButton("Đã chiếu"));
//		bCenter3.add(Box.createHorizontalStrut(320));
//		ButtonGroup group1 = new ButtonGroup();
//		group1.add(radChuaChieu);
//		group1.add(radDangChieu);
//		group1.add(radDaChieu);
//		bCenter.add(Box.createVerticalStrut(30));
//
		bCenter.add(bCenter4 = Box.createHorizontalBox());
		bCenter4.add(Box.createHorizontalStrut(30));
		JLabel lblMaPhim;
		bCenter4.add(lblMaPhim = new JLabel("Mã phim: "));
		bCenter4.add(cboMaPhim = new JComboBox<String>());
		bCenter4.add(Box.createHorizontalStrut(30));
		JLabel lblMaPhongChieu;
		bCenter4.add(lblMaPhongChieu = new JLabel("Mã phòng chiếu: "));
		bCenter4.add(cboMaPhongChieu = new JComboBox<String>());
		bCenter.add(Box.createVerticalStrut(30));

		lblMa.setPreferredSize(lblThoiGianBatDau.getPreferredSize());
//		lblSoGheTrong.setPreferredSize(lblThoiGianBatDau.getPreferredSize());
		lblMaPhim.setPreferredSize(lblThoiGianBatDau.getPreferredSize());

		lblHinhThucChieu.setPreferredSize(lblThoiGianKetThuc.getPreferredSize());
		lblMaPhongChieu.setPreferredSize(lblThoiGianKetThuc.getPreferredSize());
		lblTrangThai.setPreferredSize(lblThoiGianKetThuc.getPreferredSize());

		bCenter.add(bCenter5 = Box.createHorizontalBox());
		bCenter5.add(btnThem = new JButton("Thêm"));
		bCenter5.add(Box.createHorizontalStrut(20));
		bCenter5.add(btnCapNhat = new JButton("Cập nhật"));
		bCenter5.add(Box.createHorizontalStrut(20));
		bCenter5.add(btnXoa = new JButton("Xóa"));
		bCenter5.add(Box.createHorizontalStrut(20));
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter6 = Box.createVerticalBox());
		String[] row = { "STT", "Mã suất chiếu", "Mã phim", "Mã phòng chiếu", "Tên phim", "Ngày khởi chiếu",
				"Hình thức chiếu", "Thời gian bắt đầu", "Thời lượng", "Số ghế trống", "Trạng thái" };
		tableModel = new DefaultTableModel(row, 0);
		JScrollPane scroll = new JScrollPane();
		scroll.setViewportView(table = new JTable(tableModel));
		table.setAutoCreateRowSorter(true);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_NEXT_COLUMN);
		table.setPreferredScrollableViewportSize(new Dimension(1050, 350));
//		bCenter.add(bCenter6 = Box.createHorizontalBox());
		bCenter6.add(Box.createHorizontalStrut(30));
		bCenter6.add(scroll);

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
		btnTimKiemMaPhong.addActionListener(this);
		btnTimTenPhim.addActionListener(this);
		btnTim.addActionListener(this);
		btnSapXep.addActionListener(this);

		quanLyMenu.addMenuListener(this);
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
		if (o.equals(btnTimKiemMaPhong))
			actionTimTheoMaPhong();
		if (o.equals(btnTimTenPhim))
			actionTimKiemTenPhim();
		if (o.equals(btnTim))
			actionTimKiemTrangThai();
	}

	private void actionTimKiemTrangThai() {
		// TODO Auto-generated method stub

	}

	private void actionTimKiemTenPhim() {
		// TODO Auto-generated method stub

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
		new Gui_QuanLySuatChieu().setVisible(true);
	}

	private void DocDuLieuDatabaseVaoTable() {
		ConnectDB db = ConnectDB.getInstance();
		db.connect();
		ArrayList<Phim> list_dsp = dsp.layDanhSachPhim();
		ArrayList<PhongChieu> list_dspc = dspc.layDanhSachPhongChieu();
		for (int i = 0; i < list_dsp.size(); i++) {
			cboMaPhim.addItem(list_dsp.get(i).getMaPhim());
		}
		for (int i = 0; i < list_dspc.size(); i++) {
			cboMaPhongChieu.addItem(list_dspc.get(i).getMaPhong());
		}
//		Dao_Phim dsp = new Dao_Phim();
		ArrayList<SuatChieu> list = dssc.layDanhSachSuatChieu();
		int i = 1;
		String trangThai = "";
		for (SuatChieu sc : list) {
			if (sc.isTrangThai()) {
				trangThai = "Đang chiếu";
			}
			if (!sc.isTrangThai()) {
				trangThai = "Sắp chiếu";
			}
			tableModel.addRow(new Object[] { i, sc.getMaSuatChieu(), sc.getPhim().getMaPhim(),
					sc.getPhongChieu().getMaPhong(), sc.getPhim().getTenPhim(), sc.getNgayKhoiChieu(),
					sc.getHinhThucChieu(), sc.getThoiGianBatDau(), sc.getPhim().getThoiLuong(),
					sc.getPhongChieu().getSoGheTrong(), trangThai });
			i++;
		}
		table.setModel(tableModel);
//		db.disconnect();
	}

	public void XoaDataTrenModel() {
		DefaultTableModel dtm = (DefaultTableModel) table.getModel();
		dtm.getDataVector().removeAllElements();
	}

	private void actionThem() {
		ConnectDB db = ConnectDB.getInstance();
		db.connect();
		// TODO Auto-generated method stub
		Dao_SuatChieu sc = new Dao_SuatChieu();
		ArrayList<SuatChieu> list = sc.layDanhSachSuatChieu();
//        for (SuatChieu suatChieu : list) {
//			System.err.println(suatChieu.getMaSuatChieu());
//		}
		if (kiemTraDuLieu()) {
			SuatChieu suatchieu = taoSuatChieuMoi();

//			System.err.println(list.size());
			for (SuatChieu suatChieu2 : list) {
				if (suatChieu2.getNgayKhoiChieu().equals(suatchieu.getNgayKhoiChieu())) {
					// Kiểm tra phòng chiếu
					if (suatChieu2.getPhongChieu().getMaPhong().equals(suatchieu.getPhongChieu().getMaPhong())) {
						// Kiểm tra giờ chiếu
						int thoiLuongPhimDaCo = suatChieu2.getPhim().getThoiLuong();
						String[] startParts = suatChieu2.getThoiGianBatDau().split(":");
						int gioBatDauPhimDaCo = Integer.parseInt(startParts[0]);
						int phutBatDauPhimDaCo = Integer.parseInt(startParts[1]);

						// Tính toán thời gian kết thúc
						int thoiGianKetThucPhimDaCo = (gioBatDauPhimDaCo * 60 + phutBatDauPhimDaCo) + thoiLuongPhimDaCo
								+ 30; // Thêm 30 phút
						int gioKetThucPhimDaCo = thoiGianKetThucPhimDaCo / 60;
						int phutKetThucPhimDaCo = thoiGianKetThucPhimDaCo % 60;

						// Kiểm tra xem giờ chiếu mới có xung đột với giờ đã có không
						int thoiLuongPhimThem = suatchieu.getPhim().getThoiLuong();
						String[] startParts2 = suatchieu.getThoiGianBatDau().split(":");
						int gioBatDauPhimThem = Integer.parseInt(startParts2[0]);
						int phutBatDauPhimThem = Integer.parseInt(startParts2[1]);

						// Tính toán thời gian kết thúc
						int thoiGianKetThucPhimThem = (gioBatDauPhimThem * 60 + phutBatDauPhimThem) + thoiLuongPhimThem
								+ 30; // Thêm 30 phút
						int gioKetThucPhimThem = thoiGianKetThucPhimThem / 60;
						int phutKetThucPhimThem = thoiGianKetThucPhimThem % 60;
						if (thoiGianKetThucPhimThem > thoiGianKetThucPhimDaCo - thoiLuongPhimDaCo - 30
								&& thoiGianKetThucPhimThem <= thoiGianKetThucPhimDaCo) {
							JOptionPane.showMessageDialog(null,
									"Đã có phim từ khung giờ " + suatChieu2.getThoiGianBatDau() + " đến "
											+ String.format("%02d:%02d", gioKetThucPhimDaCo, phutKetThucPhimDaCo));
							txtThoiGianBatDau.selectAll();
							txtThoiGianBatDau.requestFocus();
							return;
						}

					}
				}
			}
			String trangThai = "";
			if (suatchieu.isTrangThai()) {
				trangThai = "Đang chiếu";
			}
			if (!suatchieu.isTrangThai()) {
				trangThai = "Sắp chiếu";
			}
//			System.err.println(list.size());
			if (sc.themSuatChieu(suatchieu)) {
				tableModel.addRow(new Object[] { sc.tinhTongSuatChieu() + 1, suatchieu.getMaSuatChieu(),
						suatchieu.getPhim().getMaPhim(), suatchieu.getPhongChieu().getMaPhong(),
						suatchieu.getPhim().getTenPhim(), suatchieu.getNgayKhoiChieu(), suatchieu.getHinhThucChieu(),
						suatchieu.getThoiGianBatDau(), suatchieu.getPhim().getThoiLuong(),
						suatchieu.getPhongChieu().getSoGheTrong(), trangThai });
				actionXoaTrang();

			} else {
				JOptionPane.showMessageDialog(null, "Trùng mã phim.");
				txtMa.requestFocus();
				txtMa.selectAll();
			}
		}

	}

	private boolean kiemTraDuLieu() {
		// TODO Auto-generated method stub
		String maSuatChieu = txtMa.getText().trim();
		String hinhThucChieu = txtHinhThucChieu.getText().trim();
		LocalDate ngayKC = null;
		String thoiGianBatDau = txtThoiGianBatDau.getText().trim();

		if (!maSuatChieu.matches("(SC){1}[0-9]{6}")) {
			JOptionPane.showMessageDialog(null, "Mã suất chiếu có dạng SC theo sau 6 số.");
			txtMa.selectAll();
			txtMa.requestFocus();
			return false;
		}

		if (!hinhThucChieu.equals("") && !hinhThucChieu.equals("2D") && !hinhThucChieu.equals("3D")) {
			JOptionPane.showMessageDialog(null, "Hình thức chiếu chỉ có thể là rỗng, '2D' hoặc '3D'.");
			txtHinhThucChieu.selectAll();
			txtHinhThucChieu.requestFocus();
			return false;
		}

		if (ngayKhoiChieu.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate() == null) {
			JOptionPane.showMessageDialog(null, "Ngày khởi chiếu không được rỗng.");
			return false;
		} else {
			ngayKC = ngayKhoiChieu.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			ConnectDB db = ConnectDB.getInstance();
			db.connect();
			ArrayList<Phim> list_dsp = dsp.layDanhSachPhim();
			Phim p = null;
			String maPhim = (String) cboMaPhim.getSelectedItem();
			for (int i = 0; i < list_dsp.size(); i++) {
				if (list_dsp.get(i).getMaPhim().equals(maPhim)) {
					p = list_dsp.get(i);
				}
			}
			if (ngayKC.isBefore(p.getNgayKhoiChieu())) {
				JOptionPane.showMessageDialog(null, "Ngày khởi chiếu sau ngày " + p.getNgayKhoiChieu());
				return false;
			}
		}

		if (!thoiGianBatDau.matches("^(\\d{1,2}):(\\d{2})$")) {
			JOptionPane.showMessageDialog(null, "Thời gian bắt đầu phải theo định dạng giờ:phút");
			txtThoiGianBatDau.selectAll();
			txtThoiGianBatDau.requestFocus();
			return false;
		}
		String[] parts = thoiGianBatDau.split(":");
		int gio = Integer.parseInt(parts[0]);
		int phut = Integer.parseInt(parts[1]);

		if (gio < 0 || gio > 23 || phut < 0 || phut > 59) {
			JOptionPane.showMessageDialog(null, "Giờ phải nằm trong khoảng 0-23 và phút phải nằm trong khoảng 0-59.");
			txtThoiGianBatDau.selectAll();
			txtThoiGianBatDau.requestFocus();
			return false;
		}

		return true;
	}

	private SuatChieu taoSuatChieuMoi() {
		String maSc = txtMa.getText().trim();
		String maPhim = (String) cboMaPhim.getSelectedItem();
		String maPhongChieu = (String) cboMaPhongChieu.getSelectedItem();
		LocalDate ngayKC = ngayKhoiChieu.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		String tgbd = txtThoiGianBatDau.getText().trim();
		String hinhThucchieu = txtHinhThucChieu.getText().trim();
		Phim p = null;
		PhongChieu pc = null;
		ConnectDB db = ConnectDB.getInstance();
		db.connect();
		ArrayList<Phim> list_dsp = dsp.layDanhSachPhim();

		for (Phim phim : list_dsp) {
			if (phim.getMaPhim().equals(maPhim)) {
				p = phim;
			}
		}
		ArrayList<PhongChieu> list_dspc = dspc.layDanhSachPhongChieu();

		for (PhongChieu phongChieu : list_dspc) {
			if (phongChieu.getMaPhong().equals(maPhongChieu)) {
				pc = phongChieu;
			}
		}
		boolean trangThai = false;
		if (ngayKC.isAfter(LocalDate.now())) {
			trangThai = false;
		}
		if (ngayKC.equals(LocalDate.now())) {
			trangThai = true;
		}

		return new SuatChieu(maSc, p, pc, ngayKC, tgbd, hinhThucchieu, trangThai);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		int row = table.getSelectedRow();

		// Thiết lập giá trị cho các trường
		txtMa.setText(table.getValueAt(row, 1).toString());
		txtHinhThucChieu.setText(table.getValueAt(row, 6).toString());
		ngayKhoiChieu.setDate(Date.valueOf(tableModel.getValueAt(row, 5).toString()));
		txtThoiGianBatDau.setText(table.getValueAt(row, 7).toString());
		cboMaPhim.setSelectedItem(table.getValueAt(row, 2).toString());
		cboMaPhongChieu.setSelectedItem(table.getValueAt(row, 3).toString());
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

	private void actionXoaTrang() {
		// TODO Auto-generated method stub
		txtMa.setText("");
		txtHinhThucChieu.setText("");
		ngayKhoiChieu.setDate(null);
		txtThoiGianBatDau.setText("");
		cboMaPhim.setSelectedIndex(0);
		cboMaPhongChieu.setSelectedIndex(0);
	}

	private void actionTimTheoMaPhong() {
		// TODO Auto-generated method stub
		String timMaPhong = txtTimMaPhong.getText().trim();
		ArrayList<SuatChieu> list = dssc.timSuatChieuTheoMaPhong(timMaPhong);
		System.err.println(list.size() + timMaPhong);
		if (list.size() > 0) {
			XoaDataTrenModel();
			int i = 0;
			String trangThai = "";
			for (SuatChieu sc : list) {
				if (sc.isTrangThai()) {
					trangThai = "Đang chiếu";
				}
				if (!sc.isTrangThai()) {
					trangThai = "Sắp chiếu";
				}
				tableModel.addRow(new Object[] { i, sc.getMaSuatChieu(), sc.getPhim().getMaPhim(),
						sc.getPhongChieu().getMaPhong(), sc.getPhim().getTenPhim(), sc.getNgayKhoiChieu(),
						sc.getHinhThucChieu(), sc.getThoiGianBatDau(), sc.getPhim().getThoiLuong(),
						sc.getPhongChieu().getSoGheTrong(), trangThai });
				i++;
			}
			table.setModel(tableModel);
		} else {
			JOptionPane.showMessageDialog(null, "Không tìm thấy.");
			txtTimTenPhim.requestFocus();
			txtTimTenPhim.selectAll();
		}

	}

	private void actionXoa() {
		// TODO Auto-generated method stub
		int row = table.getSelectedRow();
		if (row != -1) {
			String maSuatChieu = (String) table.getModel().getValueAt(row, 1);
			int hoiNhac = JOptionPane.showConfirmDialog(this, "Bạn có thật sự muốn xóa? ", "Chú ý",
					JOptionPane.YES_NO_OPTION);
			if (hoiNhac == JOptionPane.YES_OPTION)
				if (dssc.xoaSuatChieu(maSuatChieu)) {
					tableModel.removeRow(row);
				}
		}
	}
}
