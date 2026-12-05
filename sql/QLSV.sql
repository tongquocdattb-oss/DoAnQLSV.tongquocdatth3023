-- ==========================================================
-- CO SO DU LIEU: QUAN LY SINH VIEN  
-- Sinh vien thuc hien: Tong Quoc Dat - Lop: TH30.23
-- He quan tri CSDL: Microsoft SQL Server
-- ==========================================================

-- 1. Tao co so du lieu
CREATE DATABASE QLSV;
GO

USE QLSV;
GO

-- 2. Tao bang Lop
CREATE TABLE Lop (
    MaLop VARCHAR(10) NOT NULL PRIMARY KEY,
    TenLop NVARCHAR(50) NOT NULL,
    KhoaHoc VARCHAR(20) NOT NULL,
    NganhHoc NVARCHAR(100) NOT NULL DEFAULT N'Công nghệ thông tin',
    SiSo INT DEFAULT 0 CHECK (SiSo >= 0)
);
GO

-- 3. Tao bang SinhVien
CREATE TABLE SinhVien (
    MaSV VARCHAR(15) NOT NULL PRIMARY KEY,
    HoTen NVARCHAR(100) NOT NULL,
    NgaySinh DATE NOT NULL,
    GioiTinh NVARCHAR(10) NOT NULL CHECK (GioiTinh IN (N'Nam', N'Nữ')),
    DiaChi NVARCHAR(200),
    SoDienThoai VARCHAR(15) UNIQUE,
    Email VARCHAR(100) UNIQUE,
    MaLop VARCHAR(10) NOT NULL,
    CONSTRAINT FK_SinhVien_Lop FOREIGN KEY (MaLop) REFERENCES Lop(MaLop)
);
GO

-- 4. Tao bang MonHoc
CREATE TABLE MonHoc (
    MaMH VARCHAR(10) NOT NULL PRIMARY KEY,
    TenMH NVARCHAR(100) NOT NULL,
    SoTinChi INT NOT NULL CHECK (SoTinChi > 0 AND SoTinChi <= 10),
    HocKy INT NOT NULL CHECK (HocKy IN (3, 4)) -- Hoc ky 3, 4 danh cho sinh vien nam 2
);
GO

-- 5. Tao bang Diem
CREATE TABLE Diem (
    MaSV VARCHAR(15) NOT NULL,
    MaMH VARCHAR(10) NOT NULL,
    DiemChuyenCan FLOAT CHECK (DiemChuyenCan >= 0 AND DiemChuyenCan <= 10),
    DiemGiuaKy FLOAT CHECK (DiemGiuaKy >= 0 AND DiemGiuaKy <= 10),
    DiemCuoiKy FLOAT CHECK (DiemCuoiKy >= 0 AND DiemCuoiKy <= 10),
    DiemTongKet FLOAT CHECK (DiemTongKet >= 0 AND DiemTongKet <= 10),
    XepLoai NVARCHAR(20),
    CONSTRAINT PK_Diem PRIMARY KEY (MaSV, MaMH),
    CONSTRAINT FK_Diem_SinhVien FOREIGN KEY (MaSV) REFERENCES SinhVien(MaSV),
    CONSTRAINT FK_Diem_MonHoc FOREIGN KEY (MaMH) REFERENCES MonHoc(MaMH)
);
GO

-- 6. Tao bang TaiKhoan (Phuc vu dang nhap ung dung Java)
CREATE TABLE TaiKhoan (
    TenDangNhap VARCHAR(50) NOT NULL PRIMARY KEY,
    MatKhau VARCHAR(100) NOT NULL,
    HoTen NVARCHAR(100) NOT NULL,
    QuyenHan NVARCHAR(20) NOT NULL CHECK (QuyenHan IN (N'Admin', N'GiangVien', N'SinhVien')),
    TrangThai BIT NOT NULL DEFAULT 1
);
GO

-- ==========================================================
-- THEM DU LIEU MAU DE KIEM THU
-- ==========================================================

-- Them du lieu bang Lop
INSERT INTO Lop (MaLop, TenLop, KhoaHoc, NganhHoc, SiSo) VALUES
('TH30.23', N'Tin học 30.23', 'K30 (2025-2029)', N'Công nghệ thông tin', 45),
('TH30.24', N'Tin học 30.24', 'K30 (2025-2029)', N'Công nghệ thông tin', 42),
('TH30.25', N'Tin học 30.25', 'K30 (2025-2029)', N'Công nghệ thông tin', 40);
GO

