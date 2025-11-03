USE QuanLyRapChieuPhim
GO
CREATE TABLE Phim (
    MaPhim NVARCHAR(50) PRIMARY KEY NOT NULL,
    TenPhim NVARCHAR(150) NOT NULL,
	DaoDien VARCHAR(100),
	ThoiLuong INT,
    NgaybatDau DATETIME,
	NgayKetThuc DATETIME,
	QuocGia NVARCHAR(100),
	TheLoai NVARCHAR(200),
	MoTa TEXT
);

CREATE TABLE PhongChieu(
	MaPhong NVARCHAR(20) PRIMARY KEY NOT NULL,
	SoGheTrong INT
);


CREATE TABLE Ghe (
	MaGhe NVARCHAR(20) PRIMARY KEY,
	MaPhong NVARCHAR(20),
    TenGhe NVARCHAR(20),
	TrangThai BIT  
	FOREIGN KEY (MaPhong) REFERENCES PhongChieu(MaPhong) ON DELETE CASCADE

);

CREATE TABLE SuatChieu (
    MaSuatChieu NVARCHAR(20) PRIMARY KEY NOT NULL,
    MaPhim NVARCHAR(50),  
    MaPhong NVARCHAR(20), 
	NgayKhoiChieu DATETIME,
    ThoiGianBatDau NVARCHAR(20),
    HinhThucChieu NVARCHAR(50),
    TrangThai BIT,
    FOREIGN KEY (MaPhim) REFERENCES Phim(MaPhim) ON DELETE CASCADE,
    FOREIGN KEY (MaPhong) REFERENCES PhongChieu(MaPhong) ON DELETE CASCADE
);

CREATE TABLE VePhim(
	MaVePhim NVARCHAR(20) PRIMARY KEY NOT NULL,
	TenGhe NVARCHAR(20),
	MaPhong NVARCHAR(20),
	MaSuatChieu NVARCHAR(20) NOT NULL,
	FOREIGN KEY (MaSuatChieu) REFERENCES SuatChieu(MaSuatChieu) ON DELETE CASCADE
);

CREATE TABLE ThucPham(
	MaThucPham NVARCHAR(20) PRIMARY KEY NOT NULL,
	TenThucPham NVARCHAR(100),
	NgaySanSuat DATETIME,
	HanSuDung DATETIME,
	SoLuongTonKho INT,
	Dongia MONEY,
	NhaCungCap NVARCHAR(100),
	Loai BIT
);

CREATE TABLE NhanVien (
    MaNhanVien NVARCHAR(50) PRIMARY KEY NOT NULL,
    HoTen NVARCHAR(150) NOT NULL,
	MatKhau NVARCHAR(50),
    NgaySinh DATETIME,
    DiaChi NVARCHAR(255),
    SDT NVARCHAR(15),
    Email NVARCHAR(100),
    GioiTinh BIT,
    ChucVu BIT,
    Luong MONEY
);

CREATE TABLE KhachHang (
    MaKhachHang NVARCHAR(50) PRIMARY KEY NOT NULL,
    HoTen NVARCHAR(150) NOT NULL,
    NgaySinh DATETIME,
    DiaChi NVARCHAR(255),
    SDT NVARCHAR(15),
    Email NVARCHAR(100)
);

CREATE TABLE HoaDon(
	MaHoaDon NVARCHAR(50) PRIMARY KEY NOT NULL,
	NgayLapHoaDon DATETIME,
	TenNhanVien NVARCHAR(50),
	MaNhanVien NVARCHAR(50),
	MaKhachHang NVARCHAR(50),
	TongTien MONEY,
	FOREIGN KEY (MaNhanVien) REFERENCES NhanVien(MaNhanVien) ON DELETE CASCADE,
	FOREIGN KEY (MaKhachHang) REFERENCES KhachHang(MaKhachHang) ON DELETE CASCADE
);

CREATE TABLE ChiTietHoaDon_ThucPham (
    MaHoaDon NVARCHAR(50) PRIMARY KEY NOT NULL,
    MaThucPham NVARCHAR(20),
    SoLuong SMALLINT,
    DonGia MONEY,
    FOREIGN KEY (MaHoaDon) REFERENCES HoaDon(MaHoaDon) ON DELETE CASCADE,
    FOREIGN KEY (MaThucPham) REFERENCES ThucPham(MaThucPham) ON DELETE CASCADE
);

