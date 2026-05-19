package com.shishusneh.app.utils

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import androidx.core.content.FileProvider
import com.shishusneh.app.data.entity.BabyProfileEntity
import java.io.File
import java.io.FileOutputStream

object ReportExporter {
    fun exportProfileReport(context: Context, profile: BabyProfileEntity): android.net.Uri {
        val document = PdfDocument()
        val page = document.startPage(PdfDocument.PageInfo.Builder(595, 842, 1).create())
        val canvas = page.canvas
        val title = Paint().apply { textSize = 24f; isFakeBoldText = true }
        val body = Paint().apply { textSize = 16f }
        canvas.drawText("Shishu-Sneh Baby Report", 48f, 72f, title)
        canvas.drawText("Mother: ${profile.motherName}", 48f, 128f, body)
        canvas.drawText("Baby: ${profile.babyName}", 48f, 160f, body)
        canvas.drawText("Gender: ${profile.gender}", 48f, 192f, body)
        canvas.drawText("Date of birth: ${DateUtils.format(profile.dateOfBirthEpochDay)}", 48f, 224f, body)
        canvas.drawText("Birth weight: ${profile.birthWeightKg} kg", 48f, 256f, body)
        canvas.drawText("Birth height: ${profile.birthHeightCm} cm", 48f, 288f, body)
        canvas.drawText("Generated offline from locally stored data.", 48f, 340f, body)
        document.finishPage(page)
        val dir = File(context.cacheDir, "reports").apply { mkdirs() }
        val file = File(dir, "shishu_sneh_report.pdf")
        FileOutputStream(file).use { document.writeTo(it) }
        document.close()
        return FileProvider.getUriForFile(context, "${context.packageName}.provider", file)
    }
}
