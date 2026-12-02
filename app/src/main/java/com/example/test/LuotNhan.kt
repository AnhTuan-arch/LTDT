package com.example.test

data class LuotNhan(
    val maLuot_2124: String,
    val hoTen_2124: String,
    val soLuong_2124: Int
)

fun String.chuanHoaTen_2124(): String {
    return this.trim()
}

object QuyTacPhieu_2124 {
    fun taoMaPhieu_2124(soThuTu: Int): String {
        return "L$soThuTu"
    }
}