package com.yanakudrinskaya.movie.ui.root

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.yanakudrinskaya.movie.R
import com.yanakudrinskaya.movie.databinding.ActivityRootBinding

class RootActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRootBinding

    /*    // Заинжектили NavigatorHolder,
        // чтобы прикрепить к нему Navigator
        private val navigatorHolder: NavigatorHolder by inject()

        private val navigator = NavigatorImpl(
            fragmentContainerViewId = R.id.rootFragmentContainerView,
            fragmentManager = supportFragmentManager
        )*/

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityRootBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.rootFragmentContainerView) as NavHostFragment
        val navController = navHostFragment.navController

        binding.bottomNavigationView.setupWithNavController(navController)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            when (destination.id) {
                R.id.detailsFragment, R.id.moviesCastFragment -> {
                    binding.bottomNavigationView.visibility = View.GONE
                }

                else -> {
                    binding.bottomNavigationView.visibility = View.VISIBLE
                }
            }
        }



        /*
        //        if (savedInstanceState == null) {
        //            // С помощью навигатора открываем первый экран
        //            navigator.openFragment(
        //                MoviesFragment()
        //            )
        //        }*/
    }

    fun animateBottomNavigationView() {
        binding.bottomNavigationView.visibility = View.GONE
    }
    /*
    //    // Прикрепляем Navigator к NavigatorHolder
    //    override fun onResume() {
    //        super.onResume()
    //        navigatorHolder.attachNavigator(navigator)
    //    }
    //
    //    // Открепляем Navigator от NavigatorHolder
    //    override fun onPause() {
    //        super.onPause()
    //        navigatorHolder.detachNavigator()
    //    }*/
}