-- Them du lieu bang SinhVien
INSERT INTO SinhVien (MaSV, HoTen, NgaySinh, GioiTinh, DiaChi, SoDienThoai, Email, MaLop) VALUES
('SV001', N'Tống Quốc Đạt', '2007-10-19', N'Nam', N'Hà Nội', '0912345601', 'dat.tq@sv.hubt.edu.vn', 'TH30.23'),
('SV002', N'Nguyễn Văn Minh', '2007-03-12', N'Nam', N'Hải Phòng', '0912345602', 'minh.nv@sv.hubt.edu.vn', 'TH30.23'),
('SV003', N'Trần Thị Lan Anh', '2007-08-25', N'Nữ', N'Nam Định', '0912345603', 'anh.ttl@sv.hubt.edu.vn', 'TH30.23'),
('SV004', N'Lê Hoàng Nam', '2007-05-14', N'Nam', N'Nghệ An', '0912345604', 'nam.lh@sv.hubt.edu.vn', 'TH30.24'),
('SV005', N'Phạm Thu Trang', '2007-11-02', N'Nữ', N'Hà Nội', '0912345605', 'trang.pt@sv.hubt.edu.vn', 'TH30.24'),
('SV006', N'Đỗ Đức Mạnh', '2007-01-30', N'Nam', N'Bắc Ninh', '0912345606', 'manh.dd@sv.hubt.edu.vn', 'TH30.25');
GO

-- Them du lieu bang MonHoc (Cac mon nam 2 khoa CNTT)
INSERT INTO MonHoc (MaMH, TenMH, SoTinChi, HocKy) VALUES
('IT201', N'Lập trình hướng đối tượng Java', 3, 3),
('IT202', N'Hệ quản trị cơ sở dữ liệu SQL Server', 3, 3),
('IT203', N'Cấu trúc dữ liệu và giải thuật', 3, 3),
('IT204', N'Mạng máy tính', 3, 4),
('IT205', N'Lập trình Web cơ bản', 3, 4);
GO

-- Them du lieu bang Diem
-- Cong thuc: DiemTongKet = 0.1*CC + 0.3*GK + 0.6*CK
INSERT INTO Diem (MaSV, MaMH, DiemChuyenCan, DiemGiuaKy, DiemCuoiKy, DiemTongKet, XepLoai) VALUES
('SV001', 'IT201', 9.0, 8.5, 8.5, 8.55, N'Giỏi'),
('SV001', 'IT202', 9.0, 8.0, 9.0, 8.70, N'Giỏi'),
('SV002', 'IT201', 8.0, 7.5, 7.0, 7.25, N'Khá'),
('SV002', 'IT203', 8.5, 7.0, 6.5, 6.85, N'Trung bình khá'),
('SV003', 'IT201', 10.0, 9.0, 8.5, 8.80, N'Giỏi'),
('SV004', 'IT202', 7.5, 6.5, 7.0, 6.90, N'Trung bình khá'),
('SV005', 'IT204', 9.0, 8.0, 8.0, 8.10, N'Giỏi');
GO

-- Them du lieu bang TaiKhoan
INSERT INTO TaiKhoan (TenDangNhap, MatKhau, HoTen, QuyenHan, TrangThai) VALUES
('admin', '123456', N'Quản trị hệ thống', N'Admin', 1),
('gv_cntt01', '123456', N'Nguyễn Văn Hùng', N'GiangVien', 1),
('sv001', '123456', N'Tống Quốc Đạt', N'SinhVien', 1);
GO

-- ==========================================================
-- MOT SO CAU LENH TRUY VAN KIEM TRA DU LIEU
-- ==========================================================

-- 1. Xem danh sach sinh vien kem ten lop
SELECT sv.MaSV, sv.HoTen, sv.NgaySinh, sv.GioiTinh, l.TenLop
FROM SinhVien sv
INNER JOIN Lop l ON sv.MaLop = l.MaLop;
GO

-- 2. Xem bang diem chi tiet cua sinh vien
SELECT sv.MaSV, sv.HoTen, sv.MaLop, mh.TenMH, d.DiemChuyenCan, d.DiemGiuaKy, d.DiemCuoiKy, d.DiemTongKet, d.XepLoai
FROM Diem d
INNER JOIN SinhVien sv ON d.MaSV = sv.MaSV
INNER JOIN MonHoc mh ON d.MaMH = mh.MaMH
ORDER BY sv.MaSV, mh.MaMH;
GO
