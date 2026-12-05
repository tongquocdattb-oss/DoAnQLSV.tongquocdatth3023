package model;

public class MonHoc {
    private String maMH;
    private String tenMH;
    private int soTinChi;
    private int hocKy;

    public MonHoc() {
    }

    public MonHoc(String maMH, String tenMH, int soTinChi, int hocKy) {
        this.maMH = maMH;
        this.tenMH = tenMH;
        this.soTinChi = soTinChi;
        this.hocKy = hocKy;
    }

    public String getMaMH() {
        return maMH;
    }

    public void setMaMH(String maMH) {
        this.maMH = maMH;
    }

    public String getTenMH() {
        return tenMH;
    }

    public void setTenMH(String tenMH) {
        this.tenMH = tenMH;
    }

    public int getSoTinChi() {
        return soTinChi;
    }

    public void setSoTinChi(int soTinChi) {
        this.soTinChi = soTinChi;
    }

    public int getHocKy() {
        return hocKy;
    }

    public void setHocKy(int hocKy) {
        this.hocKy = hocKy;
    }

    @Override
    public String toString() {
        return maMH + " - " + tenMH;
    }
}
