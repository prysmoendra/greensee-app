package com.example.greensee.utils

import android.content.Context
import android.os.Environment
import com.example.greensee.data.model.UrbanFarmingData
import com.example.greensee.domain.usecase.ExportToCsvUseCase
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileWriter
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Utility class for CSV export functionality
 * Handles file creation and sharing
 */
@Singleton
class CsvExporter @Inject constructor(
    @ApplicationContext private val context: Context,
    private val exportToCsvUseCase: ExportToCsvUseCase
) {
    
    suspend fun exportToCsv(
        data: List<UrbanFarmingData>,
        onSuccess: (String) -> Unit,
        onError: (String) -> Unit
    ) = withContext(Dispatchers.IO) {
        try {
            val csvContent = exportToCsvUseCase(data)
            val fileName = exportToCsvUseCase.generateFileName()
            
            // Create file in Downloads directory
            val downloadsDir = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS)
            val file = File(downloadsDir, fileName)
            
            FileWriter(file).use { writer ->
                writer.write(csvContent)
            }
            
            withContext(Dispatchers.Main) {
                onSuccess("File saved to: ${file.absolutePath}")
            }
        } catch (e: Exception) {
            withContext(Dispatchers.Main) {
                onError("Export failed: ${e.message}")
            }
        }
    }
}




