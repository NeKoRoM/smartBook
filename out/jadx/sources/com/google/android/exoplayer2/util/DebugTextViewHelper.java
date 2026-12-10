package com.google.android.exoplayer2.util;

import android.widget.TextView;
import com.google.android.exoplayer2.AbstractC9986n1;
import com.google.android.exoplayer2.DeviceInfo;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.PlaybackException;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Player;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Tracks;
import com.google.android.exoplayer2.audio.AudioAttributes;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.android.exoplayer2.video.VideoSize;
import com.json.C14170v8;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public class DebugTextViewHelper {

    /* JADX INFO: renamed from: a */
    private final ExoPlayer f80440a;

    /* JADX INFO: renamed from: b */
    private final TextView f80441b;

    /* JADX INFO: renamed from: c */
    private final Updater f80442c;

    /* JADX INFO: loaded from: classes8.dex */
    private final class Updater implements Player.Listener, Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ DebugTextViewHelper f80443b;

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            AbstractC9986n1.m70413a(this, audioAttributes);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            AbstractC9986n1.m70415c(this, commands);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onCues(CueGroup cueGroup) {
            AbstractC9986n1.m70416d(this, cueGroup);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onCues(List list) {
            AbstractC9986n1.m70417e(this, list);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            AbstractC9986n1.m70418f(this, deviceInfo);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onDeviceVolumeChanged(int i3, boolean z2) {
            AbstractC9986n1.m70419g(this, i3, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onIsLoadingChanged(boolean z2) {
            AbstractC9986n1.m70421i(this, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onIsPlayingChanged(boolean z2) {
            AbstractC9986n1.m70422j(this, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onLoadingChanged(boolean z2) {
            AbstractC9986n1.m70423k(this, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j3) {
            AbstractC9986n1.m70424l(this, j3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i3) {
            AbstractC9986n1.m70425m(this, mediaItem, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC9986n1.m70426n(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onMetadata(Metadata metadata) {
            AbstractC9986n1.m70427o(this, metadata);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlayWhenReadyChanged(boolean z2, int i3) {
            this.f80443b.m73644i();
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            AbstractC9986n1.m70429q(this, playbackParameters);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPlaybackStateChanged(int i3) {
            this.f80443b.m73644i();
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i3) {
            AbstractC9986n1.m70431s(this, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            AbstractC9986n1.m70432t(this, playbackException);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            AbstractC9986n1.m70433u(this, playbackException);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlayerStateChanged(boolean z2, int i3) {
            AbstractC9986n1.m70434v(this, z2, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC9986n1.m70435w(this, mediaMetadata);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onPositionDiscontinuity(int i3) {
            AbstractC9986n1.m70436x(this, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3) {
            this.f80443b.m73644i();
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onRenderedFirstFrame() {
            AbstractC9986n1.m70438z(this);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onRepeatModeChanged(int i3) {
            AbstractC9986n1.m70402A(this, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onSeekBackIncrementChanged(long j3) {
            AbstractC9986n1.m70403B(this, j3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onSeekForwardIncrementChanged(long j3) {
            AbstractC9986n1.m70404C(this, j3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z2) {
            AbstractC9986n1.m70405D(this, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z2) {
            AbstractC9986n1.m70406E(this, z2);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onSurfaceSizeChanged(int i3, int i4) {
            AbstractC9986n1.m70407F(this, i3, i4);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onTimelineChanged(Timeline timeline, int i3) {
            AbstractC9986n1.m70408G(this, timeline, i3);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            AbstractC9986n1.m70409H(this, trackSelectionParameters);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onTracksChanged(Tracks tracks) {
            AbstractC9986n1.m70410I(this, tracks);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            AbstractC9986n1.m70411J(this, videoSize);
        }

        @Override // com.google.android.exoplayer2.Player.Listener
        public /* synthetic */ void onVolumeChanged(float f3) {
            AbstractC9986n1.m70412K(this, f3);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f80443b.m73644i();
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m73636b(ColorInfo colorInfo) {
        if (colorInfo == null || !colorInfo.m74100g()) {
            return "";
        }
        return " colr:" + colorInfo.m74101k();
    }

    /* JADX INFO: renamed from: d */
    private static String m73637d(DecoderCounters decoderCounters) {
        if (decoderCounters == null) {
            return "";
        }
        decoderCounters.m69060c();
        return " sib:" + decoderCounters.f75021d + " sb:" + decoderCounters.f75023f + " rb:" + decoderCounters.f75022e + " db:" + decoderCounters.f75024g + " mcdb:" + decoderCounters.f75026i + " dk:" + decoderCounters.f75027j;
    }

    /* JADX INFO: renamed from: e */
    private static String m73638e(float f3) {
        if (f3 == -1.0f || f3 == 1.0f) {
            return "";
        }
        return " par:" + String.format(Locale.US, "%.02f", Float.valueOf(f3));
    }

    /* JADX INFO: renamed from: g */
    private static String m73639g(long j3, int i3) {
        return i3 == 0 ? "N/A" : String.valueOf((long) (j3 / ((double) i3)));
    }

    /* JADX INFO: renamed from: a */
    protected String m73640a() {
        Format formatMo67274i = this.f80440a.mo67274i();
        DecoderCounters decoderCountersMo67272f = this.f80440a.mo67272f();
        if (formatMo67274i == null || decoderCountersMo67272f == null) {
            return "";
        }
        return "\n" + formatMo67274i.f73597n + "(id:" + formatMo67274i.f73586b + " hz:" + formatMo67274i.f73577B + " ch:" + formatMo67274i.f73576A + m73637d(decoderCountersMo67272f) + ")";
    }

    /* JADX INFO: renamed from: c */
    protected String m73641c() {
        return m73642f() + m73643h() + m73640a();
    }

    /* JADX INFO: renamed from: f */
    protected String m73642f() {
        String str;
        int playbackState = this.f80440a.getPlaybackState();
        if (playbackState == 1) {
            str = "idle";
        } else if (playbackState == 2) {
            str = "buffering";
        } else if (playbackState != 3) {
            str = playbackState != 4 ? "unknown" : C14170v8.h.f104175g0;
        } else {
            str = C14170v8.h.f104198s;
        }
        return String.format("playWhenReady:%s playbackState:%s item:%s", Boolean.valueOf(this.f80440a.getPlayWhenReady()), str, Integer.valueOf(this.f80440a.getCurrentMediaItemIndex()));
    }

    /* JADX INFO: renamed from: h */
    protected String m73643h() {
        Format formatMo67273h = this.f80440a.mo67273h();
        DecoderCounters decoderCountersMo67271e = this.f80440a.mo67271e();
        if (formatMo67273h == null || decoderCountersMo67271e == null) {
            return "";
        }
        return "\n" + formatMo67273h.f73597n + "(id:" + formatMo67273h.f73586b + " r:" + formatMo67273h.f73602s + "x" + formatMo67273h.f73603t + m73636b(formatMo67273h.f73609z) + m73638e(formatMo67273h.f73606w) + m73637d(decoderCountersMo67271e) + " vfpo: " + m73639g(decoderCountersMo67271e.f75028k, decoderCountersMo67271e.f75029l) + ")";
    }

    /* JADX INFO: renamed from: i */
    protected final void m73644i() {
        this.f80441b.setText(m73641c());
        this.f80441b.removeCallbacks(this.f80442c);
        this.f80441b.postDelayed(this.f80442c, 1000L);
    }
}