CREATE TABLE ChiTietHoaDon_VePhim (
    MaHoaDon NVARCHAR(50) PRIMARY KEY NOT NULL,
    MaVePhim NVARCHAR(20),
    DonGia MONEY,
    FOREIGN KEY (MaHoaDon) REFERENCES HoaDon(MaHoaDon) ON DELETE CASCADE,
    FOREIGN KEY (MaVePhim) REFERENCES VePhim(MaVePhim) ON DELETE CASCADE
);

INSERT INTO Phim (MaPhim, TenPhim, DaoDien, ThoiLuong, NgaybatDau, NgayKetThuc, QuocGia, TheLoai, MoTa) VALUES
('P000001', 'Movie 1', 'Director 1', 120, '2024-01-01', '2024-12-31', 'Viet Nam', 'Action', 'Description of movie 1.'),
('P000002', 'Movie 2', 'Director 2', 90, '2024-02-01', '2024-11-30', 'USA', 'Comedy', 'Description of movie 2.'),
('P000003', 'Movie 3', 'Director 3', 150, '2024-03-01', '2024-10-31', 'South Korea', 'Horror', 'Description of movie 3.'),
('P000004', 'Movie 4', 'Director 4', 110, '2024-04-01', '2024-09-30', 'Japan', 'Drama', 'Description of movie 4.'),
('P000005', 'Movie 5', 'Director 5', 135, '2024-05-01', '2024-08-31', 'France', 'Action', 'Description of movie 5.'),
('P000006', 'Movie 6', 'Director 6', 95, '2024-06-01', '2024-07-31', 'UK', 'Comedy', 'Description of movie 6.'),
('P000007', 'Movie 7', 'Director 7', 125, '2024-07-01', '2024-12-31', 'Germany', 'Horror', 'Description of movie 7.'),
('P000008', 'Movie 8', 'Director 8', 100, '2024-08-01', '2024-11-30', 'Spain', 'Drama', 'Description of movie 8.'),
('P000009', 'Movie 9', 'Director 9', 140, '2024-09-01', '2024-10-31', 'Russia', 'Action', 'Description of movie 9.'),
('P000010', 'Movie 10', 'Director 10', 115, '2024-10-01', '2024-12-31', 'Italy', 'Comedy', 'Description of movie 10.');



INSERT INTO ThucPham (MaThucPham, TenThucPham, NgaySanSuat, HanSuDung, SoLuongTonKho, Dongia, NhaCungCap, Loai)
VALUES 
('TP00001', 'Corn', '2023-10-01', '2024-10-01', 100, 20000.00, 'Farm ABC', 1),
('TP00002', 'Sweet Corn', '2023-10-02', '2024-10-02', 80, 18000.00, 'Farm DEF', 1),
('TP00003', 'Popcorn', '2023-10-03', '2024-10-03', 120, 22000.00, 'Farm GHI', 1),
('TP00004', 'Cornmeal', '2023-10-04', '2024-10-04', 150, 25000.00, 'Farm JKL', 1),
('TP00005', 'Corn Flour', '2023-10-05', '2024-10-05', 200, 30000.00, 'Farm MNO', 1),
('TP00006', 'Mineral Water', '2023-10-06', '2025-10-06', 300, 10000.00, 'Water Co.', 0),
('TP00007', 'Sparkling Water', '2023-10-07', '2025-10-07', 250, 12000.00, 'Water Co.', 0),
('TP00008', 'Coconut Water', '2023-10-08', '2025-10-08', 400, 14000.00, 'Coconut Co.', 0),
('TP00009', 'Fruit Juice', '2023-10-09', '2025-10-09', 350, 16000.00, 'Juice Co.', 0),
('TP00010', 'Herbal Tea', '2023-10-10', '2025-10-10', 300, 18000.00, 'Tea Co.', 0);


