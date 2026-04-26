package com.example.greensee.data.model

import com.google.firebase.firestore.DocumentId

/**
 * Data model representing urban farming data from Firestore
 * Maps to the Firestore document structure in /urban_farming_bandung collection
 */
data class UrbanFarmingData(
    @DocumentId
    val id: String = "",
    val year: Int = 0,
    val kemendagri_nama_kecamatan: String = "",
    val kemendagri_nama_desa_kelurahan: String = "",
    val lokasi_urban_farming: String = "",
    val jumlah_anggota: Int = 0,
    val satuan: String = "orang"
)




