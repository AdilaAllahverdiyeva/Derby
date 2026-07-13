package com.example.derby

import android.os.Bundle
import android.view.View
import androidx.core.net.toUri
import androidx.core.view.ViewCompat.setOnApplyWindowInsetsListener
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.derby.databinding.FragmentGamesBinding

class GamesFragment : Fragment(R.layout.fragment_games) {

    private var _binding: FragmentGamesBinding? = null
    private val binding get() = _binding!!

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        _binding = FragmentGamesBinding.bind(view)

        setOnApplyWindowInsetsListener(binding.root) { view, insets ->
            val statusBar = insets.getInsets(WindowInsetsCompat.Type.statusBars())

            view.setPadding(
                view.paddingLeft,
                statusBar.top,
                view.paddingRight,
                view.paddingBottom
            )

            insets
        }

        val upcomingList = listOf(
            GameModel(
                logo = R.drawable.img_barcelona,
                time = "18:00",
                date = "12.07.2026",
                title = "Barcelona",
                location = "Bakı, Nərimanov rayonu"
            ),
            GameModel(
                logo = R.drawable.img_barcelona,
                time = "19:00",
                date = "13.07.2026",
                title = "Neftçi",
                location = "Bakı, Yasamal rayonu"
            ),
            GameModel(
                logo = R.drawable.img_barcelona,
                time = "20:00",
                date = "14.07.2026",
                title = "Qarabağ",
                location = "Bakı, Nəsimi rayonu"
            )
        )

        val gamesList = listOf(
            GameModel(
                logo = R.drawable.img_barcelona,
                time = null,
                date = "12.03.2019",
                title = "Derby komandası rəqib axtarır",
                location = "Nərimanov rayonu"
            ),
            GameModel(
                logo = R.drawable.img_barcelona,
                time = null,
                date = "13.03.2019",
                title = "Derby Azərbaycan\n klubu komandası\n rəqib axtarır.",
                location = "Yasamal rayonu"
            ),
            GameModel(
                logo = R.drawable.img_barcelona,
                time = null,
                date = "14.03.2019",
                title = "Derby komandası rəqib axtarır",
                location = "Binəqədi rayonu"
            ),
            GameModel(
                logo = R.drawable.img_barcelona,
                time = null,
                date = "15.03.2019",
                title = "Derby Azərbaycan\n klubu komandası\n rəqib axtarır",
                location = "Səbail rayonu"
            ),
            GameModel(
                logo = R.drawable.img_barcelona,
                time = null,
                date = "16.03.2019",
                title = "Derby komandası rəqib axtarır",
                location = "Nəsimi rayonu"
            ),
            GameModel(
                logo = R.drawable.img_barcelona,
                time = null,
                date = "17.03.2019",
                title = "Derby Azərbaycan\n klubu komandası\n rəqib axtarır",
                location = "Xəzər rayonu"
            )
        )

        binding.rvUpcomingGames.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        binding.rvUpcomingGames.adapter =
            GamesAdapter(upcomingList, true) { game ->
                val action = GamesFragmentDirections
                    .actionGamesFragmentToGamesDetailFragment(game.title)
                findNavController().navigate(action)
            }

        binding.rvGames.layoutManager =
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)

        binding.rvGames.adapter =
            GamesAdapter(gamesList, false) {
                findNavController().navigate(
                    getString(R.string.deeplink_games).toUri()
                )
            }

    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}