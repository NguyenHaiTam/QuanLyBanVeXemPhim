package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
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
import java.util.List;

import javax.swing.AbstractButton;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ButtonGroup;
import javax.swing.ImageIcon;
import javax.swing.JButton;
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

import dao.Dao_Phim;
import entity.NhanVien;
import entity.Phim;

public class Gui_QuanLyPhim extends JFrame implements ActionListener, MenuListener, MouseListener {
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
	private JRadioButton radTen;
	private JTextField txtTimTen;
	private JRadioButton radNgay;
	private JDateChooser dateChooserTuNgay;
	private JDateChooser dateChooserDenNgay;
	private JButton btnTim;
	private JRadioButton radSapXepMa;
	private JRadioButton radSapXepTen;
	private JButton btnSapXep;
	private JTextField txtMa;
	private JTextField txtTen;
	private JTextField txtDaoDien;
	private JTextField txtThoiLuong;
	private JDateChooser ngayKhoiChieu;
	private JTextField txtQuocGia;
	private JDateChooser ngayKetThuc;
	private JTextField txtMoTa;
	private JTextField txtTheLoai;
	private JButton btnThem;
	private JButton btnCapNhat;
	private JButton btnXoa;
	private DefaultTableModel tableModel;
	private JTable table;
	private JLabel lblTimTenPhim;
	private JTextField txtTimTenPhim;
	private JButton btnTimTenPhim;
	private JLabel lblTimNgayChieu;
	private JButton btnTaiKhoan;
	private JButton btnTimTheoNgay;

	private Dao_Phim dsp;
	private JButton btnDoanhThu;
	private JButton btnSanPham;
	private JButton btnTKKhachHang;

	public Gui_QuanLyPhim() {
		dsp = new Dao_Phim();

		setTitle("Quản lý phim");
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setDefaultCloseOperation(EXIT_ON_CLOSE);

		JMenuBar menuBar = new JMenuBar();
		menuBar.setBackground(new Color(104, 109, 224));

		// Thêm các JMenu
		quanLyMenu = new JMenu("Quản lý");
		thongKeMenu = new JMenu("Thống kê");
		dangXuatMenu = new JMenu("Đăng xuất");

//		quanLyMenu.setPreferredSize(new Dimension(150, 40));
		quanLyMenu.setBorder(new EmptyBorder(0, 45, 0, 50));
		quanLyMenu.setBackground(Color.white);
		quanLyMenu.setForeground(Color.black);
		quanLyMenu.setOpaque(true);

//		thongKeMenu.setPreferredSize(new Dimension(150, 40));
		thongKeMenu.setBorder(new EmptyBorder(0, 45, 0, 50));
		thongKeMenu.setForeground(Color.white);

//		dangXuatMenu.setPreferredSize(new Dimension(150, 40));
		dangXuatMenu.setBorder(new EmptyBorder(0, 25, 0, 50));
		dangXuatMenu.setForeground(Color.white);
		dangXuatMenu.setIcon(resizeImage("image//dangXuat-icon.jpg", 40, 40));

		menuBar.add(quanLyMenu);
		menuBar.add(thongKeMenu);
		menuBar.add(Box.createHorizontalGlue());
		menuBar.add(dangXuatMenu);

		setJMenuBar(menuBar);

		// Tạo JPanel cố định cho các nút điều khiển

		// Thêm các nút điều khiển
		toolBar.add(btnPhim = createControlButton("Phim", "image//movie-icon.png", 40, 40));
		btnPhim.setBackground(new Color(104, 109, 224));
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

		// Đặt controlPanel ở phía trên cùng (giống như thanh công cụ cố định)
		add(toolBar, BorderLayout.NORTH);

		// Thêm logo Cineplex
		JPanel jpWest = new JPanel();
		Box bWest = Box.createVerticalBox();
		Box bWest1, bWest2, bWest3, bWest4, bWest5, bWest6, bWest7, bWest8, bWest9, bWest10, bWest11, bWest12, bWest13;
		bWest.setBackground(Color.lightGray);
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest1 = Box.createHorizontalBox());
		JLabel lblTraCuu;
		bWest1.add(lblTraCuu = new JLabel("Tra cứu phim"));
		lblTraCuu.setForeground(new Color(104, 109, 224));
		lblTraCuu.setFont(new Font("Arial", Font.BOLD, 20));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest3 = Box.createHorizontalBox());
		bWest3.add(lblTimTenPhim = new JLabel("Tìm kiếm theo tên phim: "));
		bWest3.add(txtTimTenPhim = new JTextField());
		bWest3.add(btnTimTenPhim = new JButton("Tìm"));
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest4 = Box.createHorizontalBox());
		bWest4.add(lblTimNgayChieu = new JLabel("Tìm kiếm theo ngày công chiếu"));
		bWest.add(Box.createVerticalStrut(5));

		bWest.add(bWest5 = Box.createHorizontalBox());
		JLabel lblNgayBatDau;
		bWest5.add(lblNgayBatDau = new JLabel("Từ ngày: "));
		dateChooserTuNgay = new JDateChooser();
		dateChooserTuNgay.setDateFormatString("yyyy-MM-dd");
		bWest5.add(dateChooserTuNgay);
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest6 = Box.createHorizontalBox());
		JLabel lblNgayKetThuc;
		bWest6.add(lblNgayKetThuc = new JLabel("Đến ngày: "));
		dateChooserDenNgay = new JDateChooser();
		dateChooserDenNgay.setDateFormatString("yyyy-MM-dd");
		bWest6.add(dateChooserDenNgay);
		bWest.add(Box.createVerticalStrut(10));

		lblNgayBatDau.setPreferredSize(lblNgayKetThuc.getPreferredSize());

		bWest.add(bWest7 = Box.createHorizontalBox());
		bWest7.add(btnTimTheoNgay = new JButton("Tìm"));
		bWest.add(Box.createVerticalStrut(30));

		bWest.add(bWest8 = Box.createHorizontalBox());
		JLabel lblSapXep;
		bWest8.add(lblSapXep = new JLabel("Sắp xếp phim theo tiêu chí"));
		lblSapXep.setForeground(new Color(104, 109, 224));
		lblSapXep.setFont(new Font("Arial", Font.BOLD, 20));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest9 = Box.createHorizontalBox());
		bWest9.add(radSapXepMa = new JRadioButton("Sắp xếp theo mã phim"));
		radSapXepMa.setSelected(true);
		bWest9.add(Box.createHorizontalStrut(100));
		bWest.add(Box.createVerticalStrut(10));

		bWest.add(bWest10 = Box.createHorizontalBox());
		bWest10.add(radSapXepTen = new JRadioButton("Sắp xếp theo tên phim"));
		bWest10.add(Box.createHorizontalStrut(100));
		ButtonGroup groupSapXep = new ButtonGroup();
		groupSapXep.add(radSapXepMa);
		groupSapXep.add(radSapXepTen);
		bWest.add(Box.createVerticalStrut(20));

		bWest.add(bWest13 = Box.createHorizontalBox());
		bWest13.add(btnSapXep = new JButton("Sắp xếp"));

		jpWest.add(bWest);
		jpWest.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
		add(jpWest, BorderLayout.WEST);
