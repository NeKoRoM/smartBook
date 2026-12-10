package com.p346my.target;

import android.content.Context;
import android.net.Uri;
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
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.source.MediaSource;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.p1 */
/* JADX INFO: loaded from: classes14.dex */
public final class C17970p1 implements Player.Listener, InterfaceC18083w {

    /* JADX INFO: renamed from: a */
    public final C18124y8 f128773a = C18124y8.m118361a(200);

    /* JADX INFO: renamed from: b */
    public final ExoPlayer f128774b;

    /* JADX INFO: renamed from: c */
    public final a f128775c;

    /* JADX INFO: renamed from: d */
    public InterfaceC18083w.a f128776d;

    /* JADX INFO: renamed from: e */
    public MediaSource f128777e;

    /* JADX INFO: renamed from: f */
    public Uri f128778f;

    /* JADX INFO: renamed from: g */
    public boolean f128779g;

    /* JADX INFO: renamed from: h */
    public boolean f128780h;

    /* JADX INFO: renamed from: com.my.target.p1$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public final int f128781a;

        /* JADX INFO: renamed from: b */
        public final ExoPlayer f128782b;

        /* JADX INFO: renamed from: c */
        public InterfaceC18083w.a f128783c;

        /* JADX INFO: renamed from: d */
        public int f128784d;

        /* JADX INFO: renamed from: e */
        public float f128785e;

        public a(int i3, ExoPlayer exoPlayer) {
            this.f128781a = i3;
            this.f128782b = exoPlayer;
        }

