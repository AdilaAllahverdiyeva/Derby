package com.example.derby

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.derby.databinding.ItemNotificationInfoBinding
import com.example.derby.databinding.ItemNotificationRequestBinding

class NotificationAdapter(
    private val list: MutableList<NotificationModel>
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val TYPE_REQUEST = 0
        const val TYPE_INFO = 1
    }

    override fun getItemViewType(position: Int): Int {
        return when (list[position].type) {
            NotificationType.REQUEST -> TYPE_REQUEST
            NotificationType.INFO -> TYPE_INFO
        }
    }

    inner class RequestViewHolder(
        val binding: ItemNotificationRequestBinding
    ) : RecyclerView.ViewHolder(binding.root)

    inner class InfoViewHolder(
        val binding: ItemNotificationInfoBinding
    ) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {

        return if (viewType == TYPE_REQUEST) {

            val binding = ItemNotificationRequestBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

            RequestViewHolder(binding)

        } else {

            val binding = ItemNotificationInfoBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

            InfoViewHolder(binding)
        }
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {

        val item = list[position]

        when (holder) {

            is RequestViewHolder -> {

                holder.binding.imgProfile.setImageResource(item.profileImage)
                holder.binding.imgBadge.setImageResource(item.badgeImage)
                holder.binding.tvTitle.text = item.title

                holder.binding.btnAccept.visibility = View.VISIBLE
                holder.binding.btnDecline.visibility = View.VISIBLE

                holder.binding.btnAccept.setOnClickListener {

                    item.status = ActionStatus.ACCEPTED
                    item.type = NotificationType.INFO
                    item.title = "${item.userName} accepted your game request."
                    item.time = "Now"

                    notifyDataSetChanged()
                }

                holder.binding.btnDecline.setOnClickListener {

                    item.status = ActionStatus.DECLINED
                    item.type = NotificationType.INFO
                    item.title = "${item.userName} declined your game request."
                    item.time = "Now"

                    notifyDataSetChanged()
                }
            }

            is InfoViewHolder -> {

                holder.binding.imgProfile.setImageResource(item.profileImage)
                holder.binding.imgBadge.setImageResource(item.badgeImage)
                holder.binding.tvTitle.text = item.title

                if (item.time.isNullOrEmpty()) {
                    holder.binding.tvTime.visibility = View.GONE
                } else {
                    holder.binding.tvTime.visibility = View.VISIBLE
                    holder.binding.tvTime.text = item.time
                }
            }
        }
    }
}