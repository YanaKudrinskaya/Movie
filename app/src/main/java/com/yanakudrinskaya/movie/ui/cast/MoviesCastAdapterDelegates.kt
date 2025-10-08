package com.yanakudrinskaya.movie.ui.cast

import com.hannesdorfmann.adapterdelegates4.dsl.adapterDelegateViewBinding
import com.yanakudrinskaya.movie.core.ui.RVItem
import com.yanakudrinskaya.movie.databinding.ListItemHeaderBinding
import com.yanakudrinskaya.movie.ui.cast.models.MoviesCastRVItem

// Делегат для заголовков на экране состава участников
fun movieCastHeaderDelegate() = adapterDelegateViewBinding<MoviesCastRVItem.HeaderItem, RVItem, ListItemHeaderBinding>(
    { layoutInflater, root -> ListItemHeaderBinding.inflate(layoutInflater, root, false) }
) {
    bind {
        binding.headerTextView.text = item.headerText
    }
}