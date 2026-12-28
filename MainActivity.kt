package com.shadow.osint

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.view.Gravity
import android.view.View
import android.widget.*
import android.text.InputType
import android.graphics.drawable.GradientDrawable
import kotlin.random.Random

class MainActivity : Activity() {
    private val bg = Color.rgb(10, 12, 16)
    private val panel = Color.rgb(19, 22, 28)
    private val red = Color.rgb(220, 48, 60)
    private val muted = Color.rgb(125, 135, 148)
    private val names = listOf(
        "Александр Морозов", "Екатерина Волкова", "Дмитрий Соколов",
        "Мария Орлова", "Никита Павлов", "Алина Смирнова",
        "Максим Лебедев", "Виктория Крылова", "Илья Фёдоров",
        "Полина Захарова", "Роман Васильев", "Дарья Никитина",
        "Артём Михайлов", "София Андреева", "Кирилл Егоров",
        "Елена Громова", "Матвей Кузнецов", "Анна Белова"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = bg
        window.navigationBarColor = bg
        showLogin()
    }

    private fun shape(color: Int, radius: Float = 14f): GradientDrawable =
        GradientDrawable().apply { setColor(color); cornerRadius = radius }

    private fun base(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(22, 22, 22, 22)
        setBackgroundColor(bg)
    }

    private fun text(value: String, size: Float, color: Int, bold: Boolean = false): TextView =
        TextView(this).apply {
            text = value; textSize = size; setTextColor(color)
            if (bold) setTypeface(null, Typeface.BOLD)
        }

    private fun showLogin() {
        val root = base()
        root.gravity = Gravity.CENTER_VERTICAL
        val brand = text("SHADOW", 32f, red, true)
        root.addView(brand)
        root.addView(text("OPEN SOURCE INTELLIGENCE PLATFORM", 10f, muted))
        val line = View(this).apply { setBackgroundColor(red) }
        root.addView(line, LinearLayout.LayoutParams(-1, 2).apply { topMargin = 18; bottomMargin = 28 })
        root.addView(text("AUTHENTICATION", 19f, Color.WHITE, true))
        root.addView(text("LICENSE KEY REQUIRED", 10f, muted).apply { setPadding(0, 7, 0, 16) })
        val input = EditText(this).apply {
            hint = "Enter access key"
            setHintTextColor(muted); setTextColor(Color.WHITE)
            textSize = 15f; inputType = InputType.TYPE_CLASS_TEXT
            setSingleLine(true); setPadding(16, 13, 16, 13)
            background = shape(panel)
        }
        root.addView(input, LinearLayout.LayoutParams(-1, -2))
        val button = Button(this).apply { text = "ACTIVATE LICENSE"; setTextColor(Color.WHITE); background = shape(red) }
        root.addView(button, LinearLayout.LayoutParams(-1, 52).apply { topMargin = 16 })
        val message = text("", 12f, red)
        root.addView(message)
        root.addView(text("VERSION 1.0  •  ANDROID EDITION", 10f, muted).apply {
            gravity = Gravity.CENTER; setPadding(0, 32, 0, 0)
        })
        button.setOnClickListener {
            if (input.text.toString().trim() == "SHADOW-2026") showDashboard()
            else message.text = "ACCESS DENIED  •  INVALID LICENSE KEY"
        }
        setContentView(root)
    }

    private fun showDashboard() {
        val root = base()
        val header = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
        header.addView(text("SHADOW", 25f, red, true), LinearLayout.LayoutParams(0, -2, 1f))
        header.addView(text("● SYSTEM ONLINE", 10f, Color.rgb(80, 190, 130), true))
        root.addView(header)
        root.addView(text("OPEN SOURCE INTELLIGENCE PLATFORM", 9f, muted))
        val divider = View(this).apply { setBackgroundColor(red) }
        root.addView(divider, LinearLayout.LayoutParams(-1, 2).apply { topMargin = 14; bottomMargin = 16 })
        root.addView(text("WORKSPACE", 18f, Color.WHITE, true))
        root.addView(text("Environment overview", 11f, muted).apply { setPadding(0, 3, 0, 15) })

        val namesPanel = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL; setPadding(14, 14, 14, 14); background = shape(panel)
        }
        namesPanel.addView(text("ACTIVITY STREAM", 11f, red, true))
        namesPanel.addView(text("Illustrative interface data • fictional names", 9f, muted).apply { setPadding(0, 4, 0, 10) })
        repeat(8) {
            val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER_VERTICAL }
            val name = names.random()
            row.addView(text(name, 12f, Color.rgb(190, 198, 208)), LinearLayout.LayoutParams(0, -2, 1f))
            row.addView(text(listOf("INDEXED", "QUEUED", "IDLE").random(), 9f, muted, true))
            namesPanel.addView(row)
            if (it != 7) namesPanel.addView(View(this).apply {
                setBackgroundColor(Color.rgb(38, 43, 52))
            }, LinearLayout.LayoutParams(-1, 1).apply { topMargin = 8; bottomMargin = 8 })
        }
        root.addView(namesPanel)

        root.addView(text("MODULES", 11f, muted, true).apply { setPadding(0, 22, 0, 10) })
        val modules = listOf("⌕   SEARCH", "▤   DATABASE", "◷   HISTORY", "⚙   SETTINGS")
        modules.forEach { label ->
            val item = TextView(this).apply {
                text = label; textSize = 13f; setTextColor(Color.WHITE)
                setPadding(16, 16, 16, 16); background = shape(panel)
            }
            root.addView(item, LinearLayout.LayoutParams(-1, -2).apply { bottomMargin = 9 })
        }
        root.addView(text("LOCAL UI PREVIEW  •  NO DATA LOOKUPS", 9f, muted).apply {
            gravity = Gravity.CENTER; setPadding(0, 12, 0, 0)
        })
        setContentView(ScrollView(this).apply { addView(root) })
    }
}
