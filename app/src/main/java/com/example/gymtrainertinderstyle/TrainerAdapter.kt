package com.example.gymtrainertinderstyle

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TrainerAdapter(private val trainers: List<Trainer>) : 
    RecyclerView.Adapter<TrainerAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_trainer_card, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val trainer = trainers[position]
        holder.nameAge.text = "${trainer.name}, ${trainer.age}"
        holder.experience.text = "Certified Personal Trainer • ${trainer.experience}"
        holder.price.text = trainer.price
        holder.distance.text = trainer.distance
        holder.rating.text = trainer.rating.toString()
        holder.image.setImageResource(trainer.imageRes)
        
        // Note: For tags, you could use a chip group or nested recycler, 
        // but here we assume static text for simplicity.
    }

    override fun getItemCount() = trainers.size

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.item_image)
        val nameAge: TextView = view.findViewById(R.id.item_name)
        val experience: TextView = view.findViewById(R.id.item_experience)
        val price: TextView = view.findViewById(R.id.item_price)
        val distance: TextView = view.findViewById(R.id.item_distance)
        val rating: TextView = view.findViewById(R.id.item_rating)
    }
}