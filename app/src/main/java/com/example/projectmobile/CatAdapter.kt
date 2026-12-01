package com.example.projectmobile

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class CatAdapter(private val catList: List<CatModel>) : RecyclerView.Adapter<CatAdapter.CatViewHolder>() {

    class CatViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val catImage: ImageView = itemView.findViewById(R.id.catImageView)
        val catBreed: TextView = itemView.findViewById(R.id.catBreedTextView)
        val catAge: TextView = itemView.findViewById(R.id.catAgeTextView)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_cat_card, parent, false)
        return CatViewHolder(view)
    }

    override fun onBindViewHolder(holder: CatViewHolder, position: Int) {
        val currentCat = catList[position]
        holder.catBreed.text = currentCat.breed
        holder.catAge.text = currentCat.age
        holder.catImage.setImageResource(currentCat.imageResId)

        holder.itemView.setOnClickListener {
            val intent = android.content.Intent(holder.itemView.context, Detail::class.java)
            intent.putExtra("CAT_BREED", currentCat.breed)
            intent.putExtra("CAT_AGE", currentCat.age)
            intent.putExtra("CAT_IMAGE", currentCat.imageResId)

            // ส่งข้อมูลใหม่ไปด้วย
            intent.putExtra("CAT_PRICE", currentCat.price)
            intent.putExtra("CAT_LOCATION", currentCat.location)
            intent.putExtra("CAT_WEIGHT", currentCat.weight)
            intent.putExtra("CAT_PEDIGREE", currentCat.pedigree)
            intent.putExtra("CAT_DESC", currentCat.description)

            holder.itemView.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return catList.size
    }
}