INSERT INTO NhanVien (MaNhanVien, HoTen, MatKhau, NgaySinh, DiaChi, SDT, Email, GioiTinh, ChucVu, Luong) VALUES
('NV001', 'John Smith', 'password123', '1985-05-15', '123 Main St, City A', '0123456789', 'john.smith@example.com', 1, 1, 60000),
('NV002', 'Emily Johnson', 'qwerty456', '1990-07-20', '456 Elm St, City B', '0987654321', 'emily.johnson@example.com', 0, 0, 55000),
('NV003', 'Michael Williams', 'abcde789', '1988-03-25', '789 Oak St, City C', '0112233445', 'michael.williams@example.com', 1, 0, 50000),
('NV004', 'Sarah Brown', 'pass1234', '1995-12-30', '321 Pine St, City D', '0223344556', 'sarah.brown@example.com', 0, 0, 45000),
('NV005', 'David Wilson', 'secret789', '1982-11-11', '654 Maple St, City E', '0334455667', 'david.wilson@example.com', 1, 0, 40000),
('NV006', 'Jessica Garcia', 'testpass', '1993-01-05', '987 Cedar St, City F', '0445566778', 'jessica.garcia@example.com', 0, 0, 35000),
('NV007', 'Daniel Martinez', 'letmein', '1987-08-19', '135 Birch St, City G', '0556677889', 'daniel.martinez@example.com', 1, 0, 30000),
('NV008', 'Laura Lopez', 'mypassword', '1991-04-22', '246 Spruce St, City H', '0667788990', 'laura.lopez@example.com', 0, 0, 32000),
('NV009', 'James Taylor', 'welcome123', '1983-09-15', '357 Chestnut St, City I', '0778899001', 'james.taylor@example.com', 1, 0, 38000),
('NV010', 'Emily Anderson', 'adminpass', '1996-10-10', '468 Willow St, City J', '0889900112', 'emily.anderson@example.com', 0, 0, 37000);

INSERT INTO PhongChieu (MaPhong, SoGheTrong) VALUES
('PH001', 25),
('PH002', 25),
('PH003', 25),
('PH004', 25),
('PH005', 25),
('PH006', 25);

INSERT INTO SuatChieu (MaSuatChieu, MaPhim, MaPhong, NgayKhoiChieu, ThoiGianBatDau, HinhThucChieu, TrangThai) VALUES
('SC001', 'P000001', 'PH001', '2024-11-01 15:00:00', '15:00', '2D', 1),
('SC002', 'P000002', 'PH002', '2024-11-02 17:30:00', '17:30', '3D', 1),
('SC003', 'P000003', 'PH003', '2024-11-03 19:00:00', '19:00', '2D', 1),
('SC004', 'P000004', 'PH004', '2024-11-04 20:00:00', '20:00', '2D', 1),
('SC005', 'P000005', 'PH001', '2024-11-05 16:30:00', '16:30', '3D', 1),
('SC006', 'P000006', 'PH002', '2024-11-06 14:00:00', '14:00', '2D', 1),
('SC007', 'P000007', 'PH003', '2024-11-07 18:00:00', '18:00', '2D', 1),
('SC008', 'P000008', 'PH004', '2024-11-08 15:45:00', '15:45', '3D', 1),
('SC009', 'P000009', 'PH001', '2024-11-09 17:15:00', '17:15', '2D', 1),
('SC010', 'P000010', 'PH002', '2024-11-10 19:30:00', '19:30', '2D', 1);

INSERT INTO KhachHang (MaKhachHang, HoTen, NgaySinh, DiaChi, SDT, Email) VALUES
('KH001', 'Ethan Carter', '1989-07-20', '987 Maple St, City A', '0798654321', 'ethan.carter@gmail.com'),
('KH002', 'Mia Collins', '1992-04-15', '654 Elm Ave, City B', '0798123456', 'mia.collins@gmail.com'),
('KH003', 'Lucas Harris', '1985-12-05', '321 Oak Ln, City C', '0798234567', 'lucas.harris@gmail.com'),
('KH004', 'Chloe Baker', '1990-09-22', '707 Pine Rd, City D', '0798345678', 'chloe.baker@gmail.com'),
('KH005', 'Liam Parker', '1993-11-17', '606 Cedar Dr, City E', '0798456789', 'liam.parker@gmail.com'),
('KH006', 'Grace Stewart', '1988-06-10', '505 Birch Blvd, City F', '0798567890', 'grace.stewart@gmail.com'),
('KH007', 'Mason Reed', '1995-01-25', '404 Walnut Ct, City G', '0798678901', 'mason.reed@gmail.com'),
('KH008', 'Lily Foster', '1991-03-30', '303 Cherry St, City H', '0798789012', 'lily.foster@gmail.com'),
('KH009', 'Noah Brooks', '1987-08-19', '202 Poplar Pl, City I', '0798890123', 'noah.brooks@gmail.com'),
('KH010', 'Zoe Campbell', '1994-05-12', '101 Palm Ave, City J', '0798901234', 'zoe.campbell@gmail.com');

