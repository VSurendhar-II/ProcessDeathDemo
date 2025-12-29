package com.example.processdeathdemo

import android.content.Intent
import android.util.Log
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.gson.Gson
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class MainViewModel(
    private val savedStateHandle: SavedStateHandle,
) : ViewModel() {

    companion object {
        private const val KEY_MEDIA_INFO = "mediaInfo"
    }

    val mediaInfo: StateFlow<MediaInfo> =
        savedStateHandle
            .getStateFlow(KEY_MEDIA_INFO, emptyMediaInfoStr)
            .map { json ->
                Gson().fromJson(json, MediaInfo::class.java)
            }
            .stateIn(
                viewModelScope,
                SharingStarted.WhileSubscribed(5_000),
                emptyMediaInfo
            )

    fun handleIntent(intent: Intent) {
        val newMediaInfo = MediaInfo(
            uri = intent.getStringExtra("videoUri") ?: "",
            timePassed = 0,
            fileName = intent.getStringExtra("fileName") ?: ""
        )
        Log.i("Surendhar TAG", "handleIntent: ${intent.extras?.getString("videoUri")}")
        Log.i("Surendhar TAG", "handleIntent: ${intent.extras?.getString("fileName")}")
        savedStateHandle[KEY_MEDIA_INFO] = Gson().toJson(newMediaInfo)
    }

}