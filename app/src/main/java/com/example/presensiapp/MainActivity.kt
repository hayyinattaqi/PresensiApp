package com.example.presensiapp

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var spinnerStatus: Spinner
    private lateinit var etKeterangan: EditText
    private lateinit var btnSubmit: Button
    private lateinit var btnExit: Button
    private lateinit var datePicker: DatePicker
    private lateinit var timePicker: TimePicker

    private val statusList = arrayOf("Hadir Tepat Waktu", "Sakit", "Terlambat", "Izin")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inisialisasi view
        spinnerStatus = findViewById(R.id.spinnerStatus)
        etKeterangan = findViewById(R.id.etKeterangan)
        btnSubmit = findViewById(R.id.btnSubmit)
        btnExit = findViewById(R.id.btnExit)
        datePicker = findViewById(R.id.datePicker)
        timePicker = findViewById(R.id.timePicker)

        // Setup spinner
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, statusList)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerStatus.adapter = adapter

        // Tombol submit
        btnSubmit.setOnClickListener {
            val day = datePicker.dayOfMonth
            val month = datePicker.month + 1
            val year = datePicker.year
            val hour = timePicker.hour
            val minute = timePicker.minute
            val status = spinnerStatus.selectedItem.toString()
            val ket = etKeterangan.text.toString()

            val presensi = "Presensi berhasil:\n" +
                    "$day/$month/$year jam $hour:$minute\n" +
                    "Status: $status\nKeterangan: $ket"

            Toast.makeText(this, presensi, Toast.LENGTH_LONG).show()
        }

        // Tombol exit → munculkan dialog custom
        btnExit.setOnClickListener {
            val dialog = DialogExit()
            dialog.show(supportFragmentManager, "exitDialog")
        }
    }
}
