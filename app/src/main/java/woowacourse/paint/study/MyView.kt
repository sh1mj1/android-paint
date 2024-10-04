package woowacourse.paint.study

import android.annotation.SuppressLint
import android.content.Context
import android.graphics.Canvas
import android.graphics.Paint
import android.util.AttributeSet
import android.util.Log
import android.view.MotionEvent
import android.view.View

@SuppressLint("ClickableViewAccessibility")
class MyView(context: Context, attrs: AttributeSet) : View(context, attrs) {
    val paint = Paint().apply {
        textSize = 100f
    }

    init {
        setOnTouchListener { v, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> Log.d(TAG, "$TAG init onTouch: ACTION_DOWN")

                MotionEvent.ACTION_MOVE -> Log.d(TAG, "$TAG init onTouch: ACTION_MOVE")

                MotionEvent.ACTION_UP -> Log.d(TAG, "$TAG init onTouch: ACTION_UP")

                MotionEvent.ACTION_CANCEL -> Log.d(TAG, "$TAG init onTouch: ACTION_CANCEL")
                else -> {}
            }
            return@setOnTouchListener true
        }
    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
        canvas.drawText("Hello Study View", 100f, 100f, paint)
    }

    override fun dispatchTouchEvent(ev: MotionEvent?): Boolean {
        Log.d(TAG, "$TAG dispatchTouchEvent: ${ev?.action}")
        return super.dispatchTouchEvent(ev)
    }

    override fun onTouchEvent(event: MotionEvent?): Boolean {
        Log.d(TAG, "$TAG onTouchEvent: ${event?.action}")
        return super.onTouchEvent(event)
    }

}

private const val TAG = "MyView"
