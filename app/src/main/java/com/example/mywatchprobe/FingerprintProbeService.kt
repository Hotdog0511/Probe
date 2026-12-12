package com.example.mywatchprobe

import android.accessibilityservice.AccessibilityService
import android.accessibilityservice.FingerprintGestureController
import android.util.Log
import android.view.accessibility.AccessibilityEvent
import android.widget.Toast

class FingerprintProbeService : AccessibilityService() {
    private var gestureCallback: FingerprintGestureController.FingerprintGestureCallback? = null

    override fun onServiceConnected() {
        super.onServiceConnected()
        gestureCallback = object : FingerprintGestureController.FingerprintGestureCallback() {
            override fun onGestureDetected(gesture: Int) {
                val action = when (gesture) {
                    FingerprintGestureController.FINGERPRINT_GESTURE_SWIPE_UP -> "向上滑 ⬆️"
                    FingerprintGestureController.FINGERPRINT_GESTURE_SWIPE_DOWN -> "向下滑 ⬇️"
                    else -> "未知"
                }
                Log.d("FP_Probe", "指纹: $action")
                Toast.makeText(applicationContext, "指纹: $action", Toast.LENGTH_SHORT).show()
            }
            override fun onGestureDetectionAvailabilityChanged(available: Boolean) {}
        }
        fingerprintGestureController.registerFingerprintGestureCallback(gestureCallback, null)
        Toast.makeText(this, "指纹探针启动", Toast.LENGTH_SHORT).show()
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}
    override fun onDestroy() {
        gestureCallback?.let { fingerprintGestureController.unregisterFingerprintGestureCallback(it) }
        super.onDestroy()
    }
}
