package com.google.android.exoplayer2;

import android.os.Looper;
import android.view.SurfaceView;
import android.view.TextureView;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.video.VideoSize;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public class ForwardingPlayer implements Player {

    /* JADX INFO: renamed from: a */
    private final Player f73644a;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class ForwardingListener implements Player.Listener {

        /* JADX INFO: renamed from: b */
        private final ForwardingPlayer f73645b;

        /* JADX INFO: renamed from: c */
        private final Player.Listener f73646c;

        public ForwardingListener(ForwardingPlayer forwardingPlayer, Player.Listener listener) {
            this.f73645b = forwardingPlayer;
            this.f73646c = listener;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ForwardingListener)) {
                return false;
            }
            ForwardingListener forwardingListener = (ForwardingListener) obj;
            if (this.f73645b.equals(forwardingListener.f73645b)) {
                return this.f73646c.equals(forwardingListener.f73646c);
            }
            return false;
        }

        public int hashCode() {
            return (this.f73645b.hashCode() * 31) + this.f73646c.hashCode();
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            this.f73646c.onAudioAttributesChanged(audioAttributes);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onAvailableCommandsChanged(Player.Commands commands) {
            this.f73646c.onAvailableCommandsChanged(commands);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onCues(CueGroup cueGroup) {
            this.f73646c.onCues(cueGroup);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onCues(List list) {
            this.f73646c.onCues(list);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            this.f73646c.onDeviceInfoChanged(deviceInfo);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onDeviceVolumeChanged(int i3, boolean z2) {
            this.f73646c.onDeviceVolumeChanged(i3, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onIsLoadingChanged(boolean z2) {
            this.f73646c.onIsLoadingChanged(z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onIsPlayingChanged(boolean z2) {
            this.f73646c.onIsPlayingChanged(z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onLoadingChanged(boolean z2) {
            this.f73646c.onIsLoadingChanged(z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onMaxSeekToPreviousPositionChanged(long j3) {
            this.f73646c.onMaxSeekToPreviousPositionChanged(j3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onMediaItemTransition(MediaItem mediaItem, int i3) {
            this.f73646c.onMediaItemTransition(mediaItem, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            this.f73646c.onMediaMetadataChanged(mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onMetadata(Metadata metadata) {
            this.f73646c.onMetadata(metadata);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlayWhenReadyChanged(boolean z2, int i3) {
            this.f73646c.onPlayWhenReadyChanged(z2, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            this.f73646c.onPlaybackParametersChanged(playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlaybackStateChanged(int i3) {
            this.f73646c.onPlaybackStateChanged(i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlaybackSuppressionReasonChanged(int i3) {
            this.f73646c.onPlaybackSuppressionReasonChanged(i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlayerError(PlaybackException playbackException) {
            this.f73646c.onPlayerError(playbackException);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlayerErrorChanged(PlaybackException playbackException) {
            this.f73646c.onPlayerErrorChanged(playbackException);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlayerStateChanged(boolean z2, int i3) {
            this.f73646c.onPlayerStateChanged(z2, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            this.f73646c.onPlaylistMetadataChanged(mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPositionDiscontinuity(int i3) {
            this.f73646c.onPositionDiscontinuity(i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3) {
            this.f73646c.onPositionDiscontinuity(positionInfo, positionInfo2, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onRenderedFirstFrame() {
            this.f73646c.onRenderedFirstFrame();
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onRepeatModeChanged(int i3) {
            this.f73646c.onRepeatModeChanged(i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onSeekBackIncrementChanged(long j3) {
            this.f73646c.onSeekBackIncrementChanged(j3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onSeekForwardIncrementChanged(long j3) {
            this.f73646c.onSeekForwardIncrementChanged(j3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onShuffleModeEnabledChanged(boolean z2) {
            this.f73646c.onShuffleModeEnabledChanged(z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onSkipSilenceEnabledChanged(boolean z2) {
            this.f73646c.onSkipSilenceEnabledChanged(z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onSurfaceSizeChanged(int i3, int i4) {
            this.f73646c.onSurfaceSizeChanged(i3, i4);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onTimelineChanged(Timeline timeline, int i3) {
            this.f73646c.onTimelineChanged(timeline, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            this.f73646c.onTrackSelectionParametersChanged(trackSelectionParameters);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onTracksChanged(Tracks tracks) {
            this.f73646c.onTracksChanged(tracks);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onVideoSizeChanged(VideoSize videoSize) {
            this.f73646c.onVideoSizeChanged(videoSize);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onVolumeChanged(float f3) {
            this.f73646c.onVolumeChanged(f3);
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: A */
    public long mo67372A() {
        return this.f73644a.mo67372A();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: b */
    public void mo67380b(PlaybackParameters playbackParameters) {
        this.f73644a.mo67380b(playbackParameters);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: c */
    public PlaybackException mo67381c() {
        return this.f73644a.mo67381c();
    }

    @Override // com.google.android.exoplayer2.Player
    public void clearVideoSurfaceView(SurfaceView surfaceView) {
        this.f73644a.clearVideoSurfaceView(surfaceView);
    }

    @Override // com.google.android.exoplayer2.Player
    public void clearVideoTextureView(TextureView textureView) {
        this.f73644a.clearVideoTextureView(textureView);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: d */
    public long mo67197d() {
        return this.f73644a.mo67197d();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: g */
    public void mo67198g() {
        this.f73644a.mo67198g();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentPosition() {
        return this.f73644a.getContentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdGroupIndex() {
        return this.f73644a.getCurrentAdGroupIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdIndexInAdGroup() {
        return this.f73644a.getCurrentAdIndexInAdGroup();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentMediaItemIndex() {
        return this.f73644a.getCurrentMediaItemIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
        return this.f73644a.getCurrentPeriodIndex();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        return this.f73644a.getCurrentPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public Timeline getCurrentTimeline() {
        return this.f73644a.getCurrentTimeline();
    }

    @Override // com.google.android.exoplayer2.Player
    public Tracks getCurrentTracks() {
        return this.f73644a.getCurrentTracks();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        return this.f73644a.getDuration();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
        return this.f73644a.getPlayWhenReady();
    }

    @Override // com.google.android.exoplayer2.Player
    public PlaybackParameters getPlaybackParameters() {
        return this.f73644a.getPlaybackParameters();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        return this.f73644a.getPlaybackState();
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
        return this.f73644a.getRepeatMode();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getShuffleModeEnabled() {
        return this.f73644a.getShuffleModeEnabled();
    }

    @Override // com.google.android.exoplayer2.Player
    public long getTotalBufferedDuration() {
        return this.f73644a.getTotalBufferedDuration();
    }

    @Override // com.google.android.exoplayer2.Player
    public float getVolume() {
        return this.f73644a.getVolume();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean hasNextMediaItem() {
        return this.f73644a.hasNextMediaItem();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean hasPreviousMediaItem() {
        return this.f73644a.hasPreviousMediaItem();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isCurrentMediaItemDynamic() {
        return this.f73644a.isCurrentMediaItemDynamic();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isCurrentMediaItemLive() {
        return this.f73644a.isCurrentMediaItemLive();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isCurrentMediaItemSeekable() {
        return this.f73644a.isCurrentMediaItemSeekable();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isPlaying() {
        return this.f73644a.isPlaying();
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isPlayingAd() {
        return this.f73644a.isPlayingAd();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: j */
    public void mo67382j(Player.Listener listener) {
        this.f73644a.mo67382j(new ForwardingListener(this, listener));
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: k */
    public boolean mo67199k(int i3) {
        return this.f73644a.mo67199k(i3);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: l */
    public TrackSelectionParameters mo67383l() {
        return this.f73644a.mo67383l();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: n */
    public long mo67385n() {
        return this.f73644a.mo67385n();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: o */
    public void mo67386o(TrackSelectionParameters trackSelectionParameters) {
        this.f73644a.mo67386o(trackSelectionParameters);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: p */
    public long mo67387p() {
        return this.f73644a.mo67387p();
    }

    @Override // com.google.android.exoplayer2.Player
    public void pause() {
        this.f73644a.pause();
    }

    @Override // com.google.android.exoplayer2.Player
    public void play() {
        this.f73644a.play();
    }

    @Override // com.google.android.exoplayer2.Player
    public void prepare() {
        this.f73644a.prepare();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: q */
    public void mo67200q() {
        this.f73644a.mo67200q();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: r */
    public void mo67201r() {
        this.f73644a.mo67201r();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: s */
    public CueGroup mo67388s() {
        return this.f73644a.mo67388s();
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(int i3, long j3) {
        this.f73644a.seekTo(i3, j3);
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekTo(long j3) {
        this.f73644a.seekTo(j3);
    }

    @Override // com.google.android.exoplayer2.Player
    public void seekToDefaultPosition() {
        this.f73644a.seekToDefaultPosition();
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(boolean z2) {
        this.f73644a.setPlayWhenReady(z2);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(int i3) {
        this.f73644a.setRepeatMode(i3);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setShuffleModeEnabled(boolean z2) {
        this.f73644a.setShuffleModeEnabled(z2);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        this.f73644a.setVideoSurfaceView(surfaceView);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVideoTextureView(TextureView textureView) {
        this.f73644a.setVideoTextureView(textureView);
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVolume(float f3) {
        this.f73644a.setVolume(f3);
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop() {
        this.f73644a.stop();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: t */
    public Looper mo67389t() {
        return this.f73644a.mo67389t();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: u */
    public void mo67202u() {
        this.f73644a.mo67202u();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: w */
    public VideoSize mo67391w() {
        return this.f73644a.mo67391w();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: x */
    public void mo67392x(Player.Listener listener) {
        this.f73644a.mo67392x(new ForwardingListener(this, listener));
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: y */
    public void mo67203y() {
        this.f73644a.mo67203y();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: z */
    public MediaMetadata mo67393z() {
        return this.f73644a.mo67393z();
    }
}
