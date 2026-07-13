package com.example.derby

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.derby.databinding.ItemTeamMembersBinding

class TeamMemberAdapter(
    private val list: List<TeamMemberModel>,
    private val onItemClick: ((TeamMemberModel) -> Unit)? = null,
    private val onActionClick: ((TeamMemberModel) -> Unit)? = null
) : RecyclerView.Adapter<TeamMemberAdapter.TeamMemberViewHolder>() {

    inner class TeamMemberViewHolder(
        val binding: ItemTeamMembersBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TeamMemberViewHolder {

        val binding = ItemTeamMembersBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )

        return TeamMemberViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: TeamMemberViewHolder,
        position: Int
    ) {

        val item = list[position]

        holder.binding.apply {

            memberImg.setImageResource(item.image)

            memberNameTxt.text = item.fullName

            memberSubtitleTxt.text = item.subtitle

            memberSubtitleTxt.setTextColor(
                ContextCompat.getColor(root.context, item.subtitleColor)
            )

            actionBtn.setImageResource(item.actionIcon)


            root.setOnClickListener {
                onItemClick?.invoke(item)
            }

            actionBtn.setOnClickListener {
                onActionClick?.invoke(item)
            }

        }
    }

    override fun getItemCount() = list.size
}