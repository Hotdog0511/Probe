package com.example.mywatchprobe

import android.os.Bundle
import android.view.KeyEvent
import android.view.MotionEvent
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private lateinit var logTextView: TextView
    private val logBuilder = StringBuilder()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        logTextView = TextView(this).apply {
            textSize = 14f
            setPadding(30, 30, 30, 30)
        }
        setContentView(logTextView)
        log("=== 启动，请滑动侧边 ===")
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        if (event.action == MotionEvent.ACTION_DOWN) {
            log("Touch: 按下 (X:${event.x.toInt()}, Y:${event.y.toInt()})")
        } else if (event.action == MotionEvent.ACTION_UP) {
            log("Touch: 抬起")
        }
        return super.onTouchEvent(event)
    }

    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        log("Key: KeyCode = $keyCode")
        return super.onKeyDown(keyCode, event)
    }

    private fun log(msg: String) {
        runOnUiThread {
            logBuilder.append(msg).append("\n")
            val lines = logBuilder.lines()
            if (lines.size > 10) {
                logBuilder.clear()
                logBuilder.append(lines.takeLast(10).joinToString("\n"))
            }
            logTextView.text = logBuilder.toString()
        }
    }
}
