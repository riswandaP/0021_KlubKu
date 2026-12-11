package com.example.klubku.apiservice

import com.example.klubku.modeldata.*
import com.google.gson.JsonObject
import retrofit2.http.*

interface CrudService {
    @GET("anggota") suspend fun cariAnggota(@Query("q") q: String): List<Anggota>
    @GET("anggota/{id}") suspend fun anggota(@Path("id") id: Int): Anggota
    @POST("anggota") suspend fun tambahAnggota(@Body b: JsonObject): Anggota
    @PUT("anggota/{id}") suspend fun ubahAnggota(@Path("id") id: Int, @Body b: JsonObject): Anggota
    @DELETE("anggota/{id}") suspend fun hapusAnggota(@Path("id") id: Int): JsonObject

    @GET("sesi") suspend fun cariSesi(@Query("q") q: String): List<SesiLatihan>
    @GET("sesi/{id}") suspend fun sesi(@Path("id") id: Int): SesiLatihan
    @POST("sesi") suspend fun tambahSesi(@Body b: JsonObject): SesiLatihan
    @PUT("sesi/{id}") suspend fun ubahSesi(@Path("id") id: Int, @Body b: JsonObject): SesiLatihan
    @DELETE("sesi/{id}") suspend fun hapusSesi(@Path("id") id: Int): JsonObject

    @GET("presensi") suspend fun cariPresensi(@Query("q") q: String): List<Presensi>
    @GET("presensi/{id}") suspend fun satuPresensi(@Path("id") id: Int): Presensi
    @POST("presensi") suspend fun tambahPresensi(@Body b: JsonObject): Presensi
    @PUT("presensi/{id}") suspend fun ubahPresensi(@Path("id") id: Int, @Body b: JsonObject): Presensi
    @DELETE("presensi/{id}") suspend fun hapusPresensi(@Path("id") id: Int): JsonObject

    @GET("inventaris") suspend fun cariInventaris(@Query("q") q: String): List<Inventaris>
    @GET("inventaris/{id}") suspend fun satuInventaris(@Path("id") id: Int): Inventaris
    @POST("inventaris") suspend fun tambahInventaris(@Body b: JsonObject): Inventaris
    @PUT("inventaris/{id}") suspend fun ubahInventaris(@Path("id") id: Int, @Body b: JsonObject): Inventaris
    @DELETE("inventaris/{id}") suspend fun hapusInventaris(@Path("id") id: Int): JsonObject

    @GET("pemakaian") suspend fun cariPemakaian(@Query("q") q: String): List<Pemakaian>
    @GET("pemakaian/{id}") suspend fun satuPemakaian(@Path("id") id: Int): Pemakaian
    @POST("pemakaian") suspend fun tambahPemakaian(@Body b: JsonObject): Pemakaian
    @PUT("pemakaian/{id}") suspend fun ubahPemakaian(@Path("id") id: Int, @Body b: JsonObject): Pemakaian
    @DELETE("pemakaian/{id}") suspend fun hapusPemakaian(@Path("id") id: Int): JsonObject
}
