package woowacourse.paint.study

import android.annotation.SuppressLint
import android.content.Context
import android.util.AttributeSet
import android.util.Log
import android.view.MotionEvent
import android.widget.LinearLayout

class MyViewGroup(context: Context, attrs: AttributeSet) : LinearLayout(context, attrs) {

    override fun dispatchTouchEvent(ev: MotionEvent?): Boolean {
        Log.d(TAG, "$TAG dispatchTouchEvent: ${ev?.action}")
        return super.dispatchTouchEvent(ev)
    }

    override fun onInterceptTouchEvent(ev: MotionEvent?): Boolean {
        Log.d(TAG, "$TAG onInterceptTouchEvent: ${ev?.action}")
//        return super.onInterceptTouchEvent(ev)
        return false
    }

    @SuppressLint("ClickableViewAccessibility")
    override fun onTouchEvent(event: MotionEvent?): Boolean {
        Log.d(TAG, "$TAG onTouchEvent: ${event?.action}")

        when (event?.action) {
            MotionEvent.ACTION_DOWN -> {
                Log.d(TAG, "$TAG onTouchEvent: ACTION_DOWN")
                return true
            }

            MotionEvent.ACTION_MOVE -> {
                Log.d(TAG, "$TAG onTouchEvent: ACTION_MOVE")
            }

            MotionEvent.ACTION_UP -> {
                Log.d(TAG, "$TAG onTouchEvent: ACTION_UP")
            }

            MotionEvent.ACTION_CANCEL -> {
                Log.d(TAG, "$TAG onTouchEvent: ACTION_CANCEL")
            }
        }
        return true
    }
}

private const val TAG = "MyViewGroup"
