package com.yildiz.post5

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class StoryAdapter(private val storyList: List<Story>) :
    RecyclerView.Adapter<StoryAdapter.StoryViewHolder>() {

    inner class StoryViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imgStoryProfile: ImageView = itemView.findViewById(R.id.imgStoryProfile)
        val tvStoryUserName: TextView = itemView.findViewById(R.id.tvStoryUserName)
        // Catatan: Logika untuk isViewed (bingkai warna/abu-abu) bisa ditambahkan di onBindViewHolder
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoryViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_story, parent, false)
        return StoryViewHolder(view)
    }

    override fun onBindViewHolder(holder: StoryViewHolder, position: Int) {
        val currentStory = storyList[position]

        holder.tvStoryUserName.text = currentStory.userName
        holder.imgStoryProfile.setImageResource(currentStory.profileImageResId)

        // Logika bingkai story yang menggunakan drawable baru
        if (currentStory.isViewed) {
            // Jika sudah dilihat, gunakan bingkai abu-abu
            holder.imgStoryProfile.setBackgroundResource(R.drawable.story_ring_viewed)
        } else {
            // Belum dilihat, gunakan bingkai warna-warni
            holder.imgStoryProfile.setBackgroundResource(R.drawable.story_ring)
        }
    }

    override fun getItemCount(): Int {
        return storyList.size
    }
}
