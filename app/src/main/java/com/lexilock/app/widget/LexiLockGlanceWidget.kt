package com.lexilock.app.widget

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.GlanceAppWidgetReceiver
import androidx.glance.appwidget.cornerRadius
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.Alignment
import androidx.glance.layout.Box
import androidx.glance.layout.Column
import androidx.glance.layout.Row
import androidx.glance.layout.Spacer
import androidx.glance.layout.fillMaxSize
import androidx.glance.layout.fillMaxWidth
import androidx.glance.layout.height
import androidx.glance.layout.padding
import androidx.glance.text.FontWeight
import androidx.glance.text.Text
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.lexilock.app.MainActivity
import com.lexilock.app.data.WordRepository
import com.lexilock.app.model.WordItem

class LexiLockGlanceWidget : GlanceAppWidget() {
    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val repo = WordRepository(context)
        val word = repo.getCurrentWord()
        provideContent {
            WidgetCard(word)
        }
    }

    @Composable
    private fun WidgetCard(item: WordItem) {
        val levelColor = when (item.level) {
            "A1" -> Color(0xFF10B981)
            "A2" -> Color(0xFF06B6D4)
            "B1" -> Color(0xFF6366F1)
            else -> Color(0xFFF59E0B)
        }

        Box(
            modifier = GlanceModifier
                .fillMaxSize()
                .background(ColorProvider(Color(0xE60F172A)))
                .cornerRadius(20.dp)
                .padding(14.dp)
                .clickable(actionStartActivity<MainActivity>())
        ) {
            Column(modifier = GlanceModifier.fillMaxSize()) {
                Row(
                    modifier = GlanceModifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = GlanceModifier
                            .background(ColorProvider(levelColor))
                            .cornerRadius(8.dp)
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = item.level,
                            style = TextStyle(
                                color = ColorProvider(Color(0xFF0B1120)),
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp
                            )
                        )
                    }

                    Spacer(modifier = GlanceModifier.defaultWeight())

                    Box(
                        modifier = GlanceModifier
                            .background(ColorProvider(Color(0xFF1E293B)))
                            .cornerRadius(8.dp)
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "👁 ${item.seenCount}x",
                            style = TextStyle(
                                color = ColorProvider(Color(0xFF94A3B8)),
                                fontWeight = FontWeight.Medium,
                                fontSize = 11.sp
                            )
                        )
                    }
                }

                Spacer(modifier = GlanceModifier.height(6.dp))

                Text(
                    text = item.word,
                    style = TextStyle(
                        color = ColorProvider(Color(0xFFF8FAFC)),
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    )
                )

                Text(
                    text = item.tr,
                    style = TextStyle(
                        color = ColorProvider(levelColor),
                        fontWeight = FontWeight.Medium,
                        fontSize = 13.sp
                    )
                )

                Spacer(modifier = GlanceModifier.height(6.dp))

                Text(
                    text = ""${item.exampleEn}"",
                    maxLines = 2,
                    style = TextStyle(
                        color = ColorProvider(Color(0xFFCBD5E1)),
                        fontSize = 11.sp
                    )
                )
            }
        }
    }
}

class LexiLockGlanceWidgetReceiver : GlanceAppWidgetReceiver() {
    override val glanceAppWidget: GlanceAppWidget = LexiLockGlanceWidget()
}
