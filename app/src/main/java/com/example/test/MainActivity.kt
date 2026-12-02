package com.example.test

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    var luotCuoi_2124: LuotNhan? = null
    private var dem = 0

    private lateinit var edtTen: EditText
    private lateinit var edtSoLuong: EditText
    private lateinit var txtKetQua: TextView
    private lateinit var txtMaLuot: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtTen = findViewById(R.id.edtTen)
        edtSoLuong = findViewById(R.id.edtSoLuong)
        txtKetQua = findViewById(R.id.txtKetQua)
        txtMaLuot = findViewById(R.id.txtMaLuot)

        findViewById<Button>(R.id.btnKiemTra).setOnClickListener { kiemTra_2124() }
        findViewById<Button>(R.id.btnXoa).setOnClickListener { xoa_2124() }
    }

    fun kiemTra_2124() {
        edtTen.error = null
        edtSoLuong.error = null

        val ten = edtTen.text.toString().chuanHoaTen_2124()
        val sl = edtSoLuong.text.toString().trim().toIntOrNull()

        if (ten.length !in 2..40) edtTen.error = "Tên 2–40 ký tự"
        if (sl == null || sl !in 1..9) edtSoLuong.error = "Số nguyên 1–9"
        if (edtTen.error != null || edtSoLuong.error != null) {
            txtKetQua.text = ""; txtMaLuot.text = ""; luotCuoi_2124 = null; return
        }

        luotCuoi_2124 = LuotNhan(QuyTacPhieu_2124.taoMaPhieu_2124(++dem), ten, sl!!)
        txtMaLuot.text = luotCuoi_2124!!.maLuot_2124
        txtKetQua.text = "Xin chào ${luotCuoi_2124!!.hoTen_2124}, số lượng: ${luotCuoi_2124!!.soLuong_2124}"
    }

    fun xoa_2124() {
        edtTen.text.clear(); edtSoLuong.text.clear()
        edtTen.error = null; edtSoLuong.error = null
        txtKetQua.text = ""; txtMaLuot.text = ""
        luotCuoi_2124 = null
    }
}