SELECT sc.MaSuatChieu, sc.MaPhim, sc.MaPhong, p.TenPhim, sc.NgayKhoiChieu, sc.HinhThucChieu, sc.ThoiGianBatDau, p.ThoiLuong, ph.SoGheTrong
FROM SuatChieu sc 
JOIN Phim p ON sc.MaPhim = p.MaPhim 
JOIN PhongChieu ph ON sc.MaPhong = ph.MaPhong

SELECT sc.MaSuatChieu, sc.MaPhim, sc.MaPhong, p.TenPhim, sc.NgayKhoiChieu, sc.HinhThucChieu, sc.ThoiGianBatDau, p.ThoiLuong, ph.SoGheTrong 
FROM SuatChieu sc 
JOIN Phim p ON sc.MaPhim = p.MaPhim 
JOIN PhongChieu ph ON sc.MaPhong = ph.MaPhong 
 WHERE p.TenPhim = 'Movie 1'

 select * from SuatChieu

 /* Store procedure NhanVien*/
CREATE PROCEDURE sp_layAllNhanVien
AS
BEGIN
    SELECT * FROM NhanVien;
END;

CREATE PROCEDURE sp_themNhanVien(
    @maNhanVien NVARCHAR(50),
    @HoTen NVARCHAR(150),
	@MatKhau NVARCHAR(50),
    @NgaySinh DATETIME,
    @DiaChi NVARCHAR(255),
    @SDT NVARCHAR(15),
    @Email NVARCHAR(100),
    @GioiTinh BIT,
    @ChucVu BIT,
    @Luong MONEY)
AS
BEGIN
    INSERT INTO NhanVien VALUES (@MaNhanVien, @HoTen, @MatKhau, @NgaySinh, @DiaChi, @SDT, @Email, @GioiTinh, @ChucVu, @Luong);
END;

CREATE PROCEDURE sp_capNhatNhanVien(
    @HoTen NVARCHAR(150),
	@MatKhau NVARCHAR(50),
    @NgaySinh DATETIME,
    @DiaChi NVARCHAR(255),
    @SDT NVARCHAR(15),
    @Email NVARCHAR(100),
    @GioiTinh BIT,
    @ChucVu BIT,
    @Luong MONEY,
	@maNhanVien NVARCHAR(50))
AS
BEGIN
    UPDATE NhanVien
    SET HoTen = @HoTen,
        MatKhau = @MatKhau,
        NgaySinh = @NgaySinh,
        DiaChi = @DiaChi,
        SDT = @SDT,
        Email = @Email,
        GioiTinh = @GioiTinh,
        ChucVu = @ChucVu,
        Luong = @Luong
    WHERE MaNhanVien = @MaNhanVien;
END;

CREATE PROCEDURE sp_xoaNhanVien(
    @MaNhanVien NVARCHAR(50)
)
AS
BEGIN
    DELETE FROM NhanVien
    WHERE MaNhanVien = @MaNhanVien;
END;

CREATE PROCEDURE sp_timNhanVienTheoMa(
    @MaNhanVien NVARCHAR(50)
)
AS
BEGIN
    SELECT * FROM NhanVien
    WHERE MaNhanVien = @MaNhanVien;
END;

CREATE PROCEDURE sp_timNhanVienTheoTen(
    @HoTen NVARCHAR(150)
)
AS
BEGIN
    SELECT * FROM NhanVien
    WHERE HoTen LIKE @HoTen;
END;

CREATE PROCEDURE sp_sapXepNhanVienTheoTen
AS
BEGIN
    SELECT * FROM NhanVien
    ORDER BY HoTen;
END;

CREATE PROCEDURE sp_sapXepNhanVienTheoLuong
AS
BEGIN
    SELECT * FROM NhanVien
    ORDER BY Luong;
END;

/*Viet Store producer cho KhachHang*/
CREATE PROCEDURE sp_layAllKhachHang
AS
BEGIN
    SELECT * FROM KhachHang;
END;

CREATE PROCEDURE sp_themKhachHang(
    @MaKhachHang NVARCHAR(50),
    @HoTen NVARCHAR(150),
    @NgaySinh DATETIME,
    @DiaChi NVARCHAR(255),
    @SDT NVARCHAR(15),
    @Email NVARCHAR(100))
AS
BEGIN
    INSERT INTO KhachHang VALUES (@MaKhachHang, @HoTen, @NgaySinh, @DiaChi, @SDT, @Email);
END;