//		jpWest.setVisible(false);

		JPanel jpCenter = new JPanel();
		jpCenter.setBackground(Color.white);
		Box bCenter = Box.createVerticalBox();
//		bCenter.setBackground(Color.blue);
		Box bCenter1, bCenter2, bCenter3, bCenter4, bCenter5, bCenter6, bCenter7;
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter1 = Box.createHorizontalBox());
		bCenter1.add(Box.createHorizontalStrut(30));
		JLabel lblMa;
		bCenter1.add(lblMa = new JLabel("Mã phim: "));
		bCenter1.add(txtMa = new JTextField());
		bCenter1.add(Box.createHorizontalStrut(30));
		JLabel lblTen;
		bCenter1.add(lblTen = new JLabel("Tên phim: "));
		bCenter1.add(txtTen = new JTextField());
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter2 = Box.createHorizontalBox());
		bCenter2.add(Box.createHorizontalStrut(30));
		JLabel lblDaoDien;
		bCenter2.add(lblDaoDien = new JLabel("Đạo diễn: "));
		bCenter2.add(txtDaoDien = new JTextField());
		bCenter2.add(Box.createHorizontalStrut(30));
		JLabel lblThoiLuong;
		bCenter2.add(lblThoiLuong = new JLabel("Thời lượng: "));
		bCenter2.add(txtThoiLuong = new JTextField());
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter3 = Box.createHorizontalBox());
		bCenter3.add(Box.createHorizontalStrut(30));
		JLabel lblNgayChieu;
		bCenter3.add(lblNgayChieu = new JLabel("Ngày khởi chiếu: "));
		ngayKhoiChieu = new JDateChooser();
		ngayKhoiChieu.setDateFormatString("dd-MM-yyyy");
		ngayKhoiChieu.setPreferredSize(new Dimension(0, 20));
		bCenter3.add(ngayKhoiChieu);
		bCenter3.add(Box.createHorizontalStrut(30));
		JLabel lblQuocGia;
		bCenter3.add(lblQuocGia = new JLabel("Quốc gia: "));
		bCenter3.add(txtQuocGia = new JTextField());
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter4 = Box.createHorizontalBox());
		bCenter4.add(Box.createHorizontalStrut(30));
		bCenter4.add(lblNgayKetThuc = new JLabel("Ngày kết thúc: "));
		ngayKetThuc = new JDateChooser();
		ngayKetThuc.setDateFormatString("dd-MM-yyyy");
		bCenter4.add(ngayKetThuc);
		bCenter4.add(Box.createHorizontalStrut(635));
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter5 = Box.createHorizontalBox());
		bCenter5.add(Box.createHorizontalStrut(30));
		JLabel lblMoTa;
		bCenter5.add(lblMoTa = new JLabel("Mô tả: "));
		bCenter5.add(txtMoTa = new JTextField(48));
		txtMoTa.setMaximumSize(new Dimension(2500, 20));
		bCenter5.add(Box.createHorizontalStrut(30));
		JLabel lblTheLoai;
		bCenter5.add(lblTheLoai = new JLabel("Thể loại: "));
		bCenter5.add(txtTheLoai = new JTextField(48));
		txtTheLoai.setMaximumSize(new Dimension(2000, 20));
		bCenter.add(Box.createVerticalStrut(30));

		lblMa.setPreferredSize(lblNgayChieu.getPreferredSize());
		lblDaoDien.setPreferredSize(lblNgayChieu.getPreferredSize());
		lblMoTa.setPreferredSize(lblNgayChieu.getPreferredSize());
		lblNgayKetThuc.setPreferredSize(lblNgayChieu.getPreferredSize());

		lblTen.setPreferredSize(lblThoiLuong.getPreferredSize());
		lblQuocGia.setPreferredSize(lblThoiLuong.getPreferredSize());
		lblTheLoai.setPreferredSize(lblThoiLuong.getPreferredSize());

		bCenter.add(bCenter6 = Box.createHorizontalBox());
