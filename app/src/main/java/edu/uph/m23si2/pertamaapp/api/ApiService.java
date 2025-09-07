package edu.uph.m23si2.pertamaapp.api;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Path;

public interface ApiService {
    @GET("api/provinces.json")
    Call<ApiResponse> getProvinsi();

    // Perhatikan {province} akan diganti dengan kode provinsi (misal 31 untuk DKI Jakarta)
    @GET("api/regencies/{province}.json")
    Call<KotaResponse> getKota(@Path("province") String provinceCode);
}