CREATE PROCEDURE sp_capNhatKhachHang(
    @HoTen NVARCHAR(150),
    @NgaySinh DATETIME,
    @DiaChi NVARCHAR(255),
    @SDT NVARCHAR(15),
    @Email NVARCHAR(100),
	@MaKhachHang NVARCHAR(50))
AS
BEGIN
    UPDATE KhachHang
    SET HoTen = @HoTen,
        NgaySinh = @NgaySinh,
        DiaChi = @DiaChi,
        SDT = @SDT,
        Email = @Email
    WHERE MaKhachHang = @MaKhachHang;
END;

CREATE PROCEDURE sp_xoaKhachHang(
    @MaKhachHang NVARCHAR(50)
)
AS
BEGIN
    DELETE FROM KhachHang
    WHERE MaKhachHang = @MaKhachHang;
END;

CREATE PROCEDURE sp_timKhachHangTheoMa(
    @MaKhachHang NVARCHAR(50)
)
AS
BEGIN
    SELECT * FROM KhachHang
    WHERE MaKhachHang = @MaKhachHang;
END;

CREATE PROCEDURE sp_timKhachHangTheoTen(
    @HoTen NVARCHAR(150)
)
AS
BEGIN
    SELECT * FROM KhachHang
    WHERE HoTen LIKE @HoTen;
END;

CREATE PROCEDURE sp_sapXepKhachHangTheoMa
AS
BEGIN
    SELECT * FROM KhachHang
    ORDER BY MaKhachHang;
END;

CREATE PROCEDURE sp_sapXepKhachHangTheoTen
AS
BEGIN
    SELECT * FROM KhachHang
    ORDER BY HoTen;
END;

/*Viet Store producer cho Phim*/
CREATE PROCEDURE sp_layAllPhim
AS
BEGIN
    SELECT * FROM Phim;
END;

CREATE PROCEDURE sp_themPhim(
    @MaPhim NVARCHAR(50),
    @TenPhim NVARCHAR(150),
	@DaoDien VARCHAR(100),
	@ThoiLuong INT,
    @NgaybatDau DATETIME,
	@NgayKetThuc DATETIME,
	@QuocGia NVARCHAR(100),
	@TheLoai NVARCHAR(200),
	@MoTa TEXT)
AS
BEGIN
    INSERT INTO Phim VALUES ( @MaPhim, @TenPhim, @DaoDien, @ThoiLuong, @NgaybatDau, @NgayKetThuc, @QuocGia, @TheLoai, @MoTa);
END;

CREATE PROCEDURE sp_capNhatPhim(
    @TenPhim NVARCHAR(150),
	@DaoDien VARCHAR(100),
	@ThoiLuong INT,
    @NgaybatDau DATETIME,
	@NgayKetThuc DATETIME,
	@QuocGia NVARCHAR(100),
	@TheLoai NVARCHAR(200),
	@MoTa TEXT,
	@MaPhim NVARCHAR(50))
AS
BEGIN
    UPDATE Phim
    SET TenPhim = @TenPhim,
        DaoDien = @DaoDien,
        ThoiLuong = @ThoiLuong,
        NgaybatDau = @NgaybatDau,
        NgayKetThuc = @NgayKetThuc,
		QuocGia = @QuocGia,
		TheLoai = @TheLoai,
		MoTa = @MoTa
    WHERE MaPhim = @MaPhim;
END;

CREATE PROCEDURE sp_xoaPhim(
    @MaPhim NVARCHAR(50)
)
AS
BEGIN
    DELETE FROM Phim
    WHERE MaPhim = @MaPhim;
END;

CREATE PROCEDURE sp_timPhimTheoNgayChieu(
    @NgaybatDau DATETIME,
	@NgayKetThuc DATETIME
)
AS
BEGIN
    SELECT * FROM Phim
    WHERE NgayBatDau >= @NgaybatDau AND NgayKetThuc <= @NgayKetThuc;
END;

CREATE PROCEDURE sp_timPhimTheoTen(
    @TenPhim NVARCHAR(150)
)
AS
BEGIN
    SELECT * FROM Phim
    WHERE TenPhim LIKE @TenPhim;
END;

CREATE PROCEDURE sp_sapXepPhimTheoMa
AS
BEGIN
    SELECT * FROM Phim
    ORDER BY MaPhim;
END;

CREATE PROCEDURE sp_sapXepPhimTheoTen
AS
BEGIN
    SELECT * FROM Phim
    ORDER BY TenPhim;
END;