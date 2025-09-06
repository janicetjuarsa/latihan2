package edu.uph.m23si2.pertamaapp.api;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    // Ambil data provinsi dari API eksternal
    @GET("api/provinces.json")
    Call<ApiResponse> getProvinsi();

    // Hardcode daftar kota per provinsi
    static List<String> getKotaByProvinsi(String provinsi) {
        if (provinsi == null) return Collections.emptyList();

        switch (provinsi.toLowerCase()) {
            case "sumatera utara":
                return Arrays.asList("Medan", "Binjai", "Pematangsiantar", "Tebing Tinggi");
            case "dki jakarta":
                return Arrays.asList("Jakarta Pusat", "Jakarta Utara", "Jakarta Barat", "Jakarta Timur", "Jakarta Selatan");
            case "jawa barat":
                return Arrays.asList("Bandung", "Bekasi", "Depok", "Bogor", "Cimahi");
            case "jawa timur":
                return Arrays.asList("Surabaya", "Malang", "Kediri", "Madiun", "Blitar");
            case "bali":
                return Arrays.asList("Denpasar", "Singaraja", "Tabanan", "Gianyar");
            case "yogyakarta":
            case "daerah istimewa yogyakarta":
                return Arrays.asList("Yogyakarta", "Sleman", "Bantul", "Kulon Progo", "Gunungkidul");
            case "sumatera barat":
                return Arrays.asList("Padang", "Bukittinggi", "Payakumbuh", "Solok");
            case "riau":
                return Arrays.asList("Pekanbaru", "Dumai", "Bengkalis");
            case "kalimantan timur":
                return Arrays.asList("Balikpapan", "Samarinda", "Bontang");
            case "sulawesi selatan":
                return Arrays.asList("Makassar", "Parepare", "Palopo");
            default:
                return new ArrayList<>(); // jika provinsi belum diisi hardcode
        }
    }
}