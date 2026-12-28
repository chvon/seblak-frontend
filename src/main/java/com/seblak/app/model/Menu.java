package com.seblak.app.model;

public class Menu {
    private int idMenu;
    private String namaMenu;
    private double hargaBase;
    private boolean tersedia;

    public Menu() {
    }

    public Menu(int idMenu, String namaMenu, double hargaBase, boolean tersedia) {
        this.idMenu = idMenu;
        this.namaMenu = namaMenu;
        this.hargaBase = hargaBase;
        this.tersedia = tersedia;
    }

    public int getIdMenu() {
        return idMenu;
    }

    public void setIdMenu(int idMenu) {
        this.idMenu = idMenu;
    }

    public String getNamaMenu() {
        return namaMenu;
    }

    public void setNamaMenu(String namaMenu) {
        this.namaMenu = namaMenu;
    }

    public double getHargaBase() {
        return hargaBase;
    }

    public void setHargaBase(double hargaBase) {
        this.hargaBase = hargaBase;
    }

    public boolean isTersedia() {
        return tersedia;
    }

    public void setTersedia(boolean tersedia) {
        this.tersedia = tersedia;
    }
}