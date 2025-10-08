package com.yanakudrinskaya.movie.ui.movies

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.yanakudrinskaya.movie.R
import com.yanakudrinskaya.movie.databinding.FragmentMoviesBinding
import com.yanakudrinskaya.movie.domain.models.Movie
import com.yanakudrinskaya.movie.presentation.movies.MoviesSearchViewModel
import com.yanakudrinskaya.movie.ui.movies.models.MoviesState
import com.yanakudrinskaya.movie.ui.details.fragment.DetailsFragment
import com.yanakudrinskaya.movie.ui.root.RootActivity
import com.yanakudrinskaya.movie.utils.debounce
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import org.koin.androidx.viewmodel.ext.android.viewModel

class MoviesFragment : Fragment() {

    companion object {
        private const val CLICK_DEBOUNCE_DELAY = 300L
    }

//    private val router: Router by inject()

    private lateinit var onMovieClickDebounce: (Movie) -> Unit

    private var adapter: MovieAdapter? = null

    private val viewModel by viewModel<MoviesSearchViewModel>()

//    private val adapter = MovieAdapter (
//        object : MovieAdapter.MovieClickListener {
//            override fun onMovieClick(movie: Movie) {
//                router.openFragment(
//                    DetailsFragment.newInstance(
//                        movieId = movie.id,
//                        posterUrl = movie.image
//                    )
//                )
//            }
//
//            override fun onFavoriteToggleClick(movie: Movie) {
//                // 1
//                viewModel.toggleFavorite(movie)
//            }
//
//        }
//    )

//    private val adapter = MovieAdapter (
//        object : MovieAdapter.MovieClickListener {
//            override fun onMovieClick(movie: Movie) {
//                findNavController().navigate(R.id.action_moviesFragment_to_detailsFragment,
//                    DetailsFragment.createArgs(movie.id, movie.image))
//            }
//
//            override fun onFavoriteToggleClick(movie: Movie) {
//                viewModel.toggleFavorite(movie)
//            }
//
//        }
//    )

//    private val adapter = MovieAdapter { movie ->
//        if (clickDebounce()) {
//            findNavController().navigate(R.id.action_moviesFragment_to_detailsFragment,
//                DetailsFragment.createArgs(movie.id, movie.image))
//
//        }
//    }

    private val handler = Handler(Looper.getMainLooper())



    private lateinit var binding: FragmentMoviesBinding

    private lateinit var queryInput: EditText
    private lateinit var placeholderMessage: TextView
    private lateinit var moviesList: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var textWatcher: TextWatcher

    private var isClickAllowed = true

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentMoviesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        placeholderMessage = binding.placeholderMessage
        queryInput = binding.queryInput
        moviesList = binding.movies
        progressBar = binding.progressBar

        adapter = MovieAdapter(object : MovieAdapter.MovieClickListener {
            override fun onMovieClick(movie: Movie) {
                (activity as RootActivity).animateBottomNavigationView()
                onMovieClickDebounce(movie)
            }

            override fun onFavoriteToggleClick(movie: Movie) {
                // Обработка добавления/удаления из избранного
                viewModel.toggleFavorite(movie)
            }
        })

        moviesList.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.VERTICAL, false)
        moviesList.adapter = adapter

        onMovieClickDebounce = debounce<Movie>(CLICK_DEBOUNCE_DELAY, viewLifecycleOwner.lifecycleScope, false) { movie ->
            findNavController().navigate(R.id.action_moviesFragment_to_detailsFragment,
                DetailsFragment.createArgs(movie.id, movie.image))
        }

        textWatcher = object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                viewModel.searchDebounce(
                    changedText = s?.toString() ?: ""
                )
            }

            override fun afterTextChanged(s: Editable?) {
            }
        }
        textWatcher?.let { queryInput.addTextChangedListener(it) }

        // Здесь пришлось заменить LifecycleOwner на ViewLifecycleOwner
        viewModel.observeState().observe(viewLifecycleOwner) {
            render(it)
        }

        // Здесь пришлось заменить LifecycleOwner на ViewLifecycleOwner
        viewModel.observeShowToast().observe(viewLifecycleOwner) {
            showToast(it)
        }
    }

//    private fun clickDebounce(): Boolean {
//        val current = isClickAllowed
//        if (isClickAllowed) {
//            isClickAllowed = false
//            viewLifecycleOwner.lifecycleScope.launch {
//                delay(CLICK_DEBOUNCE_DELAY)
//                isClickAllowed = true
//            }
//        }
//        return current
//    }

    override fun onDestroyView() {
        super.onDestroyView()
        adapter = null
        moviesList.adapter = null
        textWatcher?.let { queryInput.removeTextChangedListener(it) }
    }

    private fun showToast(additionalMessage: String?) {
        // Здесь пришлось поправить использование Context
        Toast.makeText(requireContext(), additionalMessage, Toast.LENGTH_LONG).show()
    }

    private fun render(state: MoviesState) {
        when (state) {
            is MoviesState.Content -> showContent(state.movies)
            is MoviesState.Empty -> showEmpty(state.message)
            is MoviesState.Error -> showError(state.errorMessage)
            is MoviesState.Loading -> showLoading()
        }
    }

    private fun showLoading() {
        moviesList.visibility = View.GONE
        placeholderMessage.visibility = View.GONE
        progressBar.visibility = View.VISIBLE
    }

    private fun showError(errorMessage: String) {
        moviesList.visibility = View.GONE
        placeholderMessage.visibility = View.VISIBLE
        progressBar.visibility = View.GONE

        placeholderMessage.text = errorMessage
    }

    private fun showEmpty(emptyMessage: String) {
        showError(emptyMessage)
    }

    private fun showContent(movies: List<Movie>) {
        moviesList.visibility = View.VISIBLE
        placeholderMessage.visibility = View.GONE
        progressBar.visibility = View.GONE

        adapter?.movies?.clear()
        adapter?.movies?.addAll(movies)
        adapter?.notifyDataSetChanged()
    }
//
//    private fun clickDebounce(): Boolean {
//        val current = isClickAllowed
//        if (isClickAllowed) {
//            isClickAllowed = false
//            handler.postDelayed({ isClickAllowed = true }, CLICK_DEBOUNCE_DELAY)
//        }
//        return current
//    }
}