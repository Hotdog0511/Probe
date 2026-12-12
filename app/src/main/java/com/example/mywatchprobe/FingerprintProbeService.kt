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
        
        // 修复点：创建局部变量再注册，避免 Kotlin 智能类型转换报错
        val callback = object : FingerprintGestureController.FingerprintGestureCallback() {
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
        
        gestureCallback = callback
        fingerprintGestureController.registerFingerprintGestureCallback(callback, null)
        Toast.makeText(this, "指纹探针启动", Toast.LENGTH_SHORT).show()
    }

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {}
    override fun onInterrupt() {}
    
    override fun onDestroy() {
        // 修复点：同样使用局部变量安全注销
        val callback = gestureCallback
        if (callback != null) {
            fingerprintGestureController.unregisterFingerprintGestureCallback(callback)
        }
        super.onDestroy()
    }
}
