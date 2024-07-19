package com.example.androidprojectstructure.utils.obj

import android.annotation.SuppressLint
import android.app.Activity
import android.app.KeyguardManager
import android.content.ContentResolver
import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Matrix
import android.net.Uri
import android.os.Build
import android.os.PowerManager
import android.provider.Settings
import android.view.animation.AccelerateInterpolator
import android.view.animation.AlphaAnimation
import android.view.animation.AnimationSet
import android.webkit.MimeTypeMap
import androidx.exifinterface.media.ExifInterface
import com.example.androidprojectstructure.R
import com.example.androidprojectstructure.activity.MainActivity
import org.aviran.cookiebar2.CookieBar
import timber.log.Timber
import java.io.ByteArrayOutputStream
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.io.OutputStream
import java.text.SimpleDateFormat
import java.util.Date
import kotlin.math.sqrt


object AppUtils {


    /**
     * function for getting file from uri
     *
     * @param context - activity or fragment context
     * @param contentUri - uri which we want as a file
     * @param filename - name of file
     * @return
     */
    fun getFileFromContentUri(context: Context, contentUri: Uri, filename: String): File? {
        val inputStream = context.contentResolver.openInputStream(contentUri)
        inputStream?.let {
            // Making directory
            val cacheDir = context.cacheDir
            val gapMediaDir = File(cacheDir, Constants.AppInfo.DIR_NAME)
            if (!gapMediaDir.exists()) {
                gapMediaDir.mkdir()
            }

            val mimeType = getFileExtensionFromUri(context = context, uri = contentUri)

            // Create a new file with a unique name
            val tempFile = File.createTempFile(filename, ".$mimeType", gapMediaDir)

            try {
                val bitmap = BitmapFactory.decodeStream(inputStream)

                // Rotate the bitmap if required
                val rotatedBitmap = rotateImageIfRequired(context, bitmap, contentUri)

                // Compress the bitmap if its size is greater than 2MB
                val maxSize = 2 * 1024 * 1024 // 2MB
                val compressQuality = 90 // Adjust as needed
                val stream = ByteArrayOutputStream()

                val scaledBitmap: Bitmap = if (rotatedBitmap.byteCount > maxSize) {
                    val scaleFactor = sqrt((rotatedBitmap.byteCount / maxSize).toDouble())
                    val scaledWidth = (rotatedBitmap.width / scaleFactor).toInt()
                    val scaledHeight = (rotatedBitmap.height / scaleFactor).toInt()
                    Bitmap.createScaledBitmap(rotatedBitmap, scaledWidth, scaledHeight, true)
                } else {
                    rotatedBitmap
                }

                scaledBitmap.compress(Bitmap.CompressFormat.JPEG, compressQuality, stream)
                val outputStream: OutputStream = FileOutputStream(tempFile)
                outputStream.write(stream.toByteArray())

                // Close the streams
                inputStream.close()
                outputStream.close()

                return tempFile
            } catch (e: IOException) {
                Timber.e(e)
                throw e
            } finally {
                // Close the input stream
                inputStream.close()
            }
        }
        return null
    }

    private fun getFileExtensionFromUri(context: Context, uri: Uri): String? {
        val contentResolver: ContentResolver = context.contentResolver
        // Get the mime type of the content URI
        val mimeType: String? = contentResolver.getType(uri)
        // Extract the file extension from the mime type
        return MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType)
    }

    /**
     * Rotate an image if required.
     *
     * @param img The image bitmap
     * @param selectedImage Image URI
     * @return The resulted Bitmap after manipulation
     */
    @Throws(IOException::class)
    private fun rotateImageIfRequired(context: Context, img: Bitmap, selectedImage: Uri): Bitmap {
        val input = context.contentResolver.openInputStream(selectedImage)
        val ei = ExifInterface(input!!)
        val orientation = ei.getAttributeInt(ExifInterface.TAG_ORIENTATION, ExifInterface.ORIENTATION_NORMAL)
        return when (orientation) {
            ExifInterface.ORIENTATION_ROTATE_90 -> rotateImage(img, 90f)
            ExifInterface.ORIENTATION_ROTATE_180 -> rotateImage(img, 180f)
            ExifInterface.ORIENTATION_ROTATE_270 -> rotateImage(img, 270f)
            else -> img
        }
    }

    private fun rotateImage(img: Bitmap, degree: Float): Bitmap {
        val matrix = Matrix()
        matrix.postRotate(degree)
        val rotatedImg = Bitmap.createBitmap(img, 0, 0, img.width, img.height, matrix, true)
        img.recycle()
        return rotatedImg
    }

    @SuppressLint("HardwareIds")
    fun getDeviceId(ctx: Context): String {
        return Settings.Secure.getString(ctx.contentResolver, Settings.Secure.ANDROID_ID)
    }


    @SuppressLint("SimpleDateFormat")
    fun Context.createImageFile(): File {
        // Create an image file name
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss").format(Date())
        val imageFileName = "JPEG_" + timeStamp + "_"
        return File.createTempFile(
            imageFileName, /* prefix */
            ".jpg", /* suffix */
            externalCacheDir      /* directory */
        )
    }

    fun Context.isScreenLocked(): Boolean {
        val keyguardManager: KeyguardManager? = getSystemService(Context.KEYGUARD_SERVICE) as KeyguardManager?
        val powerManager: PowerManager? = getSystemService(Context.POWER_SERVICE) as PowerManager?
        val locked = keyguardManager != null && keyguardManager.isKeyguardLocked
        val interactive = powerManager != null && powerManager.isInteractive
        return locked || !interactive
    }



    fun showErrorMessage(context: Context, message: String) {
        CookieBar.build(context as Activity)
            .setTitle("Error")
            .setMessage(message)
            .setBackgroundColor(R.color.error_container_color)
            .setCookiePosition(CookieBar.TOP)
            .show()
    }



    /**
     * It's used for setting fade animation for fade screen.
     * */
    fun MainActivity.setSplashAnimation() {
        this.apply {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {

                splashScreen.setOnExitAnimationListener { splashScreenView ->
                    val fadeOut = AlphaAnimation(
                        1f, 0f
                    )

                    fadeOut.interpolator = AccelerateInterpolator()
                    fadeOut.duration = 200

                    val animation = AnimationSet(false) //change to false
                    animation.addAnimation(fadeOut)
                    splashScreenView.animation = animation
                    fadeOut.start()
                    splashScreenView.remove()

                }
            }
        }

    }


}

