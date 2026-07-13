package com.example.derby

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.derby.databinding.FragmentMyTeamBinding

class MyTeamFragment : Fragment(R.layout.fragment_my_team) {

    private var _binding: FragmentMyTeamBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: TeamMemberAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentMyTeamBinding.bind(view)

        initRecycler()

        clickListeners()
    }

    private fun initRecycler() {

        val members = listOf(

            TeamMemberModel(
                image = R.drawable.img_member,
                fullName = "Talat Qurbanbayov",
                subtitle = "Komandanın kapitanı",
                subtitleColor = R.color.derby_primary_green,
                actionIcon = R.drawable.ic_lead
            ),

            TeamMemberModel(
                image = R.drawable.img_member_khanim,
                fullName = "Khanım Cəfərzadə",
                subtitle = "khanimjafarzade@derby.az",
                subtitleColor = R.color.derby_text_secondary,
                actionIcon = R.drawable.ic_message
            ),

            TeamMemberModel(
                image = R.drawable.img_member,
                fullName = "Ivan Cornejo",
                subtitle = "ivan@derby.az",
                subtitleColor = R.color.derby_text_secondary,
                actionIcon = R.drawable.ic_message
            ),

            TeamMemberModel(
                image = R.drawable.img_member_khanim,
                fullName = "Khanım Cəfərzadə",
                subtitle = "khanimjafarzade@derby.az",
                subtitleColor = R.color.derby_text_secondary,
                actionIcon = R.drawable.ic_message
            ),

            TeamMemberModel(
                image = R.drawable.img_member,
                fullName = "Ivan Cornejo",
                subtitle = "ivan@derby.az",
                subtitleColor = R.color.derby_text_secondary,
                actionIcon = R.drawable.ic_message
            ),
            TeamMemberModel(
                image = R.drawable.img_member_khanim,
                fullName = "Khanım Cəfərzadə",
                subtitle = "khanimjafarzade@derby.az",
                subtitleColor = R.color.derby_text_secondary,
                actionIcon = R.drawable.ic_message
            ),

            TeamMemberModel(
                image = R.drawable.img_member,
                fullName = "Ivan Cornejo",
                subtitle = "ivan@derby.az",
                subtitleColor = R.color.derby_text_secondary,
                actionIcon = R.drawable.ic_message
            ),

            TeamMemberModel(
                image = R.drawable.img_member_khanim,
                fullName = "Khanım Cəfərzadə",
                subtitle = "khanimjafarzade@derby.az",
                subtitleColor = R.color.derby_text_secondary,
                actionIcon = R.drawable.ic_message
            )

        )

        adapter = TeamMemberAdapter(
            list = members,
            onItemClick = {

            },
            onActionClick = {

            }
        )

        binding.rvTeamMembers.apply {

            layoutManager = LinearLayoutManager(requireContext())

            adapter = this@MyTeamFragment.adapter

            setHasFixedSize(true)

        }


    }

    private fun clickListeners() {

        binding.layoutAddNewMember.setOnClickListener {

        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

}