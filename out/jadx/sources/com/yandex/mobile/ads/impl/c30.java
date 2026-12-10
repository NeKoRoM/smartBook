package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import androidx.media3.common.AbstractC2457c0;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.Timeline;
import androidx.media3.common.TrackSelectionParameters;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.UnstableApi;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes14.dex */
public final class c30 implements Player.Listener {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21934kj f150757a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final h30 f150758b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ec1 f150759c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final pc1 f150760d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final jc1 f150761e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final dy1 f150762f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final sb1 f150763g;

    public c30(@NotNull C21934kj bindingControllerHolder, @NotNull h30 exoPlayerProvider, @NotNull ec1 playbackStateChangedListener, @NotNull pc1 playerStateChangedListener, @NotNull jc1 playerErrorListener, @NotNull dy1 timelineChangedListener, @NotNull sb1 playbackChangesHandler) {
        Intrinsics.m151744j(bindingControllerHolder, "bindingControllerHolder");
        Intrinsics.m151744j(exoPlayerProvider, "exoPlayerProvider");
        Intrinsics.m151744j(playbackStateChangedListener, "playbackStateChangedListener");
        Intrinsics.m151744j(playerStateChangedListener, "playerStateChangedListener");
        Intrinsics.m151744j(playerErrorListener, "playerErrorListener");
        Intrinsics.m151744j(timelineChangedListener, "timelineChangedListener");
        Intrinsics.m151744j(playbackChangesHandler, "playbackChangesHandler");
        this.f150757a = bindingControllerHolder;
        this.f150758b = exoPlayerProvider;
        this.f150759c = playbackStateChangedListener;
        this.f150760d = playerStateChangedListener;
        this.f150761e = playerErrorListener;
        this.f150762f = timelineChangedListener;
        this.f150763g = playbackChangesHandler;
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
        AbstractC2457c0.m32581a(this, audioAttributes);
    }

    @UnstableApi
    public /* bridge */ /* synthetic */ void onAudioSessionIdChanged(int i3) {
        AbstractC2457c0.m32582b(this, i3);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
        AbstractC2457c0.m32583c(this, commands);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onCues(CueGroup cueGroup) {
        AbstractC2457c0.m32584d(this, cueGroup);
    }

    @Override // androidx.media3.common.Player.Listener
    @UnstableApi
    @Deprecated
    public /* bridge */ /* synthetic */ void onCues(List list) {
        AbstractC2457c0.m32585e(this, list);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
        AbstractC2457c0.m32586f(this, deviceInfo);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onDeviceVolumeChanged(int i3, boolean z2) {
        AbstractC2457c0.m32587g(this, i3, z2);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onEvents(Player player, Player.Events events) {
        AbstractC2457c0.m32588h(this, player, events);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onIsLoadingChanged(boolean z2) {
        AbstractC2457c0.m32589i(this, z2);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onIsPlayingChanged(boolean z2) {
        AbstractC2457c0.m32590j(this, z2);
    }

    @Override // androidx.media3.common.Player.Listener
    @UnstableApi
    @Deprecated
    public /* bridge */ /* synthetic */ void onLoadingChanged(boolean z2) {
        AbstractC2457c0.m32591k(this, z2);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j3) {
        AbstractC2457c0.m32592l(this, j3);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onMediaItemTransition(@Nullable MediaItem mediaItem, int i3) {
        AbstractC2457c0.m32593m(this, mediaItem, i3);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
        AbstractC2457c0.m32594n(this, mediaMetadata);
    }

    @Override // androidx.media3.common.Player.Listener
    @UnstableApi
    public /* bridge */ /* synthetic */ void onMetadata(Metadata metadata) {
        AbstractC2457c0.m32595o(this, metadata);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayWhenReadyChanged(boolean z2, int i3) {
        Player playerM136892a = this.f150758b.m136892a();
        if (!this.f150757a.m138233b() || playerM136892a == null) {
            return;
        }
        this.f150760d.m139772a(z2, playerM136892a.getPlaybackState());
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        AbstractC2457c0.m32597q(this, playbackParameters);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlaybackStateChanged(int i3) {
        Player playerM136892a = this.f150758b.m136892a();
        if (!this.f150757a.m138233b() || playerM136892a == null) {
            return;
        }
        this.f150759c.m135755a(i3, playerM136892a);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i3) {
        AbstractC2457c0.m32599s(this, i3);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPlayerError(@NotNull PlaybackException error) {
        Intrinsics.m151744j(error, "error");
        this.f150761e.m137731a(error);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
        AbstractC2457c0.m32601u(this, playbackException);
    }

    @Override // androidx.media3.common.Player.Listener
    @UnstableApi
    @Deprecated
    public /* bridge */ /* synthetic */ void onPlayerStateChanged(boolean z2, int i3) {
        AbstractC2457c0.m32602v(this, z2, i3);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
        AbstractC2457c0.m32603w(this, mediaMetadata);
    }

    @Override // androidx.media3.common.Player.Listener
    @UnstableApi
    @Deprecated
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(int i3) {
        AbstractC2457c0.m32604x(this, i3);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onPositionDiscontinuity(@NotNull Player.PositionInfo oldPosition, @NotNull Player.PositionInfo newPosition, int i3) {
        Intrinsics.m151744j(oldPosition, "oldPosition");
        Intrinsics.m151744j(newPosition, "newPosition");
        this.f150763g.m140676a();
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onRenderedFirstFrame() {
        Player playerM136892a = this.f150758b.m136892a();
        if (playerM136892a != null) {
            onPlaybackStateChanged(playerM136892a.getPlaybackState());
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onRepeatModeChanged(int i3) {
        AbstractC2457c0.m32570A(this, i3);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onSeekBackIncrementChanged(long j3) {
        AbstractC2457c0.m32571B(this, j3);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onSeekForwardIncrementChanged(long j3) {
        AbstractC2457c0.m32572C(this, j3);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onShuffleModeEnabledChanged(boolean z2) {
        AbstractC2457c0.m32573D(this, z2);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onSkipSilenceEnabledChanged(boolean z2) {
        AbstractC2457c0.m32574E(this, z2);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onSurfaceSizeChanged(int i3, int i4) {
        AbstractC2457c0.m32575F(this, i3, i4);
    }

    @Override // androidx.media3.common.Player.Listener
    public final void onTimelineChanged(@NotNull Timeline timeline, int i3) {
        Intrinsics.m151744j(timeline, "timeline");
        this.f150762f.m135613a(timeline);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
        AbstractC2457c0.m32577H(this, trackSelectionParameters);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onTracksChanged(Tracks tracks) {
        AbstractC2457c0.m32578I(this, tracks);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
        AbstractC2457c0.m32579J(this, videoSize);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onVolumeChanged(float f3) {
        AbstractC2457c0.m32580K(this, f3);
    }
}
