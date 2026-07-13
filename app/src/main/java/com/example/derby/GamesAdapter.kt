package com.example.derby

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import android.graphics.Typeface
import android.text.SpannableString
import android.text.Spanned
import android.text.style.StyleSpan
import com.example.derby.databinding.ItemGamesBinding
import com.example.derby.databinding.ItemUpcomingGamesBinding

class GamesAdapter(
    private val list: List<GameModel>,
    private val isUpcoming: Boolean,
    private val onItemClick: (GameModel) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    companion object {
        const val TYPE_UPCOMING = 0
        const val TYPE_GAME = 1
    }

    override fun getItemViewType(position: Int): Int {
        return if (isUpcoming) TYPE_UPCOMING else TYPE_GAME
    }

    inner class UpcomingViewHolder(val binding: ItemUpcomingGamesBinding) :
        RecyclerView.ViewHolder(binding.root)

    inner class GameViewHolder(val binding: ItemGamesBinding) :
        RecyclerView.ViewHolder(binding.root)


    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): RecyclerView.ViewHolder {

        return if (viewType == TYPE_UPCOMING) {

            val binding = ItemUpcomingGamesBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

            UpcomingViewHolder(binding)

        } else {

            val binding = ItemGamesBinding.inflate(
                LayoutInflater.from(parent.context),
                parent,
                false
            )

            GameViewHolder(binding)
        }
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        position: Int
    ) {

        val item = list[position]

        holder.itemView.setOnClickListener {
            onItemClick(item)
        }

        when (holder) {

            is UpcomingViewHolder -> {
                val item = list[position] as GameModel

                holder.binding.imgAwayLogo.setImageResource(item.logo)

                holder.binding.tvTitle.text = item.title

                holder.binding.tvTime.text = item.time ?: ""

                holder.binding.tvLocation.text = item.location

                holder.binding.tvDate.text = item.date
            }

            is GameViewHolder -> {

                val item = list[position] as GameModel


                holder.binding.imgLogo.setImageResource(item.logo)

                val title = item.title

                val endIndex = title.indexOf("komandası")

                if (endIndex != -1) {
                    val spannable = SpannableString(title)

                    spannable.setSpan(
                        StyleSpan(Typeface.BOLD),
                        0,
                        endIndex + "komandası".length,
                        Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
                    )

                    holder.binding.tvTitle.text = spannable
                } else {
                    holder.binding.tvTitle.text = title
                }

                holder.binding.tvDate.text = item.date

                holder.binding.tvLocation.text = item.location
            }


        }
    }

    override fun getItemCount(): Int = list.size
}