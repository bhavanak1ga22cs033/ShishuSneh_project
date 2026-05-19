package com.shishusneh.app.ui.components

import android.graphics.Color
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.unit.dp
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.Legend
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.shishusneh.app.data.entity.GrowthRecordEntity

@Composable
fun GrowthLineChart(records: List<GrowthRecordEntity>, modifier: Modifier = Modifier) {
    AndroidView(
        modifier = modifier.fillMaxWidth().height(260.dp),
        factory = { context ->
            LineChart(context).apply {
                description.isEnabled = false
                axisRight.isEnabled = false
                xAxis.granularity = 1f
                legend.form = Legend.LegendForm.LINE
                setNoDataText("Add growth entries to see trend")
            }
        },
        update = { chart ->
            val sorted = records.sortedBy { it.month }
            val weight = sorted.map { Entry(it.month.toFloat(), it.weightKg) }
            val height = sorted.map { Entry(it.month.toFloat(), it.heightCm) }
            val weightSet = LineDataSet(weight, "Weight (kg)").apply {
                color = Color.rgb(246, 167, 184)
                setCircleColor(color)
                lineWidth = 3f
                circleRadius = 5f
            }
            val heightSet = LineDataSet(height, "Height (cm)").apply {
                color = Color.rgb(74, 154, 212)
                setCircleColor(color)
                lineWidth = 3f
                circleRadius = 5f
            }
            chart.data = LineData(weightSet, heightSet)
            chart.invalidate()
        }
    )
}
