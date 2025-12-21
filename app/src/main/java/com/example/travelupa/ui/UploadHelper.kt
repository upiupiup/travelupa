package com.example.travelupa.ui

import android.content.Context
import android.graphics.Bitmap
import android.net.Uri
import android.util.Log
import androidx.room.Room
import com.example.travelupa.data.AppDatabase
import com.example.travelupa.data.entity.ImageEntity
import com.example.travelupa.model.TempatWisata
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import java.lang.Exception

fun uploadImageToFirestore(
    firestore: FirebaseFirestore,
    context: Context,
    imageUri: Uri,
    tempatWisata: TempatWisata,
    onSuccess: (TempatWisata) -> Unit,
    onFailure: (Exception) -> Unit
) {
    val db = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "travelupa-database"
    ).build()

    val imageDao = db.imageDao()

    val localPath = saveImageLocally(context, imageUri)

    CoroutineScope(Dispatchers.IO).launch {
        val imageId = imageDao.insert(
            ImageEntity(localPath = localPath)
        )

        val updatedTempatWisata = tempatWisata.copy(
            gambarUriString = localPath
        )

        firestore.collection("tempat_wisata")
            .add(updatedTempatWisata)
            .addOnSuccessListener {
                onSuccess(updatedTempatWisata)
            }
            .addOnFailureListener { e ->
                onFailure(e)
            }
    }
}

fun saveImageLocally(
    context: Context,
    uri: Uri
): String {
    try {
        val inputStream = context.contentResolver.openInputStream(uri)

        val file = File(
            context.filesDir,
            "image_${System.currentTimeMillis()}.jpg"
        )

        inputStream?.use { input ->
            file.outputStream().use { output ->
                input.copyTo(output)
            }
        }

        Log.d(
            "ImageSave",
            "Image saved successfully to: ${file.absolutePath}"
        )

        return file.absolutePath
    } catch (e: Exception) {
        Log.e(
            "ImageSave",
            "Error saving image",
            e
        )
        throw e
    }
}

fun saveBitmapToUri(context: Context, bitmap: Bitmap): Uri {
    val file = File(
        context.filesDir,
        "camera_${System.currentTimeMillis()}.jpg"
    )

    try {
        FileOutputStream(file).use { output ->
            bitmap.compress(Bitmap.CompressFormat.JPEG, 100, output)
        }
    } catch (e: IOException) {
        Log.e("ImageSave", "Error saving bitmap", e)
        throw e
    }

    return Uri.fromFile(file)
}

