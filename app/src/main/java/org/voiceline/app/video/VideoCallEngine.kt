package org.voiceline.app.video

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import org.voiceline.app.model.CallQuality

data class CallState(
    val joined: Boolean = false,
    val microphoneEnabled: Boolean = true,
    val cameraEnabled: Boolean = true,
    val speakerEnabled: Boolean = true,
    val remoteParticipantName: String? = null,
    val quality: CallQuality = CallQuality.GOOD,
    val elapsedSeconds: Int = 0
)

interface VideoCallEngine {
    val state: StateFlow<CallState>
    suspend fun join(roomUrl: String, meetingToken: String)
    suspend fun leave()
    fun setMicrophone(enabled: Boolean)
    fun setCamera(enabled: Boolean)
    fun setSpeaker(enabled: Boolean)
}

/**
 * Runs the complete consultation UI without credentials. Replace this binding with
 * DailyVideoCallEngine after your backend returns a private room URL and meeting token.
 */
class DemoVideoCallEngine : VideoCallEngine {
    private val mutableState = MutableStateFlow(CallState())
    override val state = mutableState.asStateFlow()

    override suspend fun join(roomUrl: String, meetingToken: String) {
        mutableState.value = mutableState.value.copy(joined = true, remoteParticipantName = "Dr Amina Okafor")
    }

    override suspend fun leave() { mutableState.value = CallState() }
    override fun setMicrophone(enabled: Boolean) { mutableState.value = mutableState.value.copy(microphoneEnabled = enabled) }
    override fun setCamera(enabled: Boolean) { mutableState.value = mutableState.value.copy(cameraEnabled = enabled) }
    override fun setSpeaker(enabled: Boolean) { mutableState.value = mutableState.value.copy(speakerEnabled = enabled) }
}
