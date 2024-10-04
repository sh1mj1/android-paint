package woowacourse.paint.study

import android.annotation.SuppressLint
import android.os.Bundle
import android.os.SystemClock
import android.util.Log
import android.view.MotionEvent
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import woowacourse.paint.R

class StudyActivity : AppCompatActivity() {
    val myView by lazy { findViewById<View>(R.id.my_view) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_study)

//        normalTouch()
        directMyViewTouch()
    }

    @SuppressLint("ClickableViewAccessibility")
    private fun normalTouch() {
        myView.setOnTouchListener { view, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> Log.d(TAG, "$TAG onTouchEvent: ACTION_DOWN")

                MotionEvent.ACTION_MOVE -> {
                    Log.d(TAG, "$TAG onTouchEvent: ACTION_MOVE")
                }

                MotionEvent.ACTION_UP -> Log.d(TAG, "$TAG onTouchEvent: ACTION_UP")

                MotionEvent.ACTION_CANCEL -> Log.d(TAG, "$TAG onTouchEvent: ACTION_CANCEL")
            }
            return@setOnTouchListener true
        }
    }

    /**
     * view group 을 통하지 않고 view 에 바로 터치 이벤트를 받을 수 있도록 하려면?
     */
    private fun directMyViewTouch() {
        val downEvent = MotionEvent.obtain(
            SystemClock.uptimeMillis(),
            SystemClock.uptimeMillis(),
            MotionEvent.ACTION_DOWN,
            400f,
            400f,
            0
        )
        myView.dispatchTouchEvent(downEvent)  // 터치 시작 이벤트
    }
}

private const val TAG = "StudyActivity"