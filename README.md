# Đồ án Java: Quản lý Sinh viên Khoa CNTT Năm 2

- **Sinh viên thực hiện:** Tống Quốc Đạt
- **Lớp:** TH30.23
- **Công nghệ sử dụng:** Java Swing + JDBC + Microsoft SQL Server

## Cấu trúc thư mục
- `sql/QLSV.sql`: Script khởi tạo cơ sở dữ liệu `QLSV` và dữ liệu mẫu trên SQL Server.
- `src/database/JDBCUtil.java`: Cấu hình kết nối và đóng kết nối JDBC tới SQL Server.
- `src/model/`: Các lớp đối tượng (`Lop`, `SinhVien`, `MonHoc`, `Diem`, `TaiKhoan`).
- `src/dao/`: Các lớp thao tác CSDL theo mô hình DAO (`DAOInterface`, `LopDAO`, `SinhVienDAO`, `MonHocDAO`, `DiemDAO`, `TaiKhoanDAO`).
- `src/view/`: Giao diện Java Swing gồm 6 form:
  1. `DangNhapFrame`: Đăng nhập hệ thống.
  2. `TrangChuFrame`: Màn hình menu chính.
  3. `QuanLySinhVienFrame`: Thêm, sửa, xóa, tìm kiếm sinh viên.
  4. `QuanLyLopFrame`: Thêm, sửa, xóa, tìm kiếm lớp học.
  5. `QuanLyMonHocFrame`: Thêm, sửa, xóa, tìm kiếm môn học năm 2.
  6. `QuanLyDiemFrame`: Nhập điểm, tự động tính điểm tổng kết, xếp loại và tìm kiếm.
- `src/Main.java`: Điểm khởi chạy chương trình.

## Hướng dẫn chạy chương trình
1. Mở SQL Server, chạy toàn bộ file `sql/QLSV.sql` để tạo database `QLSV` và dữ liệu mẫu.
2. Tải driver `mssql-jdbc-*.jar` (Microsoft JDBC Driver for SQL Server) và thêm vào classpath/library của project.
3. Mở `src/database/JDBCUtil.java`, cập nhật lại `USER` và `PASSWORD` cho khớp với SQL Server trên máy.
4. Chạy file `src/Main.java`.
5. Tài khoản đăng nhập mẫu: `admin` / `123456`.
