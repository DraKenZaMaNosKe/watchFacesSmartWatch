package com.orbix.blackholeglow.complications

import android.content.ComponentName
import androidx.wear.watchface.complications.data.ComplicationData
import androidx.wear.watchface.complications.data.ComplicationType
import androidx.wear.watchface.complications.data.PlainComplicationText
import androidx.wear.watchface.complications.data.ShortTextComplicationData
import androidx.wear.watchface.complications.datasource.ComplicationDataSourceService
import androidx.wear.watchface.complications.datasource.ComplicationRequest

/**
 * Steps Complication Data Source
 *
 * This service provides step count data to the watch face complications.
 * Users can select this as a data source for any SHORT_TEXT or RANGED_VALUE complication slot.
 */
class StepsComplicationService : ComplicationDataSourceService() {

    override fun onComplicationRequest(
        request: ComplicationRequest,
        listener: ComplicationRequestListener
    ) {
        // In a real implementation, you would get actual step data from
        // Health Services API or Google Fit
        val steps = getStepCount()

        val complicationData = when (request.complicationType) {
            ComplicationType.SHORT_TEXT -> {
                ShortTextComplicationData.Builder(
                    text = PlainComplicationText.Builder("$steps").build(),
                    contentDescription = PlainComplicationText.Builder("$steps pasos").build()
                ).build()
            }
            else -> null
        }

        listener.onComplicationData(complicationData)
    }

    override fun getPreviewData(type: ComplicationType): ComplicationData? {
        return when (type) {
            ComplicationType.SHORT_TEXT -> {
                ShortTextComplicationData.Builder(
                    text = PlainComplicationText.Builder("10,000").build(),
                    contentDescription = PlainComplicationText.Builder("10,000 pasos").build()
                ).build()
            }
            else -> null
        }
    }

    /**
     * Get step count from Health Services
     * TODO: Implement actual health data retrieval
     */
    private fun getStepCount(): Int {
        // Placeholder - integrate with Health Services API
        return 8432
    }

    companion object {
        fun getComponentName(packageName: String): ComponentName {
            return ComponentName(packageName, StepsComplicationService::class.java.name)
        }
    }
}
