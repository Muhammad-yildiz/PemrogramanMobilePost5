package com.yildiz.post5



import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView



class PostAdapter(private val postList: List<Post>) :

    RecyclerView.Adapter<PostAdapter.PostViewHolder>() {
    inner class PostViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {


        val imgProfile: ImageView = itemView.findViewById(R.id.imgProfile)
        val tvUserName: TextView = itemView.findViewById(R.id.tvUserName)
        val imgPost: ImageView = itemView.findViewById(R.id.imgPost)
        val tvCaption: TextView = itemView.findViewById(R.id.tvCaption)



    }


    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PostViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_post, parent, false)
        return PostViewHolder(view)

    }



    override fun onBindViewHolder(holder: PostViewHolder, position: Int) {
        val currentPost = postList[position]


        holder.tvUserName.text = currentPost.userName
        holder.tvCaption.text = currentPost.caption

        holder.imgProfile.setImageResource(currentPost.profileImageResId)
        holder.imgPost.setImageResource(currentPost.postImageResId)

    }



    override fun getItemCount(): Int {
        return postList.size

    }

}