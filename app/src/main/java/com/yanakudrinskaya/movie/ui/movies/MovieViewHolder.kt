package com.yanakudrinskaya.movie.ui.movies

import android.graphics.drawable.Drawable
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.yanakudrinskaya.movie.R
import com.yanakudrinskaya.movie.domain.models.Movie


class MovieViewHolder(
    parent: ViewGroup,
    private val clickListener: MovieAdapter.MovieClickListener,
) : RecyclerView.ViewHolder(
    LayoutInflater.from(parent.context).inflate(R.layout.movie_list_item, parent, false)
) {

    var cover: ImageView = itemView.findViewById(R.id.movie_image)
    var title: TextView = itemView.findViewById(R.id.movie_name)
    var description: TextView = itemView.findViewById(R.id.movie_description)

    var inFavoriteToggle: ImageView = itemView.findViewById(R.id.favorite)

    fun bind(movie: Movie) {
        Glide.with(itemView)
            .load(movie.image)
            .into(cover)

        title.text = movie.title
        description.text = movie.description

        inFavoriteToggle.setImageDrawable(getFavoriteToggleDrawable(movie.inFavorite))
        itemView.setOnClickListener { clickListener.onMovieClick(movie) }
        inFavoriteToggle.setOnClickListener { clickListener.onFavoriteToggleClick(movie)}
    }

    private fun getFavoriteToggleDrawable(inFavorite: Boolean): Drawable? {
        return itemView.context.getDrawable(
            if (inFavorite) R.drawable.active_favorite else R.drawable.inactive_favorite
        )
    }
}