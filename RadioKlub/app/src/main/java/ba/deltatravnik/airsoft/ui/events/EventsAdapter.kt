package ba.deltatravnik.airsoft.ui.events

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ba.deltatravnik.airsoft.databinding.ItemEventBinding

class EventsAdapter(
    private val events: List<EventItem>
) : RecyclerView.Adapter<EventsAdapter.EventViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EventViewHolder {
        val binding = ItemEventBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return EventViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EventViewHolder, position: Int) {
        holder.bind(events[position])
    }

    override fun getItemCount() = events.size

    inner class EventViewHolder(private val binding: ItemEventBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(event: EventItem) {
            binding.tvEventTitle.text = event.title
            binding.tvEventLocation.text = event.location

            // Datum očekivan u formatu dd.mm.yyyy. -> razdvoji dan i mjesec/godinu za "kalendarski" prikaz
            val parts = event.date.split(".").map { it.trim() }.filter { it.isNotEmpty() }
            if (parts.size >= 3) {
                binding.tvDay.text = parts[0]
                binding.tvMonth.text = "${parts[1]}.${parts[2]}."
            } else {
                binding.tvDay.text = "?"
                binding.tvMonth.text = event.date
            }
        }
    }
}
