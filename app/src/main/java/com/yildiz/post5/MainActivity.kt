package com.yildiz.post5

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts // DIPERLUKAN UNTUK LAUNCHER
import com.yildiz.post5.R

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerViewFeed: RecyclerView
    private lateinit var recyclerViewStory: RecyclerView

    // Gunakan LIST MUTABLE untuk data feed agar bisa ditambahkan postingan baru
    private lateinit var postList: MutableList<Post>
    private lateinit var postAdapter: PostAdapter // Deklarasi Adapter Post

    // ActivityResultLauncher untuk mendengarkan hasil dari CreatePostActivity
    private val createPostLauncher: ActivityResultLauncher<Intent> =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            if (result.resultCode == Activity.RESULT_OK) {
                // Saat Activity berhasil kembali (postingan dibuat)
                Toast.makeText(this, "Postingan baru berhasil dibuat!", Toast.LENGTH_LONG).show()

                // --- Logika Penambahan Postingan Baru (Simulasi) ---

                // Ambil data dari Intent yang dikirim kembali oleh CreatePostActivity
                val newCaption = result.data?.getStringExtra("EXTRA_CAPTION") ?: "Postingan baru tanpa caption"

                // SIMULASI: Tambahkan postingan baru di bagian paling atas
                // Kita gunakan data dummy karena kita tidak menyimpan gambar URI
                val newPost = Post(
                    userName = "Saya_Pengguna", // Ganti dengan nama pengguna Anda
                    profileImageResId = R.drawable.ic_profile,
                    postImageResId = R.drawable.image1, // SIMULASI: Gunakan image1
                    caption = newCaption
                )

                postList.add(0, newPost) // Tambahkan di indeks 0 (paling atas)
                postAdapter.notifyItemInserted(0) // Beri tahu adapter item baru ditambahkan
                recyclerViewFeed.scrollToPosition(0) // Gulir ke atas
            }
        }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // 1. Inisialisasi RecyclerViews
        recyclerViewFeed = findViewById(R.id.recyclerViewFeed)
        recyclerViewStory = findViewById(R.id.recyclerViewStory)

        // 2. Siapkan Data Dummy (dan inisialisasi list mutable)
        // >>> Bagian yang Anda sebutkan: postList = generateDummyPosts().toMutableList()
        postList = generateDummyPosts().toMutableList() // Ubah menjadi Mutable List
        val dummyStories = generateDummyStories()

        // 3. Setup Story RecyclerView (Horizontal)
        recyclerViewStory.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        recyclerViewStory.adapter = StoryAdapter(dummyStories)

        // 4. Setup Feed RecyclerView (Vertical)
        // >>> Bagian yang Anda sebutkan: postAdapter = PostAdapter(postList)
        postAdapter = PostAdapter(postList) // Inisialisasi Post Adapter
        recyclerViewFeed.layoutManager = LinearLayoutManager(this)
        recyclerViewFeed.adapter = postAdapter

        // 5. Mengaktifkan Tombol FAB (Floating Action Button) dengan LAUNCHER
        val fabAddPost = findViewById<com.google.android.material.floatingactionbutton.FloatingActionButton>(R.id.fabAddPost)
        fabAddPost.setOnClickListener {
            val intent = Intent(this, CreatePostActivity::class.java)
            createPostLauncher.launch(intent)
        }
    }


    private fun generateDummyPosts(): List<Post> {
        return listOf(
            Post("intan_dwi", R.drawable.ic_profile, R.drawable.image1, "Liburan ke kebun 🏖"),
            Post("minda_04", R.drawable.ic_profile, R.drawable.image2, "Hari yang menyenangkan! ☀️"),
            Post("rubi_community", R.drawable.ic_profile, R.drawable.image3, "gunung dulu 💚"),
            Post("minda_04", R.drawable.ic_profile, R.drawable.image4, "Sarapan pagi yang enak! 🍳"),
            Post("intan_dwi", R.drawable.ic_profile, R.drawable.image5, "Makan Apel dipagi hari❤️."),
        )
    }

    private fun generateDummyStories(): List<Story> {
        return listOf(
            Story("intan_dwi", R.drawable.ic_profile),
            Story("minda_04", R.drawable.ic_profile),
            Story("rubi_community", R.drawable.ic_profile, isViewed = true),
            Story("rizka", R.drawable.ic_profile),
            Story("amelia", R.drawable.ic_profile),
            Story("budi_juni", R.drawable.ic_profile),
            Story("cinta_lala", R.drawable.ic_profile),
        )
    }
}