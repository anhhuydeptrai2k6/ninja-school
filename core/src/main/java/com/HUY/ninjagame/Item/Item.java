package com.HUY.ninjagame.Item;

import com.HUY.ninjagame.Trang_Bi.LoaiTrangBi;
import com.HUY.ninjagame.Xu_Ly_Nhan_Vat.TRANGTHAI;
import com.HUY.ninjagame.Xu_Ly_Outfit.Offset_Trang_Phuc;
import com.badlogic.gdx.graphics.Texture;

public class Item {
    private String id;
    private String ten;
    private Texture icon;
    private LoaiTrangBi loaiTrangBi;
    private String pathNam;
    private String pathNu;

    // NAM
    private Offset_Trang_Phuc dungYenNam;
    private Offset_Trang_Phuc diChuyenNam;
    private Offset_Trang_Phuc nhayNam;
    private Offset_Trang_Phuc roiNam;

    // NỮ
    private Offset_Trang_Phuc dungYenNu;
    private Offset_Trang_Phuc diChuyenNu;
    private Offset_Trang_Phuc nhayNu;
    private Offset_Trang_Phuc roiNu;

    public Item(
        String id, String ten, Texture icon, LoaiTrangBi loaiTrangBi,
        String pathNam, String pathNu,

        // NAM
        Offset_Trang_Phuc dungYenNam,
        Offset_Trang_Phuc diChuyenNam,
        Offset_Trang_Phuc nhayNam,
        Offset_Trang_Phuc roiNam,

        // NỮ
        Offset_Trang_Phuc dungYenNu,
        Offset_Trang_Phuc diChuyenNu,
        Offset_Trang_Phuc nhayNu,
        Offset_Trang_Phuc roiNu
    ) {
        this.id = id;
        this.ten = ten;
        this.icon = icon;
        this.loaiTrangBi = loaiTrangBi;
        this.pathNam = pathNam;
        this.pathNu = pathNu;

        this.dungYenNam = dungYenNam;
        this.diChuyenNam = diChuyenNam;
        this.nhayNam = nhayNam;
        this.roiNam = roiNam;

        this.dungYenNu = dungYenNu;
        this.diChuyenNu = diChuyenNu;
        this.nhayNu = nhayNu;
        this.roiNu = roiNu;
    }

    public Offset_Trang_Phuc getOffset(String gioiTinh, TRANGTHAI trangthai){

        boolean laNam = gioiTinh.equals("nam");

        switch (trangthai){
            case DI_CHUYEN:
                return laNam ? diChuyenNam : diChuyenNu;
            case NHAY:
                return laNam ? nhayNam : nhayNu;
            case ROI:
                return laNam ? roiNam : roiNu;
            default:
                return laNam ? dungYenNam : dungYenNu;
        }
    }

    public Texture getIcon() {
        return icon;
    }

    public String getTen() {
        return ten;
    }

    public LoaiTrangBi getLoaiTrangBi() {
        return loaiTrangBi;
    }

    public String getPathTrangPhuc(String gioiTinh) {
        return gioiTinh.equals("nam") ? pathNam : pathNu;
    }

    public String getId() {
        return id;
    }
}
