package com.yasir.hisnalmuslim.di

import com.yasir.hisnalmuslim.app.AppViewModel
import com.yasir.hisnalmuslim.feature.favorites.FavoritesViewModel
import com.yasir.hisnalmuslim.feature.history.HistoryViewModel
import com.yasir.hisnalmuslim.feature.home.HomeViewModel
import com.yasir.hisnalmuslim.feature.reader.ReaderViewModel
import com.yasir.hisnalmuslim.feature.search.SearchViewModel
import com.yasir.hisnalmuslim.feature.settings.SettingsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::AppViewModel)
    viewModelOf(::HomeViewModel)
    viewModelOf(::SearchViewModel)
    viewModelOf(::ReaderViewModel)
    viewModelOf(::FavoritesViewModel)
    viewModelOf(::HistoryViewModel)
    viewModelOf(::SettingsViewModel)
}
