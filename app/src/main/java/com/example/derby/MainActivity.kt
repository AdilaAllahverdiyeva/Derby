package com.example.derby

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.example.derby.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.navHostFragment) as NavHostFragment

        setSupportActionBar(binding.toolbar)

        supportActionBar?.setDisplayShowTitleEnabled(false)

        val navController = navHostFragment.navController

        navController.addOnDestinationChangedListener { _, destination, _ ->

            binding.bottomNav.isVisible =
                destination.id != R.id.gamesDetailFragment

            binding.toolbar.setupWithNavController(
                navController = navController,
                configuration = AppBarConfiguration(
                    setOf(
                       R.id.gamesFragment,
                        R.id.stadiumsFragment,
                        R.id.myTeamFragment,
                        R.id.notificationFragment,
                        R.id.messagesFragment
                    )
                )
            )
        }
        binding.bottomNav.setupWithNavController(navController)
    }
}

//timber ist et logcatda data goturule biler usb ile
//:application classi yaxsica arsdir sdk ve bezi seyleri init ettmek ucun
//build config ucun enable etmek lazimdi gradleda
//productname olan hisseye bax dynamic title
//alt paddingleri figmada gormek ucun
//constraint width true
//gonemargintop
//firebase mesaj gondermek
//launchmode altbolmelere yaxsi yaxsi bax
//dexter
//permission main activityde mes bildiris ucun icaze