        /* JADX INFO: renamed from: a */
        public void m117568a(InterfaceC18083w.a aVar) {
            this.f128783c = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                float currentPosition = this.f128782b.getCurrentPosition() / 1000.0f;
                float duration = this.f128782b.getDuration() / 1000.0f;
                if (this.f128785e == currentPosition) {
                    this.f128784d++;
                } else {
                    InterfaceC18083w.a aVar = this.f128783c;
                    if (aVar != null) {
                        aVar.mo117233a(currentPosition, duration);
                    }
                    this.f128785e = currentPosition;
                    if (this.f128784d > 0) {
                        this.f128784d = 0;
                    }
                }
                if (this.f128784d > this.f128781a) {
                    InterfaceC18083w.a aVar2 = this.f128783c;
                    if (aVar2 != null) {
                        aVar2.mo117242m();
                    }
                    this.f128784d = 0;
                }
            } catch (Throwable th) {
                String str = "ExoVideoPlayer: Error - " + th.getMessage();
                AbstractC17864ja.m117087a(str);
                InterfaceC18083w.a aVar3 = this.f128783c;
                if (aVar3 != null) {
                    aVar3.mo117234a(str);
                }
            }
        }
    }

    public C17970p1(Context context) {
        ExoPlayer exoPlayerM33524e = new ExoPlayer.Builder(context).m33524e();
        this.f128774b = exoPlayerM33524e;
        exoPlayerM33524e.mo31919l(this);
        this.f128775c = new a(50, exoPlayerM33524e);
    }

    /* JADX INFO: renamed from: a */
    public static C17970p1 m117566a(Context context) {
        return new C17970p1(context);
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: a */
    public void mo116956a() {
        try {
            if (this.f128779g) {
                this.f128774b.setPlayWhenReady(true);
            } else {
                MediaSource mediaSource = this.f128777e;
                if (mediaSource != null) {
                    this.f128774b.mo33512j(mediaSource, true);
                    this.f128774b.prepare();
                }
            }
        } catch (Throwable th) {
            m117567a(th);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: a */
    public void mo116957a(Uri uri, Context context) {
        AbstractC17864ja.m117087a("ExoVideoPlayer: prepare to play video in ExoPlayer");
        this.f128778f = uri;
        this.f128780h = false;
        InterfaceC18083w.a aVar = this.f128776d;
        if (aVar != null) {
            aVar.mo117237e();
        }
        try {
            this.f128773a.m118363a(this.f128775c);
            this.f128774b.setPlayWhenReady(true);
            if (this.f128779g) {
                AbstractC17864ja.m117088b("ExoVideoPlayer: New source url not set! Will play previous video! started = true");
                return;
            }
            MediaSource mediaSourceM116721a = AbstractC17775e6.m116721a(uri, context);
            this.f128777e = mediaSourceM116721a;
            this.f128774b.mo33513m(mediaSourceM116721a);
            this.f128774b.prepare();
            AbstractC17864ja.m117087a("ExoVideoPlayer: Play new video in ExoPlayer");
        } catch (Throwable th) {
            String str = "ExoVideoPlayer: Error - " + th.getMessage();
            AbstractC17864ja.m117087a(str);
            InterfaceC18083w.a aVar2 = this.f128776d;
            if (aVar2 != null) {
                aVar2.mo117234a(str);
            }
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: a */
    public void mo116958a(Uri uri, C18099x c18099x) {
        mo116961a(c18099x);
        mo116957a(uri, c18099x.getContext());
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: a */
    public void mo116960a(InterfaceC18083w.a aVar) {
        this.f128776d = aVar;
        this.f128775c.m117568a(aVar);
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: a */
    public void mo116961a(C18099x c18099x) {
        try {
            if (c18099x != null) {
                c18099x.setExoPlayer(this.f128774b);
            } else {
                this.f128774b.setVideoTextureView(null);
            }
        } catch (Throwable th) {
            m117567a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m117567a(Throwable th) {
        String str = "ExoVideoPlayer: Error - " + th.getMessage();
        AbstractC17864ja.m117087a(str);
        InterfaceC18083w.a aVar = this.f128776d;
        if (aVar != null) {
            aVar.mo117234a(str);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: b */
    public void mo116962b() {
        try {
            setVolume(((double) this.f128774b.getVolume()) == 1.0d ? 0.0f : 1.0f);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("ExoVideoPlayer: error - " + th.getMessage());
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: c */
    public boolean mo116963c() {
        return this.f128779g && this.f128780h;
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: d */
    public void mo116964d() {
        try {
            this.f128774b.setVolume(0.2f);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("ExoVideoPlayer: Error - " + th.getMessage());
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    public void destroy() {
        this.f128778f = null;
        this.f128779g = false;
        this.f128780h = false;
        this.f128776d = null;
        this.f128773a.m118365b(this.f128775c);
        try {
            this.f128774b.setVideoTextureView(null);
            this.f128774b.stop();
            this.f128774b.release();
            this.f128774b.mo31918k(this);
        } catch (Throwable unused) {
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: e */
    public void mo116965e() {
        try {
            this.f128774b.setVolume(0.0f);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("ExoVideoPlayer: Error - " + th.getMessage());
        }
        InterfaceC18083w.a aVar = this.f128776d;
        if (aVar != null) {
            aVar.mo117232a(0.0f);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: f */
    public boolean mo116966f() {
        return this.f128779g;
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: g */
    public void mo116967g() {
        try {
            this.f128774b.seekTo(0L);
            this.f128774b.setPlayWhenReady(true);
        } catch (Throwable th) {
            m117567a(th);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    public float getDuration() {
        try {
            return this.f128774b.getDuration() / 1000.0f;
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("ExoVideoPlayer: Error - " + th.getMessage());
            return 0.0f;
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    public Uri getUri() {
        return this.f128778f;
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: h */
    public boolean mo116968h() {
        try {
            return this.f128774b.getVolume() == 0.0f;
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("ExoVideoPlayer: Error - " + th.getMessage());
            return false;
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: i */
    public void mo116969i() {
        try {
            this.f128774b.setVolume(1.0f);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("ExoVideoPlayer: Error - " + th.getMessage());
        }
        InterfaceC18083w.a aVar = this.f128776d;
        if (aVar != null) {
            aVar.mo117232a(1.0f);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    public boolean isPlaying() {
        return this.f128779g && !this.f128780h;
    }

    @Override // com.p346my.target.InterfaceC18083w
    /* JADX INFO: renamed from: j */
    public long mo116970j() {
        try {
            return this.f128774b.getCurrentPosition();
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("ExoVideoPlayer: Error - " + th.getMessage());
            return 0L;
        }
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
    public /* bridge */ /* synthetic */ void onPlayWhenReadyChanged(boolean z2, int i3) {
        AbstractC2457c0.m32596p(this, z2, i3);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaybackParametersChanged(PlaybackParameters playbackParameters) {
        AbstractC2457c0.m32597q(this, playbackParameters);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaybackStateChanged(int i3) {
        AbstractC2457c0.m32598r(this, i3);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlaybackSuppressionReasonChanged(int i3) {
        AbstractC2457c0.m32599s(this, i3);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlayerError(PlaybackException playbackException) {
        this.f128780h = false;
        this.f128779g = false;
        if (this.f128776d != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("ExoVideoPlayer: Error - ");
            sb.append(playbackException != null ? playbackException.getMessage() : "unknown video error");
            this.f128776d.mo117234a(sb.toString());
        }
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onPlayerErrorChanged(@Nullable PlaybackException playbackException) {
        AbstractC2457c0.m32601u(this, playbackException);
    }

    @Override // androidx.media3.common.Player.Listener
    public void onPlayerStateChanged(boolean z2, int i3) {
        if (i3 != 1) {
            if (i3 == 2) {
                AbstractC17864ja.m117087a("ExoVideoPlayer: Player state is changed to BUFFERING");
                if (!z2 || this.f128779g) {
                    return;
                }
            } else if (i3 == 3) {
                AbstractC17864ja.m117087a("ExoVideoPlayer: Player state is changed to READY");
                if (z2) {
                    InterfaceC18083w.a aVar = this.f128776d;
                    if (aVar != null) {
                        aVar.mo117244o();
                    }
                    if (!this.f128779g) {
                        this.f128779g = true;
                    } else if (this.f128780h) {
                        this.f128780h = false;
                        InterfaceC18083w.a aVar2 = this.f128776d;
                        if (aVar2 != null) {
                            aVar2.mo117238f();
                        }
                    }
                } else if (!this.f128780h) {
                    this.f128780h = true;
                    InterfaceC18083w.a aVar3 = this.f128776d;
                    if (aVar3 != null) {
                        aVar3.mo117236d();
                    }
                }
            } else {
                if (i3 != 4) {
                    return;
                }
                AbstractC17864ja.m117087a("ExoVideoPlayer: Player state is changed to ENDED");
                this.f128780h = false;
                this.f128779g = false;
                float duration = getDuration();
                InterfaceC18083w.a aVar4 = this.f128776d;
                if (aVar4 != null) {
                    aVar4.mo117233a(duration, duration);
                }
                InterfaceC18083w.a aVar5 = this.f128776d;
                if (aVar5 != null) {
                    aVar5.onVideoCompleted();
                }
            }
            this.f128773a.m118363a(this.f128775c);
            return;
        }
        AbstractC17864ja.m117087a("ExoVideoPlayer: Player state is changed to IDLE");
        if (this.f128779g) {
            this.f128779g = false;
            InterfaceC18083w.a aVar6 = this.f128776d;
            if (aVar6 != null) {
                aVar6.mo117241k();
            }
        }
        this.f128773a.m118365b(this.f128775c);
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
    public /* bridge */ /* synthetic */ void onPositionDiscontinuity(Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, int i3) {
        AbstractC2457c0.m32605y(this, positionInfo, positionInfo2, i3);
    }

    @Override // androidx.media3.common.Player.Listener
    public /* bridge */ /* synthetic */ void onRenderedFirstFrame() {
        AbstractC2457c0.m32606z(this);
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
    public /* bridge */ /* synthetic */ void onTimelineChanged(Timeline timeline, int i3) {
        AbstractC2457c0.m32576G(this, timeline, i3);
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

    @Override // com.p346my.target.InterfaceC18083w
    public void pause() {
        if (!this.f128779g || this.f128780h) {
            return;
        }
        try {
            this.f128774b.setPlayWhenReady(false);
        } catch (Throwable th) {
            m117567a(th);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    public void seekTo(long j3) {
        try {
            this.f128774b.seekTo(j3);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("ExoVideoPlayer: Error - " + th.getMessage());
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    public void setVolume(float f3) {
        try {
            this.f128774b.setVolume(f3);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("ExoVideoPlayer: Error - " + th.getMessage());
        }
        InterfaceC18083w.a aVar = this.f128776d;
        if (aVar != null) {
            aVar.mo117232a(f3);
        }
    }

    @Override // com.p346my.target.InterfaceC18083w
    public void stop() {
        try {
            this.f128774b.stop();
            this.f128774b.mo31777g();
        } catch (Throwable th) {
            m117567a(th);
        }
    }
}
