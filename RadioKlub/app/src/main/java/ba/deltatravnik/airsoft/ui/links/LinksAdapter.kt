package ba.deltatravnik.airsoft.ui.links

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ba.deltatravnik.airsoft.databinding.ItemLinkBinding

class LinksAdapter(
    private val links: List<LinkItem>,
    private val onClick: (LinkItem) -> Unit
) : RecyclerView.Adapter<LinksAdapter.LinkViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): LinkViewHolder {
        val binding = ItemLinkBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return LinkViewHolder(binding)
    }

    override fun onBindViewHolder(holder: LinkViewHolder, position: Int) {
        holder.bind(links[position])
    }

    override fun getItemCount() = links.size

    inner class LinkViewHolder(private val binding: ItemLinkBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(link: LinkItem) {
            binding.tvLinkTitle.text = link.title
            binding.tvLinkSubtitle.text = link.subtitle
            binding.root.setOnClickListener { onClick(link) }
        }
    }
}
