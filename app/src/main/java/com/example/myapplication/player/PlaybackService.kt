package com.example.myapplication.player

import android.app.NotificationChannel
import android.app.NotificationManager
import android.os.Build
import androidx.core.content.getSystemService
import androidx.media3.common.AudioAttributes
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService

class PlaybackService : MediaSessionService() {

    private lateinit var player: ExoPlayer
    private lateinit var session: MediaSession

    override fun onCreate() {
        super.onCreate()

        // 알림 채널 26+ (Provider 사용 시 필요)
        if (Build.VERSION.SDK_INT >= 26) {
            val mgr = getSystemService<NotificationManager>()!!
            val ch = NotificationChannel(
                CHANNEL_ID, "Music Playback", NotificationManager.IMPORTANCE_LOW
            )
            mgr.createNotificationChannel(ch)
        }

        player = ExoPlayer.Builder(this).build().apply {
            setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(androidx.media3.common.C.USAGE_MEDIA)
                    .setContentType(androidx.media3.common.C.AUDIO_CONTENT_TYPE_MUSIC)
                    .build(), /* handleAudioFocus= */ true
            )
        }

        session = MediaSession.Builder(this, player).build()

        // 기본 알림 사용(자동). 커스텀 필요하면 Provider 주입:
        // setMediaNotificationProvider(MyNotificationProvider(this))
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo): MediaSession = session

    override fun onDestroy() {
        session.release()
        player.release()
        super.onDestroy()
    }

    companion object {
        const val CHANNEL_ID = "playback_channel"
        const val NOTI_ID = 1001
    }
}
