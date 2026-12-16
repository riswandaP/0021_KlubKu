package com.example.klubku.repositori

import android.content.Context
import com.example.klubku.apiservice.ApiService
import com.example.klubku.apiservice.CrudService
import com.example.klubku.apiservice.RefreshService
import com.example.klubku.modeldata.RefreshRequest
import kotlinx.coroutines.runBlocking
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException
import java.util.concurrent.TimeUnit

// Emulator: 10.0.2.2. HP fisik: ganti dengan IP laptop di Wi-Fi yang sama.
private const val BASE_URL = "http://10.0.2.2:3000/"

class AppContainer(context: Context) {
    private val store = SessionStore(context)

    private fun retrofit(client: OkHttpClient) = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private fun builder() = OkHttpClient.Builder()
        .connectTimeout(10, TimeUnit.SECONDS)
        .readTimeout(10, TimeUnit.SECONDS)

    private val refreshService = retrofit(builder().build()).create(RefreshService::class.java)

    private val client = builder()
        .addInterceptor { chain ->
            val t = runBlocking { store.ambil() }
            val req = chain.request().newBuilder()
            if (t != null) req.header("Authorization", "Bearer ${t.access}")
            chain.proceed(req.build())
        }
        .authenticator { _, response -> perbarui(response) }
        .build()

    // REQ-AUTH-07: minta access token baru saat 401
    @Synchronized
    private fun perbarui(response: Response): Request? {
        val dikirim = response.request.header("Authorization") ?: return null
        if (response.priorResponse != null) return null
        val t = runBlocking { store.ambil() } ?: return null
        var access = t.access
        if (dikirim == "Bearer $access") {
            val hasil = try {
                refreshService.refresh(RefreshRequest(t.refresh)).execute()
            } catch (e: IOException) {
                return null
            }
            if (hasil.code() == 401) runBlocking { store.hapus() }
            access = hasil.body()?.accessToken ?: return null
            runBlocking { store.simpan(t.copy(access = access)) }
        }
        return response.request.newBuilder().header("Authorization", "Bearer $access").build()
    }

    private val api = retrofit(client)
    private val crud = api.create(CrudService::class.java)

    val authRepositori = AuthRepositori(api.create(ApiService::class.java), store)
    val anggotaRepositori = AnggotaRepositori(crud)
    val presensiRepositori = PresensiRepositori(crud)
    val inventarisRepositori = InventarisRepositori(crud)
    val pemakaianRepositori = PemakaianRepositori(crud)
    val rekapRepositori = RekapRepositori(context.filesDir)
    val sesiRepositori = SesiRepositori(crud)
}
