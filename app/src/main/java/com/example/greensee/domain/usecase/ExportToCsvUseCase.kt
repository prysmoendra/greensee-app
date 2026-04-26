package com.example.greensee.domain.usecase

import com.example.greensee.data.model.UrbanFarmingData
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

/**
 * Use case for exporting data to CSV format
 * Handles CSV generation and file naming
 */
class ExportToCsvUseCase @Inject constructor() {
    
    operator fun invoke(data: List<UrbanFarmingData>): String {
        val csvHeader = "Year,Kecamatan,Kelurahan,Lokasi,Jumlah Anggota,Satuan\n"
        val csvRows = data.joinToString("\n") { record ->
            "${record.year},${record.kemendagri_nama_kecamatan},${record.kemendagri_nama_desa_kelurahan},${record.lokasi_urban_farming},${record.jumlah_anggota},${record.satuan}"
        }
        return csvHeader + csvRows
    }
    
    fun generateFileName(): String {
        val timestamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        return "greensee_export_$timestamp.csv"
    }
}




