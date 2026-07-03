package ba.deltatravnik.airsoft.ui.members

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import ba.deltatravnik.airsoft.databinding.ItemMemberBinding

class MembersAdapter(
    private val members: List<Member>
) : RecyclerView.Adapter<MembersAdapter.MemberViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MemberViewHolder {
        val binding = ItemMemberBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return MemberViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MemberViewHolder, position: Int) {
        holder.bind(members[position])
    }

    override fun getItemCount() = members.size

    inner class MemberViewHolder(private val binding: ItemMemberBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(member: Member) {
            binding.tvName.text = member.name
            binding.tvRole.text = member.role
            binding.tvRank.text = member.rank
            binding.tvInitial.text = member.name.firstOrNull()?.uppercase() ?: "?"
        }
    }
}
