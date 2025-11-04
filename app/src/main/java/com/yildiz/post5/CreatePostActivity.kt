package com.yildiz.post5

import android.app.Activity
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class CreatePostActivity : AppCompatActivity() {

    private lateinit var imgPostPreview: ImageView
    private lateinit var etCaptionInput: EditText
    private lateinit var btnPost: Button

    // Variabel untuk menyimpan URI gambar yang dipilih oleh pengguna
    private var selectedImageUri: Uri? = null

    // ActivityResultLauncher untuk menangani hasil pemilihan gambar dari Galeri
    private val galleryLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                // Gambar berhasil dipilih
                val data: Intent? = result.data
                selectedImageUri = data?.data

                // Tampilkan gambar di ImageView
                imgPostPreview.setImageURI(selectedImageUri)
            } else {
                Toast.makeText(this, "Pemilihan gambar dibatalkan.", Toast.LENGTH_SHORT).show()
            }
        }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.create_post)

        // Setup Toolbar (Opsional, tapi praktik yang baik)
        supportActionBar?.title = "Buat Postingan Baru"

        // Inisialisasi View dari layout activity_create_post.xml
        imgPostPreview = findViewById(R.id.imgPostPreview)
        etCaptionInput = findViewById(R.id.etCaptionInput)
        btnPost = findViewById(R.id.btnPost)

        // Aksi 1: Saat ImageView diklik, buka Galeri
        imgPostPreview.setOnClickListener {
            openGallery()
        }

        // Aksi 2: Saat Tombol Posting diklik
        btnPost.setOnClickListener {
            handlePostCreation()
        }
    }

    /**
     * Membuka Galeri perangkat untuk memilih gambar.
     */
    private fun openGallery() {
        val intent = Intent(Intent.ACTION_GET_CONTENT)
        intent.type = "image/*"
        galleryLauncher.launch(intent)
    }

    /**
     * Menangani validasi dan pengiriman data postingan.
     */
    private fun handlePostCreation() {
        val caption = etCaptionInput.text.toString().trim()

        if (selectedImageUri == null) {
            Toast.makeText(this, "Anda harus memilih gambar terlebih dahulu.", Toast.LENGTH_SHORT).show()
            return
        }

        if (caption.isEmpty()) {
            Toast.makeText(this, "Caption tidak boleh kosong.", Toast.LENGTH_SHORT).show()
            return
        }

        // --- SIMULASI PENGIRIMAN DATA ---

        // Dalam aplikasi nyata, di sini Anda akan:
        // 1. Mengunggah gambar ke server (misalnya Firebase Storage).
        // 2. Menyimpan data postingan (URL gambar dan caption) ke database.

        Toast.makeText(this, "Postingan dibuat! Caption: $caption", Toast.LENGTH_LONG).show()

        // 3. (PENTING) Mengirim sinyal kembali ke MainActivity bahwa postingan berhasil dibuat.

        // Karena kita belum memiliki database, kita hanya akan kembali ke MainActivity
        // dengan sinyal sukses.
        setResult(Activity.RESULT_OK)
        finish() // Menutup Activity Buat Postingan
    }
}