package vn.f19.contrast.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class User {

	@JsonProperty("STT")
	private String stt;

	@JsonProperty("MA_CSKCB")
	private String maCskcb;

	@JsonProperty("TEN_CSKCB")
	private String tenCskcb;

	@JsonProperty("HO_TEN")
	private String hoTen;

	@JsonProperty("GIOI_TINH")
	private String gioiTinh;

	@JsonProperty("NGAY_SINH")
	private String ngaySinh;

	@JsonProperty("SO_CCCD")
	private String soCccd;

	@JsonProperty("CHUCDANH_NN")
	private String chucDanhNn;

	@JsonProperty("VI_TRI")
	private String viTri;

	public String getTenCskcb() {
		return tenCskcb;
	}

	public void setTenCskcb(String tenCskcb) {
		this.tenCskcb = tenCskcb;
	}

	public String getStt() {
		return stt;
	}

	public void setStt(String stt) {
		this.stt = stt;
	}

	public String getMaCskcb() {
		return maCskcb;
	}

	public void setMaCskcb(String maCskcb) {
		this.maCskcb = maCskcb;
	}

	public String getHoTen() {
		return hoTen;
	}

	public void setHoTen(String hoTen) {
		this.hoTen = hoTen;
	}

	public String getGioiTinh() {
		return gioiTinh;
	}

	public void setGioiTinh(String gioiTinh) {
		this.gioiTinh = gioiTinh;
	}

	public String getNgaySinh() {
		return ngaySinh;
	}

	public void setNgaySinh(String ngaySinh) {
		this.ngaySinh = ngaySinh;
	}

	public String getSoCccd() {
		return soCccd;
	}

	public void setSoCccd(String soCccd) {
		this.soCccd = soCccd;
	}

	public String getChucDanhNn() {
		return chucDanhNn;
	}

	public void setChucDanhNn(String chucDanhNn) {
		this.chucDanhNn = chucDanhNn;
	}

	public String getViTri() {
		return viTri;
	}

	public void setViTri(String viTri) {
		this.viTri = viTri;
	}

	public User() {
		super();
	}

}
