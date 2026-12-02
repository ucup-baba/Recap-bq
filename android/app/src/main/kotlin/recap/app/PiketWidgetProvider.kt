package recap.app

import android.appwidget.AppWidgetManager
import android.content.Context
import android.content.SharedPreferences
import android.widget.RemoteViews
import es.antonborri.home_widget.HomeWidgetLaunchIntent
import es.antonborri.home_widget.HomeWidgetProvider

class PiketWidgetProvider : HomeWidgetProvider() {
    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray,
        widgetData: SharedPreferences
    ) {
        appWidgetIds.forEach { widgetId ->
            val views = RemoteViews(context.packageName, R.layout.piket_widget).apply {
                val taskName = widgetData.getString("widget_task_name", null) ?: "Belum ada tugas"
                val taskStatus = widgetData.getString("widget_task_status", null) ?: "Belum Selesai"
                val groupStreak = widgetData.getInt("widget_streak", 0)
                val lastUpdated = widgetData.getString("widget_last_updated", null)

                setTextViewText(R.id.tv_widget_task_name, taskName)
                setTextViewText(R.id.tv_widget_task_status, taskStatus)
                setTextViewText(R.id.tv_widget_streak, "🔥 $groupStreak Hari")

                if (!lastUpdated.isNullOrEmpty()) {
                    setTextViewText(R.id.tv_widget_updated, "Update: $lastUpdated")
                }

                // PendingIntent to launch the app when tapped
                val pendingIntent = HomeWidgetLaunchIntent.getActivity(
                    context,
                    MainActivity::class.java
                )
                setOnClickPendingIntent(R.id.widget_container, pendingIntent)
            }
            appWidgetManager.updateAppWidget(widgetId, views)
        }
    }
}
