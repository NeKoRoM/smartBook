package androidx.media3.exoplayer.util;

import android.widget.TextView;
import androidx.media3.common.AbstractC2457c0;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.Format;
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
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.ExoPlayer;
import com.json.C14170v8;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
public class DebugTextViewHelper {

    /* JADX INFO: renamed from: a */
    private final ExoPlayer f43588a;

    /* JADX INFO: renamed from: b */
    private final TextView f43589b;

    /* JADX INFO: renamed from: c */
    private final Updater f43590c;

    /* JADX INFO: loaded from: classes14.dex */
    private final class Updater implements Player.Listener, Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ DebugTextViewHelper f43591b;

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onAudioAttributesChanged(AudioAttributes audioAttributes) {
            AbstractC2457c0.m32581a(this, audioAttributes);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onAvailableCommandsChanged(Player.Commands commands) {
            AbstractC2457c0.m32583c(this, commands);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onCues(CueGroup cueGroup) {
            AbstractC2457c0.m32584d(this, cueGroup);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onCues(List list) {
            AbstractC2457c0.m32585e(this, list);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onDeviceInfoChanged(DeviceInfo deviceInfo) {
            AbstractC2457c0.m32586f(this, deviceInfo);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onDeviceVolumeChanged(int i3, boolean z2) {
            AbstractC2457c0.m32587g(this, i3, z2);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onEvents(Player player, Player.Events events) {
            AbstractC2457c0.m32588h(this, player, events);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onIsLoadingChanged(boolean z2) {
            AbstractC2457c0.m32589i(this, z2);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onIsPlayingChanged(boolean z2) {
            AbstractC2457c0.m32590j(this, z2);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onLoadingChanged(boolean z2) {
            AbstractC2457c0.m32591k(this, z2);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onMaxSeekToPreviousPositionChanged(long j3) {
            AbstractC2457c0.m32592l(this, j3);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onMediaItemTransition(MediaItem mediaItem, int i3) {
            AbstractC2457c0.m32593m(this, mediaItem, i3);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onMediaMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC2457c0.m32594n(this, mediaMetadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onMetadata(Metadata metadata) {
            AbstractC2457c0.m32595o(this, metadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlayWhenReadyChanged(boolean z2, int i3) {
            this.f43591b.m36845i();
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
            AbstractC2457c0.m32597q(this, playbackParameters);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPlaybackStateChanged(int i3) {
            this.f43591b.m36845i();
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlaybackSuppressionReasonChanged(int i3) {
            AbstractC2457c0.m32599s(this, i3);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlayerError(PlaybackException playbackException) {
            AbstractC2457c0.m32600t(this, playbackException);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlayerErrorChanged(PlaybackException playbackException) {
            AbstractC2457c0.m32601u(this, playbackException);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlayerStateChanged(boolean z2, int i3) {
            AbstractC2457c0.m32602v(this, z2, i3);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPlaylistMetadataChanged(MediaMetadata mediaMetadata) {
            AbstractC2457c0.m32603w(this, mediaMetadata);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onPositionDiscontinuity(int i3) {
            AbstractC2457c0.m32604x(this, i3);
        }

        @Override // androidx.media3.common.Player.Listener
        public void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3) {
            this.f43591b.m36845i();
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onRenderedFirstFrame() {
            AbstractC2457c0.m32606z(this);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onRepeatModeChanged(int i3) {
            AbstractC2457c0.m32570A(this, i3);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onSeekBackIncrementChanged(long j3) {
            AbstractC2457c0.m32571B(this, j3);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onSeekForwardIncrementChanged(long j3) {
            AbstractC2457c0.m32572C(this, j3);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onShuffleModeEnabledChanged(boolean z2) {
            AbstractC2457c0.m32573D(this, z2);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onSkipSilenceEnabledChanged(boolean z2) {
            AbstractC2457c0.m32574E(this, z2);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onSurfaceSizeChanged(int i3, int i4) {
            AbstractC2457c0.m32575F(this, i3, i4);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onTimelineChanged(Timeline timeline, int i3) {
            AbstractC2457c0.m32576G(this, timeline, i3);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onTrackSelectionParametersChanged(TrackSelectionParameters trackSelectionParameters) {
            AbstractC2457c0.m32577H(this, trackSelectionParameters);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onTracksChanged(Tracks tracks) {
            AbstractC2457c0.m32578I(this, tracks);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onVideoSizeChanged(VideoSize videoSize) {
            AbstractC2457c0.m32579J(this, videoSize);
        }

        @Override // androidx.media3.common.Player.Listener
        public /* synthetic */ void onVolumeChanged(float f3) {
            AbstractC2457c0.m32580K(this, f3);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f43591b.m36845i();
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m36837b(ColorInfo colorInfo) {
        if (colorInfo == null || !colorInfo.m31795j()) {
            return "";
        }
        return " colr:" + colorInfo.m31796o();
    }

    /* JADX INFO: renamed from: d */
    private static String m36838d(DecoderCounters decoderCounters) {
        if (decoderCounters == null) {
            return "";
        }
        decoderCounters.m33465c();
        return " sib:" + decoderCounters.f40400d + " sb:" + decoderCounters.f40402f + " rb:" + decoderCounters.f40401e + " db:" + decoderCounters.f40403g + " mcdb:" + decoderCounters.f40405i + " dk:" + decoderCounters.f40406j;
    }

    /* JADX INFO: renamed from: e */
    private static String m36839e(float f3) {
        if (f3 == -1.0f || f3 == 1.0f) {
            return "";
        }
        return " par:" + String.format(Locale.US, "%.02f", Float.valueOf(f3));
    }

    /* JADX INFO: renamed from: g */
    private static String m36840g(long j3, int i3) {
        return i3 == 0 ? "N/A" : String.valueOf((long) (j3 / ((double) i3)));
    }

    /* JADX INFO: renamed from: a */
    protected String m36841a() {
        Format formatMo33511i = this.f43588a.mo33511i();
        DecoderCounters decoderCountersMo33509f = this.f43588a.mo33509f();
        if (formatMo33511i == null || decoderCountersMo33509f == null) {
            return "";
        }
        return "\n" + formatMo33511i.f38947n + "(id:" + formatMo33511i.f38936b + " hz:" + formatMo33511i.f38926B + " ch:" + formatMo33511i.f38925A + m36838d(decoderCountersMo33509f) + ")";
    }

    /* JADX INFO: renamed from: c */
    protected String m36842c() {
        return m36843f() + m36844h() + m36841a();
    }

    /* JADX INFO: renamed from: f */
    protected String m36843f() {
        String str;
        int playbackState = this.f43588a.getPlaybackState();
        if (playbackState == 1) {
            str = "idle";
        } else if (playbackState == 2) {
            str = "buffering";
        } else if (playbackState != 3) {
            str = playbackState != 4 ? "unknown" : C14170v8.h.f104175g0;
        } else {
            str = C14170v8.h.f104198s;
        }
        return String.format("playWhenReady:%s playbackState:%s item:%s", Boolean.valueOf(this.f43588a.getPlayWhenReady()), str, Integer.valueOf(this.f43588a.getCurrentMediaItemIndex()));
    }

    /* JADX INFO: renamed from: h */
    protected String m36844h() {
        Format formatMo33510h = this.f43588a.mo33510h();
        DecoderCounters decoderCountersMo33508e = this.f43588a.mo33508e();
        if (formatMo33510h == null || decoderCountersMo33508e == null) {
            return "";
        }
        return "\n" + formatMo33510h.f38947n + "(id:" + formatMo33510h.f38936b + " r:" + formatMo33510h.f38952s + "x" + formatMo33510h.f38953t + m36837b(formatMo33510h.f38959z) + m36839e(formatMo33510h.f38956w) + m36838d(decoderCountersMo33508e) + " vfpo: " + m36840g(decoderCountersMo33508e.f40407k, decoderCountersMo33508e.f40408l) + ")";
    }

    /* JADX INFO: renamed from: i */
    protected final void m36845i() {
        this.f43589b.setText(m36842c());
        this.f43589b.removeCallbacks(this.f43590c);
        this.f43589b.postDelayed(this.f43590c, 1000L);
    }
}
