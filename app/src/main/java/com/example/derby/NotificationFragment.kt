package com.example.derby

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.derby.databinding.FragmentNotificationBinding

class NotificationFragment : Fragment(R.layout.fragment_notification) {

    private var _binding: FragmentNotificationBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: NotificationAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentNotificationBinding.bind(view)

        val notificationList = mutableListOf(

            NotificationModel(
                profileImage = R.drawable.img_member_khanim,
                badgeImage = R.drawable.img_add_new_user,
                title = "Gulcohre wants\nadd you.",
                type = NotificationType.REQUEST,
                userName = "Gulcohre"
            ),

            NotificationModel(
                profileImage = R.drawable.img_member,
                badgeImage = R.drawable.img_add_new_user,
                title = "Murad wants\nadd you.",
                type = NotificationType.REQUEST,
                userName = "Murad"
            ),

            NotificationModel(
                profileImage = R.drawable.img_member,
                badgeImage = R.drawable.img_add_new_user,
                title = "Ali wants add\nyou.",
                type = NotificationType.REQUEST,
                userName = "Ali"
            ),

            NotificationModel(
                profileImage = R.drawable.img_member_khanim,
                badgeImage = R.drawable.img_add_new_user,
                title = "Narmin wants add\nyou.",
                type = NotificationType.REQUEST,
                userName = "Narmin"
            ),

            NotificationModel(
                profileImage = R.drawable.img_member,
                badgeImage = R.drawable.img_add_new_user,
                title = "Hasan wants add\nyou.",
                type = NotificationType.REQUEST,
                userName = "Hasan"
            ),

            NotificationModel(
                profileImage = R.drawable.img_member_khanim,
                badgeImage = R.drawable.img_add_new_user,
                title = "Adila wants add\nyou.",
                type = NotificationType.REQUEST,
                userName = "Adila"
            ),

            NotificationModel(
                profileImage = R.drawable.img_member,
                badgeImage = R.drawable.img_add_new_user,
                title = "Arvin wants add\nyou.",
                type = NotificationType.REQUEST,
                userName = "Arvin"
            )
        )

        adapter = NotificationAdapter(notificationList)

        binding.rvNotification.layoutManager =
            LinearLayoutManager(requireContext())

        binding.rvNotification.adapter = adapter


    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}