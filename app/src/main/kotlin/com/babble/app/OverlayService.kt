package com.babble.app

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.WindowManager
import android.widget.Toast
import androidx.core.app.NotificationCompat
import com.babble.app.databinding.OverlayBubbleBinding
import kotlin.math.abs

class OverlayService : Service() {

    private lateinit var windowManager: WindowManager
    private lateinit var binding: OverlayBubbleBinding
    private lateinit var params: WindowManager.LayoutParams

    private var initialX = 0
    private var initialY = 0
    private var initialTouchX = 0f
    private var initialTouchY = 0f

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        startForeground()
        setupOverlay()
    }

    private fun startForeground() {
        val channelId = "babble_overlay"
        val channel = NotificationChannel(channelId, "Babble Overlay", NotificationManager.IMPORTANCE_LOW)
        getSystemService(NotificationManager::class.java).createNotificationChannel(channel)

        val notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle("Babble is running")
            .setContentText("Tap the bubble to read job data")
            .setSmallIcon(android.R.drawable.ic_menu_edit)
            .build()

        startForeground(1, notification, android.content.pm.ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE)
    }

    private fun setupOverlay() {
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        binding = OverlayBubbleBinding.inflate(LayoutInflater.from(this))

        params = WindowManager.LayoutParams(
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.WRAP_CONTENT,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = 0
            y = 300
        }

        windowManager.addView(binding.root, params)
        setupTouchAndClick()
    }

    private fun setupTouchAndClick() {
        binding.root.setOnTouchListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    initialX = params.x
                    initialY = params.y
                    initialTouchX = event.rawX
                    initialTouchY = event.rawY
                    true
                }
                MotionEvent.ACTION_MOVE -> {
                    params.x = initialX + (event.rawX - initialTouchX).toInt()
                    params.y = initialY + (event.rawY - initialTouchY).toInt()
                    windowManager.updateViewLayout(binding.root, params)
                    true
                }
                MotionEvent.ACTION_UP -> {
                    val moved = abs(event.rawX - initialTouchX) > 5 || abs(event.rawY - initialTouchY) > 5
                    if (!moved) onBubbleTapped()
                    true
                }
                else -> false
            }
        }
    }

    private fun onBubbleTapped() {
        val service = BabbleAccessibilityService.instance
        if (service == null) {
            Toast.makeText(this, "Enable Babble in Accessibility Settings first", Toast.LENGTH_SHORT).show()
            return
        }

        val jobData = service.scrapeJobData()
        if (jobData.isEmpty()) {
            Toast.makeText(this, "No job data found — navigate to a job in PSA first", Toast.LENGTH_LONG).show()
        } else {
            Toast.makeText(this, jobData.toDisplayString(), Toast.LENGTH_LONG).show()
        }
    }

    override fun onDestroy() {
        if (::binding.isInitialized) windowManager.removeView(binding.root)
        super.onDestroy()
    }
}
