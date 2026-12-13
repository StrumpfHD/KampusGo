package com.sgu.kampusgo.repository

import com.sgu.kampusgo.data.EventsUiState
import com.sgu.kampusgo.data.remote.EventApiClient

// The only object that talks to the network client.
class EventRepository {
    suspend fun loadEvents(): EventsUiState = EventApiClient.loadEvents()
}
