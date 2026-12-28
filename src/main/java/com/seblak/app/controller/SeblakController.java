package com.seblak.app.controller;

import com.seblak.app.model.DetailPesanan;
import com.seblak.app.model.Menu;
import com.seblak.app.model.Pesanan;
import com.seblak.app.model.Topping;
import com.seblak.app.service.ApiClient;
import java.util.List;

public class SeblakController {

    private final ApiClient apiClient;

    public SeblakController() {
        this.apiClient = new ApiClient();
    }

    public SeblakController(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public List<Menu> getDaftarMenu() {
        return apiClient.getDaftarMenu();
    }

    public List<Topping> getDaftarTopping() {
        return apiClient.getDaftarTopping();
    }

    public double hitungTotal(List<DetailPesanan> details, double ongkir) {
        double total = 0;
        for (DetailPesanan detail : details) {
            total += detail.getSubtotal();
        }
        return total + ongkir;
    }

    public boolean prosesPesanan(
            Pesanan pesanan,
            List<DetailPesanan> details,
            List<List<Topping>> toppingsPerItem) {
        return apiClient.prosesPesanan(pesanan, details, toppingsPerItem);
    }
}