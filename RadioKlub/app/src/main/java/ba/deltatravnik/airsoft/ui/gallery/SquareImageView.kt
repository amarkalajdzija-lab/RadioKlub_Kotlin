package ba.deltatravnik.airsoft.ui.gallery

import android.content.Context
import android.util.AttributeSet
import androidx.appcompat.widget.AppCompatImageView

/**
 * ImageView koji je UVIJEK kvadratan (visina = širina), bez obzira na
 * dimenzije originalne fotografije. Ovo daje uredan, poravnat grid
 * (kao Instagram galerija) umjesto neravnomjernih redova.
 */
class SquareImageView @JvmOverloads constructor(
    context: Context,
    attrs: AttributeSet? = null
) : AppCompatImageView(context, attrs) {

    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        super.onMeasure(widthMeasureSpec, widthMeasureSpec)
        setMeasuredDimension(measuredWidth, measuredWidth)
    }
}
