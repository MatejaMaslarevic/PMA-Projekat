import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WatchedItemsAdapter(private val items: List<WatchedItem>, private val listener: OnItemClickListener) : RecyclerView.Adapter<WatchedItemsAdapter.WatchedItemViewHolder>() {

    interface OnItemClickListener {
        fun onItemClick(item: WatchedItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WatchedItemViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_watched_movie, parent, false)
        return WatchedItemViewHolder(view)
    }

    override fun onBindViewHolder(holder: WatchedItemViewHolder, position: Int) {
        val currentItem = items[position]
        holder.bind(currentItem, listener)
    }

    override fun getItemCount() = items.size

    class WatchedItemViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val title: TextView = itemView.findViewById(R.id.title)
        private val poster: ImageView = itemView.findViewById(R.id.poster)
        private val ratingBar: RatingBar = itemView.findViewById(R.id.ratingBar)

        fun bind(item: WatchedItem, listener: OnItemClickListener) {
            title.text = item.title
            // Assuming you use a library like Glide to load images
            // Glide.with(itemView).load(item.posterUrl).into(poster)
            ratingBar.rating = item.rating
            itemView.setOnClickListener { listener.onItemClick(item) }
        }
    }
}