//		bCenter6.setBorder(new TitledBorder("Chọn tác vụ"));
		bCenter6.add(Box.createHorizontalStrut(10));
		bCenter6.add(btnThem = new JButton("Thêm"));
		bCenter6.add(Box.createHorizontalStrut(30));
		bCenter6.add(btnCapNhat = new JButton("Cập nhật"));
		bCenter6.add(Box.createHorizontalStrut(30));
		bCenter6.add(btnXoa = new JButton("Xóa"));
		bCenter6.add(Box.createHorizontalStrut(10));
		bCenter.add(Box.createVerticalStrut(30));

		bCenter.add(bCenter7 = Box.createVerticalBox());
		String[] row = { "STT", "Mã phim", "Tên phim", "Đạo diễn", "Thời lượng", "Ngày khởi chiếu", "Ngày kết thúc",
				"Trạng thái", "Quốc gia", "Thể loại", "Mô tả" };
		tableModel = new DefaultTableModel(row, 0);
		JScrollPane scroll = new JScrollPane();
		scroll.setViewportView(table = new JTable(tableModel));
		table.setAutoCreateRowSorter(true);
		table.setAutoResizeMode(JTable.AUTO_RESIZE_NEXT_COLUMN);
		table.setPreferredScrollableViewportSize(new Dimension(1050, 300));
		bCenter.add(bCenter5 = Box.createHorizontalBox());
		bCenter7.add(Box.createHorizontalStrut(30));
		bCenter7.add(scroll);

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
		btnTimTenPhim.addActionListener(this);
		btnTimTheoNgay.addActionListener(this);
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
//		if (o.equals(btnSanPham)) {
//			new Gui_ThongKeSanPham().setVisible(true);
//			this.setVisible(false);
//		}
//		if (o.equals(btnTKKhachHang)) {
//			new Gui_ThongKeKhachHang().setVisible(true);
//			this.setVisible(false);
//		}
		if (o.equals(btnThem))
			actionThem();
		if (o.equals(btnCapNhat))
			actionCapNhat();
		if (o.equals(btnXoa))
			actionXoa();
		if (o.equals(btnTimTenPhim))
			actionTimTheoTen();
		if (o.equals(btnTimTheoNgay))
			actionTimTheoNgay();
		if (o.equals(btnSapXep))
			actionSapXep();
	}

	private void DocDuLieuDatabaseVaoTable() {
		Dao_Phim dsp = new Dao_Phim();
		ArrayList<Phim> list = dsp.layDanhSachPhim();
		int i = 0;
		for (Phim phim : list) {
			tableModel.addRow(new Object[] { i + 1, phim.getMaPhim(), phim.getTenPhim(), phim.getDaoDien(),
					phim.getThoiLuong(), phim.getNgayKhoiChieu(), phim.getNgayKetThuc(), phim.getTrangThai(),
					phim.getQuocGia(), phim.getTheLoai(), phim.getMoTa() });
			i += 1;
		}
		table.setModel(tableModel);
	}

	public void XoaDataTrenModel() {
		DefaultTableModel dtm = (DefaultTableModel) table.getModel();
		dtm.getDataVector().removeAllElements();
	}

	private void actionSapXep() {
		// TODO Auto-generated method stub
		if (radSapXepMa.isSelected()) {
			XoaDataTrenModel();
			ArrayList<Phim> list = dsp.sapXepTheoMa();
			int i = 0;
			for (Phim phim : list) {
				tableModel.addRow(new Object[] { i + 1, phim.getMaPhim(), phim.getTenPhim(), phim.getDaoDien(),
						phim.getThoiLuong(), phim.getNgayKhoiChieu(), phim.getNgayKetThuc(), phim.getTrangThai(),
						phim.getQuocGia(), phim.getTheLoai(), phim.getMoTa() });
				i += 1;
			}
		}
		if (radSapXepTen.isSelected()) {
			XoaDataTrenModel();
			ArrayList<Phim> list = dsp.sapXepTheoTen();
			int i = 0;
			for (Phim phim : list) {
				tableModel.addRow(new Object[] { i + 1, phim.getMaPhim(), phim.getTenPhim(), phim.getDaoDien(),
						phim.getThoiLuong(), phim.getNgayKhoiChieu(), phim.getNgayKetThuc(), phim.getTrangThai(),
						phim.getQuocGia(), phim.getTheLoai(), phim.getMoTa() });
				i += 1;
			}
		}
	}

	private void actionTimTheoTen() {
		// TODO Auto-generated method stub
		String timTenPhim = txtTimTenPhim.getText().trim();
		ArrayList<Phim> list = dsp.timPhimTheoTen(timTenPhim);
		if (timTenPhim.isBlank()) {
			XoaDataTrenModel();
			DocDuLieuDatabaseVaoTable();
		} else {
			if (list.size() > 0) {
				XoaDataTrenModel();
				int i = 0;
				for (Phim phim : list) {
					tableModel.addRow(new Object[] { i + 1, phim.getMaPhim(), phim.getTenPhim(), phim.getDaoDien(),
							phim.getThoiLuong(), phim.getNgayKhoiChieu(), phim.getNgayKetThuc(), phim.getTrangThai(),
							phim.getQuocGia(), phim.getTheLoai(), phim.getMoTa() });
					i += 1;
				}
			} else {
				JOptionPane.showMessageDialog(null, "Không tìm thấy.");
				txtTimTenPhim.requestFocus();
				txtTimTenPhim.selectAll();
			}
		}

	}

	private void actionTimTheoNgay() {
		// TODO Auto-generated method stub
		try {
			LocalDate tuNgay = dateChooserTuNgay.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			LocalDate denNgay = dateChooserDenNgay.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			if (tuNgay == null && denNgay == null) {
				XoaDataTrenModel();
				DocDuLieuDatabaseVaoTable();
			} else {
				ArrayList<Phim> list = dsp.timPhimTheoNgayChieu(tuNgay, denNgay);
				if (list.size() > 0) {
					XoaDataTrenModel();
					int i = 0;
					for (Phim phim : list) {
						tableModel.addRow(new Object[] { i + 1, phim.getMaPhim(), phim.getTenPhim(), phim.getDaoDien(),
								phim.getThoiLuong(), phim.getNgayKhoiChieu(), phim.getNgayKetThuc(), phim.getTrangThai(),
								phim.getQuocGia(), phim.getTheLoai(), phim.getMoTa() });
						i += 1;
					}
				} else {
					JOptionPane.showMessageDialog(null, "Không tìm thấy.");
					txtTimTenPhim.requestFocus();
					txtTimTenPhim.selectAll();
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
			JOptionPane.showMessageDialog(null, "Vui lòng nhập ngày cần tìm");
		}
		

	}

	private void actionXoa() {
		// TODO Auto-generated method stub
		int row = table.getSelectedRow();
		if (row != -1) {
			String maPhim = (String) table.getModel().getValueAt(row, 1);
			int hoiNhac = JOptionPane.showConfirmDialog(this, "Bạn có thật sự muốn xóa? ", "Chú ý",
					JOptionPane.YES_NO_OPTION);
			if (hoiNhac == JOptionPane.YES_OPTION)
				if (dsp.xoaPhim(maPhim)) {
					tableModel.removeRow(row);
				}
		}
	}

	private void actionCapNhat() {
		// TODO Auto-generated method stub
		int row = table.getSelectedRow();
		Phim phim = taoPhimMoi();
		if (row >= 0) {
			if (dsp.capNhatPhim(phim)) {
				table.setValueAt(phim.getTenPhim(), row, 2);
				table.setValueAt(phim.getDaoDien(), row, 3);
				table.setValueAt(phim.getThoiLuong(), row, 4);
				table.setValueAt(phim.getNgayKhoiChieu(), row, 5);
				table.setValueAt(phim.getNgayKetThuc(), row, 6);
				table.setValueAt(phim.getQuocGia(), row, 8);
				table.setValueAt(phim.getTheLoai(), row, 9);
				table.setValueAt(phim.getMoTa(), row, 10);
				JOptionPane.showMessageDialog(null, "Cập nhật thành công.");
				actionXoaTrang();
			}
		}
	}

	private void actionThem() {
		dsp.layDanhSachPhim();
		if (kiemTraDuLieu()) {
			Phim phim = taoPhimMoi();
			if (dsp.themPhim(phim)) {
				tableModel.addRow(new Object[] { dsp.tinhTongPhim() + 1, phim.getMaPhim(), phim.getTenPhim(),
						phim.getDaoDien(), phim.getThoiLuong(), phim.getNgayKhoiChieu(), phim.getNgayKetThuc(),
						phim.getTrangThai(), phim.getQuocGia(), phim.getTheLoai(), phim.getMoTa() });
				actionXoaTrang();
			} else {
				JOptionPane.showMessageDialog(null, "Trùng mã phim.");
				txtMa.requestFocus();
				txtMa.selectAll();
			}
		}
	}

	private void actionXoaTrang() {
		// TODO Auto-generated method stub
		txtMa.setText("");
		txtTen.setText("");
		txtDaoDien.setText("");
		txtThoiLuong.setText("");
		ngayKhoiChieu.setDate(null);
		ngayKetThuc.setDate(null);
		txtQuocGia.setText("");
		txtTheLoai.setText("");
		txtMoTa.setText("");
	}

	private Phim taoPhimMoi() {
		// TODO Auto-generated method stub
		String maPhim = txtMa.getText().trim();
		String tenPhim = txtTen.getText().trim();
		String daoDien = txtDaoDien.getText().trim();
		int thoiLuong = Integer.parseInt(txtThoiLuong.getText().trim());
		LocalDate ngayKC = ngayKhoiChieu.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		LocalDate ngayKT = ngayKetThuc.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
		String quocGia = txtQuocGia.getText().trim();
		String theLoai = txtTheLoai.getText().trim();
		String moTa = txtMoTa.getText().trim();
		return new Phim(maPhim, tenPhim, daoDien, thoiLuong, ngayKC, ngayKT, quocGia, theLoai, moTa);
	}

	private boolean kiemTraDuLieu() {
		// TODO Auto-generated method stub
		String maPhim = txtMa.getText().trim();
		String tenPhim = txtTen.getText().trim();
		String daoDien = txtDaoDien.getText().trim();
		int thoiLuong;
		LocalDate ngayKC = null;
		LocalDate ngayKT = null;
		String quocGia = txtQuocGia.getText().trim();
		String theLoai = txtTheLoai.getText().trim();
		String moTa = txtMoTa.getText().trim();

		if (!maPhim.matches("(P){1}[0-9]{6}")) {
			JOptionPane.showMessageDialog(null, "Mã phim có dạng P theo sau 6 số.");
			txtMa.selectAll();
			txtMa.requestFocus();
			return false;
		}

		if (!tenPhim.matches("[\\w\\s\\']+")) {
			JOptionPane.showMessageDialog(null, "Tên phim không chứa ký tự đặc biệt.");
			txtTen.selectAll();
			txtTen.requestFocus();
			return false;
		}

		if (!daoDien.matches("[\\w\\s\\']+")) {
			JOptionPane.showMessageDialog(null, "Đạo diễn không chứa ký tự đặc biệt.");
			txtDaoDien.selectAll();
			txtDaoDien.requestFocus();
			return false;
		}

		try {
			if (txtThoiLuong.getText().trim().isBlank()) {
				JOptionPane.showMessageDialog(null, "Thời lượng không được rỗng.");
				txtThoiLuong.selectAll();
				txtThoiLuong.requestFocus();
				return false;
			} else {
				thoiLuong = Integer.parseInt(txtThoiLuong.getText().trim());
				if (thoiLuong < 60) {
					JOptionPane.showMessageDialog(null, "Thời lượng phải lớn hơn 60 phút.");
					return false;
				}
			}
		} catch (Exception e) {
			// TODO: handle exception
			JOptionPane.showMessageDialog(null, "Thời lượng phải là số.");
			txtThoiLuong.selectAll();
			txtThoiLuong.requestFocus();
			return false;
		}

		if (ngayKhoiChieu.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate() == null) {
			JOptionPane.showMessageDialog(null, "Ngày khởi chiếu không được rỗng.");
			return false;
		} else {
			ngayKC = ngayKhoiChieu.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
			if (ngayKetThuc.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate() == null) {
				JOptionPane.showMessageDialog(null, "Ngày kết thúc không được rỗng.");
				return false;
			} else {
				ngayKT = ngayKetThuc.getDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
				if (ngayKC.isAfter(ngayKT)) {
					JOptionPane.showMessageDialog(null, "Ngày khởi chiếu phải trước ngày kết thúc.");
					return false;
				}
			}
		}

		if (!quocGia.matches("[\\w\\s\\']+")) {
			JOptionPane.showMessageDialog(null, "Quốc gia không chứa ký tự đặc biệt.");
			txtQuocGia.selectAll();
			txtQuocGia.requestFocus();
			return false;
		}

		if (!theLoai.matches("[\\w\\s\\']+")) {
			JOptionPane.showMessageDialog(null, "Đạo diễn không chứa ký tự đặc biệt.");
			txtTheLoai.selectAll();
			txtTheLoai.requestFocus();
			return false;
		}
		if (!moTa.matches("[\\w\\s\\'\\.]+")) {
			JOptionPane.showMessageDialog(null, "Mô tả không chứa ký tự đặc biệt.");
			txtMoTa.selectAll();
			txtMoTa.requestFocus();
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
			btnPhim.setBackground(new Color(104, 109, 224));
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
			btnTaiKhoan.addActionListener(this);
		}

		if (sourceMenu.getText().equals("Thống kê")) {
			chinhMauMenu(thongKeMenu, quanLyMenu);
			toolBar.add(btnDoanhThu = createControlButton("Doanh thu", "image//doanhthu-icon.png", 40, 40));
			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
//			toolBar.add(btnSanPham = createControlButton("Sản phẩm", "image//sanpham-icon.png", 40, 40));
//			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));
//			toolBar.add(btnTKKhachHang = createControlButton("Khách hàng", "image//customer-icon.png", 40, 40));
//			toolBar.add(Box.createRigidArea(new Dimension(20, 0)));

			toolBar.revalidate();
			toolBar.repaint();

			btnDoanhThu.addActionListener(this);
//			btnSanPham.addActionListener(this);
//			btnTKKhachHang.addActionListener(this);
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
		new Gui_QuanLyPhim().setVisible(true);
	}

	@Override
	public void mouseClicked(MouseEvent e) {
		// TODO Auto-generated method stub
		int row = table.getSelectedRow();
		txtMa.setText(tableModel.getValueAt(row, 1).toString());
		txtTen.setText(tableModel.getValueAt(row, 2).toString());
		txtDaoDien.setText(tableModel.getValueAt(row, 3).toString());
		txtThoiLuong.setText(tableModel.getValueAt(row, 4).toString());
		ngayKhoiChieu.setDate(Date.valueOf(tableModel.getValueAt(row, 5).toString()));
		ngayKetThuc.setDate(Date.valueOf(tableModel.getValueAt(row, 6).toString()));
		txtQuocGia.setText(tableModel.getValueAt(row, 8).toString());
		txtTheLoai.setText(tableModel.getValueAt(row, 9).toString());
		txtMoTa.setText(tableModel.getValueAt(row, 10).toString());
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
