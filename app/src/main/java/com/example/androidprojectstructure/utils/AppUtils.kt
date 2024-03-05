package com.example.androidprojectstructure.utils

import android.annotation.SuppressLint
import android.content.Context
import android.content.res.Resources
import android.graphics.Color
import android.location.Geocoder
import android.provider.Settings
import android.text.Spannable
import android.text.SpannableString
import android.text.TextPaint
import android.text.style.ClickableSpan
import android.view.View
import kotlin.math.roundToInt

object AppUtils {

    //Get android id
    @SuppressLint("HardwareIds")
    fun getAndroidId(context: Context): String {
        return try {
            Settings.Secure.getString(context.contentResolver, Settings.Secure.ANDROID_ID)
        } catch (e: Exception) {
            ""
        }
    }

    //Get device id
    @SuppressLint("HardwareIds")
    fun getDeviceId(c: Context): String {
        return Settings.Secure.getString(c.contentResolver, Settings.Secure.ANDROID_ID)
    }

    //Convert dp to pixel
    fun convertDpToPixel(dp: Float): Int {
        val metrics = Resources.getSystem().displayMetrics
        val px = dp * (metrics.densityDpi / 160f)
        return px.roundToInt()
    }

    //Get address from latitude and longitude
    fun getAddress(latitude: String, longitude: String, context: Context): String {
        val geocoder = Geocoder(context)
        val addressList = geocoder.getFromLocation(latitude.toDouble(), longitude.toDouble(), 1)
        addressList?.let {
            if (addressList.size > 0) {
                val address = StringBuffer()
                val addressData = addressList[0]
                if (addressData.locality != null) {
                    address.append(addressData.locality).append(", ")
                }
                address.append(addressData.adminArea)

                return address.toString()
            }
        }
        return ""
    }

    /**
     * Helps to set clickable part in text.
     *
     * Don't forget to set android:textColorLink="@color/link" (click selector) and
     * android:textColorHighlight="@color/window_background" (background color while clicks)
     * in the TextView where you will use this.
     */
    fun SpannableString.withClickableSpan(
        context: Context,
        clickablePart: String,
        onClickListener: () -> Unit
    ): SpannableString {
        val clickableSpan = object : ClickableSpan() {
            override fun onClick(widget: View) = onClickListener.invoke()
            override fun updateDrawState(ds: TextPaint) {
                super.updateDrawState(ds)
                ds.color = Color.parseColor("#000000")
//                ds.typeface = ResourcesCompat.getFont(context, R.font.public_sans_bold)
                ds.isUnderlineText = false
            }
        }
        val clickablePartStart = indexOf(clickablePart)
        setSpan(
            clickableSpan,
            clickablePartStart,
            clickablePartStart + clickablePart.length,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        return this
    }

    fun getCurrentTimeInSeconds(): Long {
        return System.currentTimeMillis().div(1000)
    }
}