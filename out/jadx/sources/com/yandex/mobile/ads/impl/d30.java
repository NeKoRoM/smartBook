package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.AbstractC9986n1;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.video.VideoSize;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes7.dex */
public final class d30 implements Player.Listener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C22007lj f151276a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final i30 f151277b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final fc1 f151278c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final qc1 f151279d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final kc1 f151280e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ey1 f151281f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final tb1 f151282g;

    public d30(@NotNull C22007lj bindingControllerHolder, @NotNull i30 exoPlayerProvider, @NotNull fc1 playbackStateChangedListener, @NotNull qc1 playerStateChangedListener, @NotNull kc1 playerErrorListener, @NotNull ey1 timelineChangedListener, @NotNull tb1 playbackChangesHandler) {
        Intrinsics.m151744j(bindingControllerHolder, "bindingControllerHolder");
        Intrinsics.m151744j(exoPlayerProvider, "exoPlayerProvider");
        Intrinsics.m151744j(playbackStateChangedListener, "playbackStateChangedListener");
        Intrinsics.m151744j(playerStateChangedListener, "playerStateChangedListener");
        Intrinsics.m151744j(playerErrorListener, "playerErrorListener");
        Intrinsics.m151744j(timelineChangedListener, "timelineChangedListener");
        Intrinsics.m151744j(playbackChangesHandler, "playbackChangesHandler");
        this.f151276a = bindingControllerHolder;
        this.f151277b = exoPlayerProvider;
        this.f151278c = playbackStateChangedListener;
        this.f151279d = playerStateChangedListener;
        this.f151280e = playerErrorListener;
        this.f151281f = timelineChangedListener;
        this.f151282g = playbackChangesHandler;
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
        AbstractC9986n1.m70413a(this, audioAttributes);
    }

    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i3) {
        AbstractC9986n1.m70414b(this, i3);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
        AbstractC9986n1.m70415c(this, commands);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onCues(CueGroup cueGroup) {
        AbstractC9986n1.m70416d(this, cueGroup);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
        AbstractC9986n1.m70417e(this, list);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
        AbstractC9986n1.m70418f(this, deviceInfo);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i3, boolean z2) {
        AbstractC9986n1.m70419g(this, i3, z2);
    }

    public /* bridge */ /* synthetic */ void onEvents(Player player, Player.Events events) {
        AbstractC9986n1.m70420h(this, player, events);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z2) {
        AbstractC9986n1.m70421i(this, z2);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z2) {
        AbstractC9986n1.m70422j(this, z2);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z2) {
        AbstractC9986n1.m70423k(this, z2);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j3) {
        AbstractC9986n1.m70424l(this, j3);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onMediaItemTransition(@Nullable MediaItem mediaItem, int i3) {
        AbstractC9986n1.m70425m(this, mediaItem, i3);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
        AbstractC9986n1.m70426n(this, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onMetadata(Metadata metadata) {
        AbstractC9986n1.m70427o(this, metadata);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPlayWhenReadyChanged(boolean z2, int i3) {
        Player playerM137209a = this.f151277b.m137209a();
        if (!this.f151276a.m138591b() || playerM137209a == null) {
            return;
        }
        this.f151279d.m140031a(z2, playerM137209a.getPlaybackState());
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        AbstractC9986n1.m70429q(this, playbackParameters);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPlaybackStateChanged(int i3) {
        Player playerM137209a = this.f151277b.m137209a();
        if (!this.f151276a.m138591b() || playerM137209a == null) {
            return;
        }
        this.f151278c.m136135a(i3, playerM137209a);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i3) {
        AbstractC9986n1.m70431s(this, i3);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPlayerError(@NotNull PlaybackException error) {
        Intrinsics.m151744j(error, "error");
        this.f151280e.m138121a(error);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
        AbstractC9986n1.m70433u(this, playbackException);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z2, int i3) {
        AbstractC9986n1.m70434v(this, z2, i3);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
        AbstractC9986n1.m70435w(this, mediaMetadata);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i3) {
        AbstractC9986n1.m70436x(this, i3);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onPositionDiscontinuity(@NotNull Player.PositionInfo oldPosition, @NotNull Player.PositionInfo newPosition, int i3) {
        Intrinsics.m151744j(oldPosition, "oldPosition");
        Intrinsics.m151744j(newPosition, "newPosition");
        this.f151282g.m141040a();
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onRenderedFirstFrame() {
        Player playerM137209a = this.f151277b.m137209a();
        if (playerM137209a != null) {
            onPlaybackStateChanged(playerM137209a.getPlaybackState());
        }
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i3) {
        AbstractC9986n1.m70402A(this, i3);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j3) {
        AbstractC9986n1.m70403B(this, j3);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j3) {
        AbstractC9986n1.m70404C(this, j3);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z2) {
        AbstractC9986n1.m70405D(this, z2);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z2) {
        AbstractC9986n1.m70406E(this, z2);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i3, int i4) {
        AbstractC9986n1.m70407F(this, i3, i4);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public final void onTimelineChanged(@NotNull Timeline timeline, int i3) {
        Intrinsics.m151744j(timeline, "timeline");
        this.f151281f.m136031a(timeline);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
        AbstractC9986n1.m70409H(this, trackSelectionParameters);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onTracksChanged(Tracks tracks) {
        AbstractC9986n1.m70410I(this, tracks);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
        AbstractC9986n1.m70411J(this, videoSize);
    }

    @Override // com.google.android.exoplayer2.Player.Listener
    public /* bridge */ /* synthetic */ void onVolumeChanged(float f3) {
        AbstractC9986n1.m70412K(this, f3);
    }
}
