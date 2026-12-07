package com.phuhuynh.v20s

import android.app.Activity
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    // Đổi 2 dòng này nếu muốn dùng cho cú pháp khác
    private val syntax = "V20S"
    private val shortCode = "109"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val pad = dp(24)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(pad, pad, pad, pad)
            setBackgroundColor(Color.parseColor("#F3F6F1"))
        }

        root.addView(TextView(this).apply {
            text = "Đăng ký gói $syntax"
            textSize = 28f
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.parseColor("#16241B"))
        })

        root.addView(TextView(this).apply {
            text = "Bấm nút xanh, tin nhắn đã soạn sẵn.\nBạn chỉ cần bấm Gửi."
            textSize = 18f
            setTextColor(Color.parseColor("#53665A"))
            setPadding(0, dp(8), 0, dp(28))
        })

        val send = Button(this).apply {
            text = "Soạn $syntax gửi $shortCode"
            textSize = 22f
            isAllCaps = false
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                setColor(Color.parseColor("#0A7A3D"))
                cornerRadius = dp(16).toFloat()
            }
            setOnClickListener { openSms() }
        }
        root.addView(
            send,
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(88))
        )

        val copy = Button(this).apply {
            text = "Sao chép nội dung $syntax"
            textSize = 16f
            isAllCaps = false
            setOnClickListener {
                val cm = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                cm.setPrimaryClip(ClipData.newPlainText("sms", syntax))
                Toast.makeText(this@MainActivity, "Đã sao chép $syntax", Toast.LENGTH_SHORT).show()
            }
        }
        root.addView(
            copy,
            LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, dp(56)).apply {
                topMargin = dp(14)
            }
        )

        setContentView(root)
    }

    private fun openSms() {
        val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:$shortCode")).apply {
            putExtra("sms_body", syntax)
        }
        try {
            startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(this, "Không mở được app Tin nhắn", Toast.LENGTH_LONG).show()
        }
    }

    private fun dp(v: Int): Int = (v * resources.displayMetrics.density).toInt()
}
