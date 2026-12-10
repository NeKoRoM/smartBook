package com.google.android.exoplayer2;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.analytics.AnalyticsCollector;
import com.google.android.exoplayer2.analytics.AnalyticsListener;
import com.google.android.exoplayer2.analytics.MediaMetricsListener;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.audio.AbstractC9797b;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.MetadataOutput;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.ShuffleOrder;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.text.CueGroup;
import com.google.android.exoplayer2.text.TextOutput;
import com.google.android.exoplayer2.trackselection.TrackSelectionParameters;
import com.google.android.exoplayer2.trackselection.TrackSelector;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.ConditionVariable;
import com.google.android.exoplayer2.util.ListenerSet;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import com.google.android.exoplayer2.util.Size;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AbstractC10239c;
import com.google.android.exoplayer2.video.VideoDecoderOutputBufferRenderer;
import com.google.android.exoplayer2.video.VideoFrameMetadataListener;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import com.google.android.exoplayer2.video.VideoSize;
import com.google.android.exoplayer2.video.spherical.CameraMotionListener;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
final class ExoPlayerImpl extends BasePlayer implements ExoPlayer, ExoPlayer.AudioComponent, ExoPlayer.VideoComponent, ExoPlayer.TextComponent, ExoPlayer.DeviceComponent {

    /* JADX INFO: renamed from: A */
    private int f73409A;

    /* JADX INFO: renamed from: B */
    private ShuffleOrder f73410B;

    /* JADX INFO: renamed from: C */
    private Player.Commands f73411C;

    /* JADX INFO: renamed from: D */
    private MediaMetadata f73412D;

    /* JADX INFO: renamed from: E */
    private Format f73413E;

    /* JADX INFO: renamed from: F */
    private Format f73414F;

    /* JADX INFO: renamed from: G */
    private Object f73415G;

    /* JADX INFO: renamed from: H */
    private Surface f73416H;

    /* JADX INFO: renamed from: I */
    private SurfaceHolder f73417I;

    /* JADX INFO: renamed from: J */
    private SphericalGLSurfaceView f73418J;

    /* JADX INFO: renamed from: K */
    private boolean f73419K;

    /* JADX INFO: renamed from: L */
    private TextureView f73420L;

    /* JADX INFO: renamed from: M */
    private Size f73421M;

    /* JADX INFO: renamed from: N */
    private DecoderCounters f73422N;

    /* JADX INFO: renamed from: O */
    private DecoderCounters f73423O;

    /* JADX INFO: renamed from: P */
    private float f73424P;

    /* JADX INFO: renamed from: Q */
    private boolean f73425Q;

    /* JADX INFO: renamed from: R */
    private CueGroup f73426R;

    /* JADX INFO: renamed from: S */
    private boolean f73427S;

    /* JADX INFO: renamed from: T */
    private boolean f73428T;

    /* JADX INFO: renamed from: U */
    private PriorityTaskManager f73429U;

    /* JADX INFO: renamed from: V */
    private boolean f73430V;

    /* JADX INFO: renamed from: W */
    private VideoSize f73431W;

    /* JADX INFO: renamed from: X */
    private MediaMetadata f73432X;

    /* JADX INFO: renamed from: Y */
    private PlaybackInfo f73433Y;

    /* JADX INFO: renamed from: Z */
    private int f73434Z;

    /* JADX INFO: renamed from: a0 */
    private int f73435a0;

    /* JADX INFO: renamed from: b */
    final TrackSelectorResult f73436b;

    /* JADX INFO: renamed from: b0 */
    private long f73437b0;

    /* JADX INFO: renamed from: c */
    final Player.Commands f73438c;

    /* JADX INFO: renamed from: d */
    private final ConditionVariable f73439d;

    /* JADX INFO: renamed from: e */
    private final Player f73440e;

    /* JADX INFO: renamed from: f */
    private final Renderer[] f73441f;

    /* JADX INFO: renamed from: g */
    private final TrackSelector f73442g;

    /* JADX INFO: renamed from: h */
    private final ExoPlayerImplInternal.PlaybackInfoUpdateListener f73443h;

    /* JADX INFO: renamed from: i */
    private final ExoPlayerImplInternal f73444i;

    /* JADX INFO: renamed from: j */
    private final ListenerSet f73445j;

    /* JADX INFO: renamed from: k */
    private final CopyOnWriteArraySet f73446k;

    /* JADX INFO: renamed from: l */
    private final Timeline.Period f73447l;

    /* JADX INFO: renamed from: m */
    private final List f73448m;

    /* JADX INFO: renamed from: n */
    private final AnalyticsCollector f73449n;

    /* JADX INFO: renamed from: o */
    private final Looper f73450o;

    /* JADX INFO: renamed from: p */
    private final long f73451p;

    /* JADX INFO: renamed from: q */
    private final long f73452q;

    /* JADX INFO: renamed from: r */
    private final Clock f73453r;

    /* JADX INFO: renamed from: s */
    private final ComponentListener f73454s;

    /* JADX INFO: renamed from: t */
    private final FrameMetadataListener f73455t;

    /* JADX INFO: renamed from: u */
    private final AudioFocusManager f73456u;

    /* JADX INFO: renamed from: v */
    private final WakeLockManager f73457v;

    /* JADX INFO: renamed from: w */
    private final WifiLockManager f73458w;

    /* JADX INFO: renamed from: x */
    private final long f73459x;

    /* JADX INFO: renamed from: y */
    private int f73460y;

    /* JADX INFO: renamed from: z */
    private boolean f73461z;

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    private static final class Api31 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static PlayerId m67394a(Context context, ExoPlayerImpl exoPlayerImpl, boolean z2) {
            MediaMetricsListener mediaMetricsListenerM68571u0 = MediaMetricsListener.m68571u0(context);
            if (mediaMetricsListenerM68571u0 == null) {
                Log.m73742i("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new PlayerId(LogSessionId.LOG_SESSION_ID_NONE);
            }
            if (z2) {
                exoPlayerImpl.m67374D0(mediaMetricsListenerM68571u0);
            }
            return new PlayerId(mediaMetricsListenerM68571u0.m68572v0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    final class ComponentListener implements VideoRendererEventListener, AudioRendererEventListener, TextOutput, MetadataOutput, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.VideoSurfaceListener, AudioFocusManager.PlayerControl, AudioBecomingNoisyManager.EventListener, StreamVolumeManager.Listener, ExoPlayer.AudioOffloadListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ExoPlayerImpl f73462b;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: I */
        public /* synthetic */ void m67403I(Player.Listener listener) {
            listener.onMediaMetadataChanged(this.f73462b.f73412D);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: a */
        public void mo67409a(Exception exc) {
            this.f73462b.f73449n.mo68320a(exc);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: b */
        public void mo67410b(String str) {
            this.f73462b.f73449n.mo68321b(str);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: c */
        public void mo67411c(String str) {
            this.f73462b.f73449n.mo68322c(str);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: d */
        public void mo67412d(Exception exc) {
            this.f73462b.f73449n.mo68323d(exc);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: e */
        public void mo67413e(long j3, int i3) {
            this.f73462b.f73449n.mo68324e(j3, i3);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: f */
        public void mo67414f(long j3) {
            this.f73462b.f73449n.mo68325f(j3);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: g */
        public void mo67415g(Exception exc) {
            this.f73462b.f73449n.mo68326g(exc);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: h */
        public void mo67416h(Object obj, long j3) {
            this.f73462b.f73449n.mo68327h(obj, j3);
            if (this.f73462b.f73415G == obj) {
                this.f73462b.f73445j.m73730g(26, new C9859e0());
            }
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: i */
        public void mo67417i(int i3, long j3, long j4) {
            this.f73462b.f73449n.mo68328i(i3, j3, j4);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: j */
        public void mo67418j(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            this.f73462b.f73414F = format;
            this.f73462b.f73449n.mo68329j(format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: k */
        public void mo67419k(DecoderCounters decoderCounters) {
            this.f73462b.f73423O = decoderCounters;
            this.f73462b.f73449n.mo68330k(decoderCounters);
        }

        @Override // com.google.android.exoplayer2.AudioBecomingNoisyManager.EventListener
        /* JADX INFO: renamed from: l */
        public void mo67168l() {
            this.f73462b.m67282D1(false, -1, 3);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: m */
        public void mo67420m(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            this.f73462b.f73413E = format;
            this.f73462b.f73449n.mo68331m(format, decoderReuseEvaluation);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: n */
        public void mo67421n(DecoderCounters decoderCounters) {
            this.f73462b.f73449n.mo68332n(decoderCounters);
            this.f73462b.f73413E = null;
            this.f73462b.f73422N = null;
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: o */
        public void mo67422o(DecoderCounters decoderCounters) {
            this.f73462b.f73449n.mo68333o(decoderCounters);
            this.f73462b.f73414F = null;
            this.f73462b.f73423O = null;
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onAudioDecoderInitialized(String str, long j3, long j4) {
            this.f73462b.f73449n.onAudioDecoderInitialized(str, j3, j4);
        }

        @Override // com.google.android.exoplayer2.text.TextOutput
        public void onCues(final CueGroup cueGroup) {
            this.f73462b.f73426R = cueGroup;
            this.f73462b.f73445j.m73730g(27, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.b0
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onCues(cueGroup);
                }
            });
        }

        @Override // com.google.android.exoplayer2.text.TextOutput
        public void onCues(final List list) {
            this.f73462b.f73445j.m73730g(27, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.a0
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onCues(list);
                }
            });
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onDroppedFrames(int i3, long j3) {
            this.f73462b.f73449n.onDroppedFrames(i3, j3);
        }

        @Override // com.google.android.exoplayer2.metadata.MetadataOutput
        public void onMetadata(final Metadata metadata) {
            ExoPlayerImpl exoPlayerImpl = this.f73462b;
            exoPlayerImpl.f73432X = exoPlayerImpl.f73432X.m67750b().m67787K(metadata).m67784H();
            MediaMetadata mediaMetadataM67283E0 = this.f73462b.m67283E0();
            if (!mediaMetadataM67283E0.equals(this.f73462b.f73412D)) {
                this.f73462b.f73412D = mediaMetadataM67283E0;
                this.f73462b.f73445j.m73728e(14, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.c0
                    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        this.f74980a.m67403I((Player.Listener) obj);
                    }
                });
            }
            this.f73462b.f73445j.m73728e(28, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.d0
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMetadata(metadata);
                }
            });
            this.f73462b.f73445j.m73727c();
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        public void onSkipSilenceEnabledChanged(final boolean z2) {
            if (this.f73462b.f73425Q == z2) {
                return;
            }
            this.f73462b.f73425Q = z2;
            this.f73462b.f73445j.m73730g(23, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.h0
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onSkipSilenceEnabledChanged(z2);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
            this.f73462b.m67369y1(surfaceTexture);
            this.f73462b.m67353q1(i3, i4);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            this.f73462b.m67371z1(null);
            this.f73462b.m67353q1(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
            this.f73462b.m67353q1(i3, i4);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoDecoderInitialized(String str, long j3, long j4) {
            this.f73462b.f73449n.onVideoDecoderInitialized(str, j3, j4);
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        public void onVideoSizeChanged(final VideoSize videoSize) {
            this.f73462b.f73431W = videoSize;
            this.f73462b.f73445j.m73730g(25, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.g0
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onVideoSizeChanged(videoSize);
                }
            });
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: p */
        public void mo67423p(DecoderCounters decoderCounters) {
            this.f73462b.f73422N = decoderCounters;
            this.f73462b.f73449n.mo68334p(decoderCounters);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.VideoSurfaceListener
        /* JADX INFO: renamed from: q */
        public void mo67424q(Surface surface) {
            this.f73462b.m67371z1(null);
        }

        @Override // com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView.VideoSurfaceListener
        /* JADX INFO: renamed from: r */
        public void mo67425r(Surface surface) {
            this.f73462b.m67371z1(surface);
        }

        @Override // com.google.android.exoplayer2.StreamVolumeManager.Listener
        /* JADX INFO: renamed from: s */
        public void mo67426s(final int i3, final boolean z2) {
            this.f73462b.f73445j.m73730g(30, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.f0
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onDeviceVolumeChanged(i3, z2);
                }
            });
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
            this.f73462b.m67353q1(i4, i5);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (this.f73462b.f73419K) {
                this.f73462b.m67371z1(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (this.f73462b.f73419K) {
                this.f73462b.m67371z1(null);
            }
            this.f73462b.m67353q1(0, 0);
        }

        @Override // com.google.android.exoplayer2.AudioFocusManager.PlayerControl
        /* JADX INFO: renamed from: t */
        public void mo67185t(float f3) {
            this.f73462b.m67365w1();
        }

        @Override // com.google.android.exoplayer2.AudioFocusManager.PlayerControl
        /* JADX INFO: renamed from: u */
        public void mo67186u(int i3) {
            boolean playWhenReady = this.f73462b.getPlayWhenReady();
            this.f73462b.m67282D1(playWhenReady, i3, ExoPlayerImpl.m67300P0(playWhenReady, i3));
        }

        @Override // com.google.android.exoplayer2.ExoPlayer.AudioOffloadListener
        /* JADX INFO: renamed from: v */
        public void mo67275v(boolean z2) {
            this.f73462b.m67286G1();
        }

        @Override // com.google.android.exoplayer2.video.VideoRendererEventListener
        /* JADX INFO: renamed from: w */
        public /* synthetic */ void mo67427w(Format format) {
            AbstractC10239c.m74315i(this, format);
        }

        @Override // com.google.android.exoplayer2.ExoPlayer.AudioOffloadListener
        /* JADX INFO: renamed from: x */
        public /* synthetic */ void mo67276x(boolean z2) {
            AbstractC9858e.m69263a(this, z2);
        }

        @Override // com.google.android.exoplayer2.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: y */
        public /* synthetic */ void mo67428y(Format format) {
            AbstractC9797b.m69017f(this, format);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class FrameMetadataListener implements VideoFrameMetadataListener, CameraMotionListener, PlayerMessage.Target {

        /* JADX INFO: renamed from: b */
        private VideoFrameMetadataListener f73463b;

        /* JADX INFO: renamed from: c */
        private CameraMotionListener f73464c;

        /* JADX INFO: renamed from: d */
        private VideoFrameMetadataListener f73465d;

        /* JADX INFO: renamed from: f */
        private CameraMotionListener f73466f;

        @Override // com.google.android.exoplayer2.video.spherical.CameraMotionListener
        /* JADX INFO: renamed from: a */
        public void mo67429a(long j3, float[] fArr) {
            CameraMotionListener cameraMotionListener = this.f73466f;
            if (cameraMotionListener != null) {
                cameraMotionListener.mo67429a(j3, fArr);
            }
            CameraMotionListener cameraMotionListener2 = this.f73464c;
            if (cameraMotionListener2 != null) {
                cameraMotionListener2.mo67429a(j3, fArr);
            }
        }

        @Override // com.google.android.exoplayer2.video.spherical.CameraMotionListener
        /* JADX INFO: renamed from: b */
        public void mo67430b() {
            CameraMotionListener cameraMotionListener = this.f73466f;
            if (cameraMotionListener != null) {
                cameraMotionListener.mo67430b();
            }
            CameraMotionListener cameraMotionListener2 = this.f73464c;
            if (cameraMotionListener2 != null) {
                cameraMotionListener2.mo67430b();
            }
        }

        @Override // com.google.android.exoplayer2.video.VideoFrameMetadataListener
        /* JADX INFO: renamed from: d */
        public void mo67431d(long j3, long j4, Format format, MediaFormat mediaFormat) {
            VideoFrameMetadataListener videoFrameMetadataListener = this.f73465d;
            if (videoFrameMetadataListener != null) {
                videoFrameMetadataListener.mo67431d(j3, j4, format, mediaFormat);
            }
            VideoFrameMetadataListener videoFrameMetadataListener2 = this.f73463b;
            if (videoFrameMetadataListener2 != null) {
                videoFrameMetadataListener2.mo67431d(j3, j4, format, mediaFormat);
            }
        }

        @Override // com.google.android.exoplayer2.PlayerMessage.Target
        public void handleMessage(int i3, Object obj) {
            if (i3 == 7) {
                this.f73463b = (VideoFrameMetadataListener) obj;
                return;
            }
            if (i3 == 8) {
                this.f73464c = (CameraMotionListener) obj;
                return;
            }
            if (i3 != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.f73465d = null;
                this.f73466f = null;
            } else {
                this.f73465d = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.f73466f = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class MediaSourceHolderSnapshot implements MediaSourceInfoHolder {

        /* JADX INFO: renamed from: a */
        private final Object f73467a;

        /* JADX INFO: renamed from: b */
        private Timeline f73468b;

        @Override // com.google.android.exoplayer2.MediaSourceInfoHolder
        /* JADX INFO: renamed from: a */
        public Object mo67432a() {
            return this.f73467a;
        }

        @Override // com.google.android.exoplayer2.MediaSourceInfoHolder
        /* JADX INFO: renamed from: b */
        public Timeline mo67433b() {
            return this.f73468b;
        }
    }

    static {
        ExoPlayerLibraryInfo.m67563a("goog.exo.exoplayer");
    }

    /* JADX INFO: renamed from: B1 */
    private void m67279B1(ExoPlaybackException exoPlaybackException) {
        PlaybackInfo playbackInfo = this.f73433Y;
        PlaybackInfo playbackInfoM67989c = playbackInfo.m67989c(playbackInfo.f73993b);
        playbackInfoM67989c.f74007p = playbackInfoM67989c.f74009r;
        playbackInfoM67989c.f74008q = 0L;
        PlaybackInfo playbackInfoM67994h = playbackInfoM67989c.m67994h(1);
        if (exoPlaybackException != null) {
            playbackInfoM67994h = playbackInfoM67994h.m67992f(exoPlaybackException);
        }
        this.f73409A++;
        this.f73444i.m67542d1();
        m67284E1(playbackInfoM67994h, 0, 1, false, 5, C16907C.TIME_UNSET, -1, false);
    }

    /* JADX INFO: renamed from: C1 */
    private void m67281C1() {
        Player.Commands commands = this.f73411C;
        Player.Commands commandsM73971H = Util.m73971H(this.f73440e, this.f73438c);
        this.f73411C = commandsM73971H;
        if (commandsM73971H.equals(commands)) {
            return;
        }
        this.f73445j.m73728e(13, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.p
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                this.f76850a.m67319Z0((Player.Listener) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D1 */
    public void m67282D1(boolean z2, int i3, int i4) {
        int i5 = 0;
        boolean z3 = z2 && i3 != -1;
        if (z3 && i3 != 1) {
            i5 = 1;
        }
        PlaybackInfo playbackInfoM67987a = this.f73433Y;
        if (playbackInfoM67987a.f74003l == z3 && playbackInfoM67987a.f74004m == i5) {
            return;
        }
        this.f73409A++;
        if (playbackInfoM67987a.f74006o) {
            playbackInfoM67987a = playbackInfoM67987a.m67987a();
        }
        PlaybackInfo playbackInfoM67991e = playbackInfoM67987a.m67991e(z3, i5);
        this.f73444i.m67534M0(z3, i5);
        m67284E1(playbackInfoM67991e, 0, i4, false, 5, C16907C.TIME_UNSET, -1, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public MediaMetadata m67283E0() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.m68261u()) {
            return this.f73432X;
        }
        return this.f73432X.m67750b().m67786J(currentTimeline.m68260r(getCurrentMediaItemIndex(), this.f73324a).f74262d.f73664g).m67784H();
    }

    /* JADX INFO: renamed from: E1 */
    private void m67284E1(final PlaybackInfo playbackInfo, final int i3, final int i4, boolean z2, final int i5, long j3, int i6, boolean z3) {
        PlaybackInfo playbackInfo2 = this.f73433Y;
        this.f73433Y = playbackInfo;
        boolean zEquals = playbackInfo2.f73992a.equals(playbackInfo.f73992a);
        Pair pairM67290J0 = m67290J0(playbackInfo, playbackInfo2, z2, i5, !zEquals, z3);
        boolean zBooleanValue = ((Boolean) pairM67290J0.first).booleanValue();
        final int iIntValue = ((Integer) pairM67290J0.second).intValue();
        MediaMetadata mediaMetadataM67283E0 = this.f73412D;
        final MediaItem mediaItem = null;
        if (zBooleanValue) {
            if (!playbackInfo.f73992a.m68261u()) {
                mediaItem = playbackInfo.f73992a.m68260r(playbackInfo.f73992a.mo67160l(playbackInfo.f73993b.f77055a, this.f73447l).f74234d, this.f73324a).f74262d;
            }
            this.f73432X = MediaMetadata.f73800K;
        }
        if (zBooleanValue || !playbackInfo2.f74001j.equals(playbackInfo.f74001j)) {
            this.f73432X = this.f73432X.m67750b().m67788L(playbackInfo.f74001j).m67784H();
            mediaMetadataM67283E0 = m67283E0();
        }
        boolean zEquals2 = mediaMetadataM67283E0.equals(this.f73412D);
        this.f73412D = mediaMetadataM67283E0;
        boolean z4 = playbackInfo2.f74003l != playbackInfo.f74003l;
        boolean z5 = playbackInfo2.f73996e != playbackInfo.f73996e;
        if (z5 || z4) {
            m67286G1();
        }
        boolean z6 = playbackInfo2.f73998g;
        boolean z7 = playbackInfo.f73998g;
        boolean z8 = z6 != z7;
        if (z8) {
            m67285F1(z7);
        }
        if (!zEquals) {
            this.f73445j.m73728e(0, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.f
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m67321a1(playbackInfo, i3, (Player.Listener) obj);
                }
            });
        }
        if (z2) {
            final Player.PositionInfo positionInfoM67305S0 = m67305S0(i5, playbackInfo2, i6);
            final Player.PositionInfo positionInfoM67303R0 = m67303R0(j3);
            this.f73445j.m73728e(11, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.v
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m67323b1(i5, positionInfoM67305S0, positionInfoM67303R0, (Player.Listener) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f73445j.m73728e(1, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.w
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaItemTransition(mediaItem, iIntValue);
                }
            });
        }
        if (playbackInfo2.f73997f != playbackInfo.f73997f) {
            this.f73445j.m73728e(10, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.x
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m67327d1(playbackInfo, (Player.Listener) obj);
                }
            });
            if (playbackInfo.f73997f != null) {
                this.f73445j.m73728e(10, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.y
                    @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ExoPlayerImpl.m67329e1(playbackInfo, (Player.Listener) obj);
                    }
                });
            }
        }
        TrackSelectorResult trackSelectorResult = playbackInfo2.f74000i;
        TrackSelectorResult trackSelectorResult2 = playbackInfo.f74000i;
        if (trackSelectorResult != trackSelectorResult2) {
            this.f73442g.mo72770g(trackSelectorResult2.f79474e);
            this.f73445j.m73728e(2, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.z
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m67331f1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (!zEquals2) {
            final MediaMetadata mediaMetadata = this.f73412D;
            this.f73445j.m73728e(14, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.g
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaMetadataChanged(mediaMetadata);
                }
            });
        }
        if (z8) {
            this.f73445j.m73728e(3, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.h
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m67335h1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (z5 || z4) {
            this.f73445j.m73728e(-1, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.i
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m67337i1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (z5) {
            this.f73445j.m73728e(4, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.j
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m67339j1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (z4) {
            this.f73445j.m73728e(5, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.q
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m67341k1(playbackInfo, i4, (Player.Listener) obj);
                }
            });
        }
        if (playbackInfo2.f74004m != playbackInfo.f74004m) {
            this.f73445j.m73728e(6, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.s
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m67343l1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (playbackInfo2.m67998m() != playbackInfo.m67998m()) {
            this.f73445j.m73728e(7, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.t
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m67345m1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (!playbackInfo2.f74005n.equals(playbackInfo.f74005n)) {
            this.f73445j.m73728e(12, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.u
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m67347n1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        m67281C1();
        this.f73445j.m73727c();
        if (playbackInfo2.f74006o != playbackInfo.f74006o) {
            Iterator it = this.f73446k.iterator();
            while (it.hasNext()) {
                ((ExoPlayer.AudioOffloadListener) it.next()).mo67275v(playbackInfo.f74006o);
            }
        }
    }

    /* JADX INFO: renamed from: F1 */
    private void m67285F1(boolean z2) {
        PriorityTaskManager priorityTaskManager = this.f73429U;
        if (priorityTaskManager != null) {
            if (z2 && !this.f73430V) {
                priorityTaskManager.m73890a(0);
                this.f73430V = true;
            } else {
                if (z2 || !this.f73430V) {
                    return;
                }
                priorityTaskManager.m73893d(0);
                this.f73430V = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G1 */
    public void m67286G1() {
        int playbackState = getPlaybackState();
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                this.f73457v.m68316a(getPlayWhenReady() && !m67377K0());
                this.f73458w.m68318a(getPlayWhenReady());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.f73457v.m68316a(false);
        this.f73458w.m68318a(false);
    }

    /* JADX INFO: renamed from: H0 */
    private Timeline m67287H0() {
        return new PlaylistTimeline(this.f73448m, this.f73410B);
    }

    /* JADX INFO: renamed from: H1 */
    private void m67288H1() {
        this.f73439d.m73628c();
        if (Thread.currentThread() != mo67389t().getThread()) {
            String strM73963D = Util.m73963D("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), mo67389t().getThread().getName());
            if (this.f73427S) {
                throw new IllegalStateException(strM73963D);
            }
            Log.m73743j("ExoPlayerImpl", strM73963D, this.f73428T ? null : new IllegalStateException());
            this.f73428T = true;
        }
    }

    /* JADX INFO: renamed from: I0 */
    private PlayerMessage m67289I0(PlayerMessage.Target target) {
        int iM67296N0 = m67296N0(this.f73433Y);
        ExoPlayerImplInternal exoPlayerImplInternal = this.f73444i;
        return new PlayerMessage(exoPlayerImplInternal, target, this.f73433Y.f73992a, iM67296N0 == -1 ? 0 : iM67296N0, this.f73453r, exoPlayerImplInternal.m67548y());
    }

    /* JADX INFO: renamed from: J0 */
    private Pair m67290J0(PlaybackInfo playbackInfo, PlaybackInfo playbackInfo2, boolean z2, int i3, boolean z3, boolean z4) {
        Timeline timeline = playbackInfo2.f73992a;
        Timeline timeline2 = playbackInfo.f73992a;
        if (timeline2.m68261u() && timeline.m68261u()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i4 = 3;
        if (timeline2.m68261u() != timeline.m68261u()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (timeline.m68260r(timeline.mo67160l(playbackInfo2.f73993b.f77055a, this.f73447l).f74234d, this.f73324a).f74260b.equals(timeline2.m68260r(timeline2.mo67160l(playbackInfo.f73993b.f77055a, this.f73447l).f74234d, this.f73324a).f74260b)) {
            if (z2 && i3 == 0 && playbackInfo2.f73993b.f77058d < playbackInfo.f73993b.f77058d) {
                return new Pair(Boolean.TRUE, 0);
            }
            return (z2 && i3 == 1 && z4) ? new Pair(Boolean.TRUE, 2) : new Pair(Boolean.FALSE, -1);
        }
        if (z2 && i3 == 0) {
            i4 = 1;
        } else if (z2 && i3 == 1) {
            i4 = 2;
        } else if (!z3) {
            throw new IllegalStateException();
        }
        return new Pair(Boolean.TRUE, Integer.valueOf(i4));
    }

    /* JADX INFO: renamed from: L0 */
    private long m67292L0(PlaybackInfo playbackInfo) {
        if (!playbackInfo.f73993b.m70807c()) {
            return Util.m74032h1(m67294M0(playbackInfo));
        }
        playbackInfo.f73992a.mo67160l(playbackInfo.f73993b.f77055a, this.f73447l);
        return playbackInfo.f73994c == C16907C.TIME_UNSET ? playbackInfo.f73992a.m68260r(m67296N0(playbackInfo), this.f73324a).m68290d() : this.f73447l.m68279q() + Util.m74032h1(playbackInfo.f73994c);
    }

    /* JADX INFO: renamed from: M0 */
    private long m67294M0(PlaybackInfo playbackInfo) {
        if (playbackInfo.f73992a.m68261u()) {
            return Util.m73960B0(this.f73437b0);
        }
        long jM67997l = playbackInfo.f74006o ? playbackInfo.m67997l() : playbackInfo.f74009r;
        return playbackInfo.f73993b.m70807c() ? jM67997l : m67355r1(playbackInfo.f73992a, playbackInfo.f73993b, jM67997l);
    }

    /* JADX INFO: renamed from: N0 */
    private int m67296N0(PlaybackInfo playbackInfo) {
        return playbackInfo.f73992a.m68261u() ? this.f73434Z : playbackInfo.f73992a.mo67160l(playbackInfo.f73993b.f77055a, this.f73447l).f74234d;
    }

    /* JADX INFO: renamed from: O0 */
    private Pair m67298O0(Timeline timeline, Timeline timeline2, int i3, long j3) {
        boolean zM68261u = timeline.m68261u();
        long j4 = C16907C.TIME_UNSET;
        if (zM68261u || timeline2.m68261u()) {
            boolean z2 = !timeline.m68261u() && timeline2.m68261u();
            int i4 = z2 ? -1 : i3;
            if (!z2) {
                j4 = j3;
            }
            return m67351p1(timeline2, i4, j4);
        }
        Pair pairM68258n = timeline.m68258n(this.f73324a, this.f73447l, i3, Util.m73960B0(j3));
        Object obj = ((Pair) Util.m74036j(pairM68258n)).first;
        if (timeline2.mo67156f(obj) != -1) {
            return pairM68258n;
        }
        Object objM67527v0 = ExoPlayerImplInternal.m67527v0(this.f73324a, this.f73447l, this.f73460y, this.f73461z, obj, timeline, timeline2);
        if (objM67527v0 == null) {
            return m67351p1(timeline2, -1, C16907C.TIME_UNSET);
        }
        timeline2.mo67160l(objM67527v0, this.f73447l);
        int i5 = this.f73447l.f74234d;
        return m67351p1(timeline2, i5, timeline2.m68260r(i5, this.f73324a).m68290d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P0 */
    public static int m67300P0(boolean z2, int i3) {
        return (!z2 || i3 == 1) ? 1 : 2;
    }

    /* JADX INFO: renamed from: R0 */
    private Player.PositionInfo m67303R0(long j3) {
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        int iMo67156f;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (this.f73433Y.f73992a.m68261u()) {
            obj = null;
            mediaItem = null;
            obj2 = null;
            iMo67156f = -1;
        } else {
            PlaybackInfo playbackInfo = this.f73433Y;
            Object obj3 = playbackInfo.f73993b.f77055a;
            playbackInfo.f73992a.mo67160l(obj3, this.f73447l);
            iMo67156f = this.f73433Y.f73992a.mo67156f(obj3);
            obj2 = obj3;
            obj = this.f73433Y.f73992a.m68260r(currentMediaItemIndex, this.f73324a).f74260b;
            mediaItem = this.f73324a.f74262d;
        }
        long jM74032h1 = Util.m74032h1(j3);
        long jM74032h2 = this.f73433Y.f73993b.m70807c() ? Util.m74032h1(m67307T0(this.f73433Y)) : jM74032h1;
        MediaSource.MediaPeriodId mediaPeriodId = this.f73433Y.f73993b;
        return new Player.PositionInfo(obj, currentMediaItemIndex, mediaItem, obj2, iMo67156f, jM74032h1, jM74032h2, mediaPeriodId.f77056b, mediaPeriodId.f77057c);
    }

    /* JADX INFO: renamed from: S0 */
    private Player.PositionInfo m67305S0(int i3, PlaybackInfo playbackInfo, int i4) {
        int i5;
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        int i6;
        long jM67307T0;
        long jM67307T1;
        Timeline.Period period = new Timeline.Period();
        if (playbackInfo.f73992a.m68261u()) {
            i5 = i4;
            obj = null;
            mediaItem = null;
            obj2 = null;
            i6 = -1;
        } else {
            Object obj3 = playbackInfo.f73993b.f77055a;
            playbackInfo.f73992a.mo67160l(obj3, period);
            int i7 = period.f74234d;
            int iMo67156f = playbackInfo.f73992a.mo67156f(obj3);
            Object obj4 = playbackInfo.f73992a.m68260r(i7, this.f73324a).f74260b;
            mediaItem = this.f73324a.f74262d;
            obj2 = obj3;
            i6 = iMo67156f;
            obj = obj4;
            i5 = i7;
        }
        if (i3 == 0) {
            if (playbackInfo.f73993b.m70807c()) {
                MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f73993b;
                jM67307T0 = period.m68267e(mediaPeriodId.f77056b, mediaPeriodId.f77057c);
                jM67307T1 = m67307T0(playbackInfo);
            } else {
                jM67307T0 = playbackInfo.f73993b.f77059e != -1 ? m67307T0(this.f73433Y) : period.f74236g + period.f74235f;
                jM67307T1 = jM67307T0;
            }
        } else if (playbackInfo.f73993b.m70807c()) {
            jM67307T0 = playbackInfo.f74009r;
            jM67307T1 = m67307T0(playbackInfo);
        } else {
            jM67307T0 = period.f74236g + playbackInfo.f74009r;
            jM67307T1 = jM67307T0;
        }
        long jM74032h1 = Util.m74032h1(jM67307T0);
        long jM74032h2 = Util.m74032h1(jM67307T1);
        MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f73993b;
        return new Player.PositionInfo(obj, i5, mediaItem, obj2, i6, jM74032h1, jM74032h2, mediaPeriodId2.f77056b, mediaPeriodId2.f77057c);
    }

    /* JADX INFO: renamed from: T0 */
    private static long m67307T0(PlaybackInfo playbackInfo) {
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        playbackInfo.f73992a.mo67160l(playbackInfo.f73993b.f77055a, period);
        return playbackInfo.f73994c == C16907C.TIME_UNSET ? playbackInfo.f73992a.m68260r(period.f74234d, window).m68291e() : period.m68280r() + playbackInfo.f73994c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public /* synthetic */ void m67319Z0(Player.Listener listener) {
        listener.onAvailableCommandsChanged(this.f73411C);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static /* synthetic */ void m67321a1(PlaybackInfo playbackInfo, int i3, Player.Listener listener) {
        listener.onTimelineChanged(playbackInfo.f73992a, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public static /* synthetic */ void m67323b1(int i3, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(i3);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public static /* synthetic */ void m67327d1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlayerErrorChanged(playbackInfo.f73997f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public static /* synthetic */ void m67329e1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlayerError(playbackInfo.f73997f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static /* synthetic */ void m67331f1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onTracksChanged(playbackInfo.f74000i.f79473d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public static /* synthetic */ void m67335h1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onLoadingChanged(playbackInfo.f73998g);
        listener.onIsLoadingChanged(playbackInfo.f73998g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public static /* synthetic */ void m67337i1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlayerStateChanged(playbackInfo.f74003l, playbackInfo.f73996e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public static /* synthetic */ void m67339j1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlaybackStateChanged(playbackInfo.f73996e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public static /* synthetic */ void m67341k1(PlaybackInfo playbackInfo, int i3, Player.Listener listener) {
        listener.onPlayWhenReadyChanged(playbackInfo.f74003l, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l1 */
    public static /* synthetic */ void m67343l1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlaybackSuppressionReasonChanged(playbackInfo.f74004m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public static /* synthetic */ void m67345m1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onIsPlayingChanged(playbackInfo.m67998m());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n1 */
    public static /* synthetic */ void m67347n1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlaybackParametersChanged(playbackInfo.f74005n);
    }

    /* JADX INFO: renamed from: o1 */
    private PlaybackInfo m67349o1(PlaybackInfo playbackInfo, Timeline timeline, Pair pair) {
        Assertions.m73582a(timeline.m68261u() || pair != null);
        Timeline timeline2 = playbackInfo.f73992a;
        long jM67292L0 = m67292L0(playbackInfo);
        PlaybackInfo playbackInfoM67996j = playbackInfo.m67996j(timeline);
        if (timeline.m68261u()) {
            MediaSource.MediaPeriodId mediaPeriodIdM67986k = PlaybackInfo.m67986k();
            long jM73960B0 = Util.m73960B0(this.f73437b0);
            PlaybackInfo playbackInfoM67989c = playbackInfoM67996j.m67990d(mediaPeriodIdM67986k, jM73960B0, jM73960B0, jM73960B0, 0L, TrackGroupArray.f77301f, this.f73436b, ImmutableList.m80208z()).m67989c(mediaPeriodIdM67986k);
            playbackInfoM67989c.f74007p = playbackInfoM67989c.f74009r;
            return playbackInfoM67989c;
        }
        Object obj = playbackInfoM67996j.f73993b.f77055a;
        boolean zEquals = obj.equals(((Pair) Util.m74036j(pair)).first);
        MediaSource.MediaPeriodId mediaPeriodId = !zEquals ? new MediaSource.MediaPeriodId(pair.first) : playbackInfoM67996j.f73993b;
        long jLongValue = ((Long) pair.second).longValue();
        long jM73960B1 = Util.m73960B0(jM67292L0);
        if (!timeline2.m68261u()) {
            jM73960B1 -= timeline2.mo67160l(obj, this.f73447l).m68280r();
        }
        if (!zEquals || jLongValue < jM73960B1) {
            Assertions.m73588g(!mediaPeriodId.m70807c());
            PlaybackInfo playbackInfoM67989c2 = playbackInfoM67996j.m67990d(mediaPeriodId, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? TrackGroupArray.f77301f : playbackInfoM67996j.f73999h, !zEquals ? this.f73436b : playbackInfoM67996j.f74000i, !zEquals ? ImmutableList.m80208z() : playbackInfoM67996j.f74001j).m67989c(mediaPeriodId);
            playbackInfoM67989c2.f74007p = jLongValue;
            return playbackInfoM67989c2;
        }
        if (jLongValue == jM73960B1) {
            int iMo67156f = timeline.mo67156f(playbackInfoM67996j.f74002k.f77055a);
            if (iMo67156f == -1 || timeline.m68257j(iMo67156f, this.f73447l).f74234d != timeline.mo67160l(mediaPeriodId.f77055a, this.f73447l).f74234d) {
                timeline.mo67160l(mediaPeriodId.f77055a, this.f73447l);
                long jM68267e = mediaPeriodId.m70807c() ? this.f73447l.m68267e(mediaPeriodId.f77056b, mediaPeriodId.f77057c) : this.f73447l.f74235f;
                playbackInfoM67996j = playbackInfoM67996j.m67990d(mediaPeriodId, playbackInfoM67996j.f74009r, playbackInfoM67996j.f74009r, playbackInfoM67996j.f73995d, jM68267e - playbackInfoM67996j.f74009r, playbackInfoM67996j.f73999h, playbackInfoM67996j.f74000i, playbackInfoM67996j.f74001j).m67989c(mediaPeriodId);
                playbackInfoM67996j.f74007p = jM68267e;
            }
        } else {
            Assertions.m73588g(!mediaPeriodId.m70807c());
            long jMax = Math.max(0L, playbackInfoM67996j.f74008q - (jLongValue - jM73960B1));
            long j3 = playbackInfoM67996j.f74007p;
            if (playbackInfoM67996j.f74002k.equals(playbackInfoM67996j.f73993b)) {
                j3 = jLongValue + jMax;
            }
            playbackInfoM67996j = playbackInfoM67996j.m67990d(mediaPeriodId, jLongValue, jLongValue, jLongValue, jMax, playbackInfoM67996j.f73999h, playbackInfoM67996j.f74000i, playbackInfoM67996j.f74001j);
            playbackInfoM67996j.f74007p = j3;
        }
        return playbackInfoM67996j;
    }

    /* JADX INFO: renamed from: p1 */
    private Pair m67351p1(Timeline timeline, int i3, long j3) {
        if (timeline.m68261u()) {
            this.f73434Z = i3;
            if (j3 == C16907C.TIME_UNSET) {
                j3 = 0;
            }
            this.f73437b0 = j3;
            this.f73435a0 = 0;
            return null;
        }
        if (i3 == -1 || i3 >= timeline.mo68033t()) {
            i3 = timeline.mo67155e(this.f73461z);
            j3 = timeline.m68260r(i3, this.f73324a).m68290d();
        }
        return timeline.m68258n(this.f73324a, this.f73447l, i3, Util.m73960B0(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public void m67353q1(final int i3, final int i4) {
        if (i3 == this.f73421M.m73900b() && i4 == this.f73421M.m73899a()) {
            return;
        }
        this.f73421M = new Size(i3, i4);
        this.f73445j.m73730g(24, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.n
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onSurfaceSizeChanged(i3, i4);
            }
        });
        m67363v1(2, 14, new Size(i3, i4));
    }

    /* JADX INFO: renamed from: r1 */
    private long m67355r1(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j3) {
        timeline.mo67160l(mediaPeriodId.f77055a, this.f73447l);
        return j3 + this.f73447l.m68280r();
    }

    /* JADX INFO: renamed from: s1 */
    private PlaybackInfo m67357s1(PlaybackInfo playbackInfo, int i3, int i4) {
        int iM67296N0 = m67296N0(playbackInfo);
        long jM67292L0 = m67292L0(playbackInfo);
        Timeline timeline = playbackInfo.f73992a;
        int size = this.f73448m.size();
        this.f73409A++;
        m67359t1(i3, i4);
        Timeline timelineM67287H0 = m67287H0();
        PlaybackInfo playbackInfoM67349o1 = m67349o1(playbackInfo, timelineM67287H0, m67298O0(timeline, timelineM67287H0, iM67296N0, jM67292L0));
        int i5 = playbackInfoM67349o1.f73996e;
        if (i5 != 1 && i5 != 4 && i3 < i4 && i4 == size && iM67296N0 >= playbackInfoM67349o1.f73992a.mo68033t()) {
            playbackInfoM67349o1 = playbackInfoM67349o1.m67994h(4);
        }
        this.f73444i.m67546j0(i3, i4, this.f73410B);
        return playbackInfoM67349o1;
    }

    /* JADX INFO: renamed from: t1 */
    private void m67359t1(int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            this.f73448m.remove(i5);
        }
        this.f73410B = this.f73410B.mo70997a(i3, i4);
    }

    /* JADX INFO: renamed from: u1 */
    private void m67361u1() {
        if (this.f73418J != null) {
            m67289I0(this.f73455t).m68028n(10000).m68027m(null).m68026l();
            this.f73418J.m74366i(this.f73454s);
            this.f73418J = null;
        }
        TextureView textureView = this.f73420L;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f73454s) {
                Log.m73742i("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f73420L.setSurfaceTextureListener(null);
            }
            this.f73420L = null;
        }
        SurfaceHolder surfaceHolder = this.f73417I;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f73454s);
            this.f73417I = null;
        }
    }

    /* JADX INFO: renamed from: v1 */
    private void m67363v1(int i3, int i4, Object obj) {
        for (Renderer renderer : this.f73441f) {
            if (renderer.getTrackType() == i3) {
                m67289I0(renderer).m68028n(i4).m68027m(obj).m68026l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w1 */
    public void m67365w1() {
        m67363v1(1, 2, Float.valueOf(this.f73424P * this.f73456u.m67181f()));
    }

    /* JADX INFO: renamed from: x1 */
    private void m67367x1(SurfaceHolder surfaceHolder) {
        this.f73419K = false;
        this.f73417I = surfaceHolder;
        surfaceHolder.addCallback(this.f73454s);
        Surface surface = this.f73417I.getSurface();
        if (surface == null || !surface.isValid()) {
            m67353q1(0, 0);
        } else {
            Rect surfaceFrame = this.f73417I.getSurfaceFrame();
            m67353q1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y1 */
    public void m67369y1(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m67371z1(surface);
        this.f73416H = surface;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z1 */
    public void m67371z1(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        for (Renderer renderer : this.f73441f) {
            if (renderer.getTrackType() == 2) {
                arrayList.add(m67289I0(renderer).m68028n(1).m68027m(obj).m68026l());
            }
        }
        Object obj2 = this.f73415G;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((PlayerMessage) it.next()).m68015a(this.f73459x);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z2 = true;
            }
            Object obj3 = this.f73415G;
            Surface surface = this.f73416H;
            if (obj3 == surface) {
                surface.release();
                this.f73416H = null;
            }
        }
        this.f73415G = obj;
        if (z2) {
            m67279B1(ExoPlaybackException.m67268m(new ExoTimeoutException(3), 1003));
        }
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: A */
    public long mo67372A() {
        m67288H1();
        return this.f73451p;
    }

    /* JADX INFO: renamed from: A1 */
    public void m67373A1(SurfaceHolder surfaceHolder) {
        m67288H1();
        if (surfaceHolder == null) {
            m67375F0();
            return;
        }
        m67361u1();
        this.f73419K = true;
        this.f73417I = surfaceHolder;
        surfaceHolder.addCallback(this.f73454s);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            m67371z1(null);
            m67353q1(0, 0);
        } else {
            m67371z1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            m67353q1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: renamed from: D0 */
    public void m67374D0(AnalyticsListener analyticsListener) {
        this.f73449n.mo68336w((AnalyticsListener) Assertions.m73586e(analyticsListener));
    }

    @Override // com.google.android.exoplayer2.BasePlayer
    /* JADX INFO: renamed from: F */
    public void mo67196F(int i3, long j3, int i4, boolean z2) {
        m67288H1();
        Assertions.m73582a(i3 >= 0);
        this.f73449n.mo68335q();
        Timeline timeline = this.f73433Y.f73992a;
        if (timeline.m68261u() || i3 < timeline.mo68033t()) {
            this.f73409A++;
            if (isPlayingAd()) {
                Log.m73742i("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate = new ExoPlayerImplInternal.PlaybackInfoUpdate(this.f73433Y);
                playbackInfoUpdate.m67558b(1);
                this.f73443h.m67562a(playbackInfoUpdate);
                return;
            }
            PlaybackInfo playbackInfoM67994h = this.f73433Y;
            int i5 = playbackInfoM67994h.f73996e;
            if (i5 == 3 || (i5 == 4 && !timeline.m68261u())) {
                playbackInfoM67994h = this.f73433Y.m67994h(2);
            }
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            PlaybackInfo playbackInfoM67349o1 = m67349o1(playbackInfoM67994h, timeline, m67351p1(timeline, i3, j3));
            this.f73444i.m67547x0(timeline, i3, Util.m73960B0(j3));
            m67284E1(playbackInfoM67349o1, 0, 1, true, 1, m67294M0(playbackInfoM67349o1), currentMediaItemIndex, z2);
        }
    }

    /* JADX INFO: renamed from: F0 */
    public void m67375F0() {
        m67288H1();
        m67361u1();
        m67371z1(null);
        m67353q1(0, 0);
    }

    /* JADX INFO: renamed from: G0 */
    public void m67376G0(SurfaceHolder surfaceHolder) {
        m67288H1();
        if (surfaceHolder == null || surfaceHolder != this.f73417I) {
            return;
        }
        m67375F0();
    }

    /* JADX INFO: renamed from: K0 */
    public boolean m67377K0() {
        m67288H1();
        return this.f73433Y.f74006o;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] */
    public ExoPlaybackException mo67381c() {
        m67288H1();
        return this.f73433Y.f73997f;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: a */
    public void mo67379a(int i3, int i4) {
        m67288H1();
        Assertions.m73582a(i3 >= 0 && i4 >= i3);
        int size = this.f73448m.size();
        int iMin = Math.min(i4, size);
        if (i3 >= size || i3 == iMin) {
            return;
        }
        PlaybackInfo playbackInfoM67357s1 = m67357s1(this.f73433Y, i3, iMin);
        m67284E1(playbackInfoM67357s1, 0, 1, !playbackInfoM67357s1.f73993b.f77055a.equals(this.f73433Y.f73993b.f77055a), 4, m67294M0(playbackInfoM67357s1), -1, false);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: b */
    public void mo67380b(PlaybackParameters playbackParameters) {
        m67288H1();
        if (playbackParameters == null) {
            playbackParameters = PlaybackParameters.f74011f;
        }
        if (this.f73433Y.f74005n.equals(playbackParameters)) {
            return;
        }
        PlaybackInfo playbackInfoM67993g = this.f73433Y.m67993g(playbackParameters);
        this.f73409A++;
        this.f73444i.m67535O0(playbackParameters);
        m67284E1(playbackInfoM67993g, 0, 1, false, 5, C16907C.TIME_UNSET, -1, false);
    }

    @Override // com.google.android.exoplayer2.Player
    public void clearVideoSurfaceView(SurfaceView surfaceView) {
        m67288H1();
        m67376G0(surfaceView == null ? null : surfaceView.getHolder());
    }

    @Override // com.google.android.exoplayer2.Player
    public void clearVideoTextureView(TextureView textureView) {
        m67288H1();
        if (textureView == null || textureView != this.f73420L) {
            return;
        }
        m67375F0();
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* JADX INFO: renamed from: e */
    public DecoderCounters mo67271e() {
        m67288H1();
        return this.f73422N;
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* JADX INFO: renamed from: f */
    public DecoderCounters mo67272f() {
        m67288H1();
        return this.f73423O;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getContentPosition() {
        m67288H1();
        return m67292L0(this.f73433Y);
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdGroupIndex() {
        m67288H1();
        if (isPlayingAd()) {
            return this.f73433Y.f73993b.f77056b;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentAdIndexInAdGroup() {
        m67288H1();
        if (isPlayingAd()) {
            return this.f73433Y.f73993b.f77057c;
        }
        return -1;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentMediaItemIndex() {
        m67288H1();
        int iM67296N0 = m67296N0(this.f73433Y);
        if (iM67296N0 == -1) {
            return 0;
        }
        return iM67296N0;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getCurrentPeriodIndex() {
        m67288H1();
        if (this.f73433Y.f73992a.m68261u()) {
            return this.f73435a0;
        }
        PlaybackInfo playbackInfo = this.f73433Y;
        return playbackInfo.f73992a.mo67156f(playbackInfo.f73993b.f77055a);
    }

    @Override // com.google.android.exoplayer2.Player
    public long getCurrentPosition() {
        m67288H1();
        return Util.m74032h1(m67294M0(this.f73433Y));
    }

    @Override // com.google.android.exoplayer2.Player
    public Timeline getCurrentTimeline() {
        m67288H1();
        return this.f73433Y.f73992a;
    }

    @Override // com.google.android.exoplayer2.Player
    public Tracks getCurrentTracks() {
        m67288H1();
        return this.f73433Y.f74000i.f79473d;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getDuration() {
        m67288H1();
        if (!isPlayingAd()) {
            return mo67197d();
        }
        PlaybackInfo playbackInfo = this.f73433Y;
        MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f73993b;
        playbackInfo.f73992a.mo67160l(mediaPeriodId.f77055a, this.f73447l);
        return Util.m74032h1(this.f73447l.m68267e(mediaPeriodId.f77056b, mediaPeriodId.f77057c));
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getPlayWhenReady() {
        m67288H1();
        return this.f73433Y.f74003l;
    }

    @Override // com.google.android.exoplayer2.Player
    public PlaybackParameters getPlaybackParameters() {
        m67288H1();
        return this.f73433Y.f74005n;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackState() {
        m67288H1();
        return this.f73433Y.f73996e;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getPlaybackSuppressionReason() {
        m67288H1();
        return this.f73433Y.f74004m;
    }

    @Override // com.google.android.exoplayer2.Player
    public int getRepeatMode() {
        m67288H1();
        return this.f73460y;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean getShuffleModeEnabled() {
        m67288H1();
        return this.f73461z;
    }

    @Override // com.google.android.exoplayer2.Player
    public long getTotalBufferedDuration() {
        m67288H1();
        return Util.m74032h1(this.f73433Y.f74008q);
    }

    @Override // com.google.android.exoplayer2.Player
    public float getVolume() {
        m67288H1();
        return this.f73424P;
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* JADX INFO: renamed from: h */
    public Format mo67273h() {
        m67288H1();
        return this.f73413E;
    }

    @Override // com.google.android.exoplayer2.ExoPlayer
    /* JADX INFO: renamed from: i */
    public Format mo67274i() {
        m67288H1();
        return this.f73414F;
    }

    @Override // com.google.android.exoplayer2.Player
    public boolean isPlayingAd() {
        m67288H1();
        return this.f73433Y.f73993b.m70807c();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: j */
    public void mo67382j(Player.Listener listener) {
        m67288H1();
        this.f73445j.m73729f((Player.Listener) Assertions.m73586e(listener));
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: l */
    public TrackSelectionParameters mo67383l() {
        m67288H1();
        return this.f73442g.mo72651c();
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: m */
    public long mo67384m() {
        m67288H1();
        return 3000L;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: n */
    public long mo67385n() {
        m67288H1();
        return this.f73452q;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: o */
    public void mo67386o(final TrackSelectionParameters trackSelectionParameters) {
        m67288H1();
        if (!this.f73442g.mo72652f() || trackSelectionParameters.equals(this.f73442g.mo72651c())) {
            return;
        }
        this.f73442g.mo72653i(trackSelectionParameters);
        this.f73445j.m73730g(19, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.o
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onTrackSelectionParametersChanged(trackSelectionParameters);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: p */
    public long mo67387p() {
        m67288H1();
        if (this.f73433Y.f73992a.m68261u()) {
            return this.f73437b0;
        }
        PlaybackInfo playbackInfo = this.f73433Y;
        if (playbackInfo.f74002k.f77058d != playbackInfo.f73993b.f77058d) {
            return playbackInfo.f73992a.m68260r(getCurrentMediaItemIndex(), this.f73324a).m68292f();
        }
        long j3 = playbackInfo.f74007p;
        if (this.f73433Y.f74002k.m70807c()) {
            PlaybackInfo playbackInfo2 = this.f73433Y;
            Timeline.Period periodMo67160l = playbackInfo2.f73992a.mo67160l(playbackInfo2.f74002k.f77055a, this.f73447l);
            long jM68271i = periodMo67160l.m68271i(this.f73433Y.f74002k.f77056b);
            j3 = jM68271i == Long.MIN_VALUE ? periodMo67160l.f74235f : jM68271i;
        }
        PlaybackInfo playbackInfo3 = this.f73433Y;
        return Util.m74032h1(m67355r1(playbackInfo3.f73992a, playbackInfo3.f74002k, j3));
    }

    @Override // com.google.android.exoplayer2.Player
    public void prepare() {
        m67288H1();
        boolean playWhenReady = getPlayWhenReady();
        int iM67182m = this.f73456u.m67182m(playWhenReady, 2);
        m67282D1(playWhenReady, iM67182m, m67300P0(playWhenReady, iM67182m));
        PlaybackInfo playbackInfo = this.f73433Y;
        if (playbackInfo.f73996e != 1) {
            return;
        }
        PlaybackInfo playbackInfoM67992f = playbackInfo.m67992f(null);
        PlaybackInfo playbackInfoM67994h = playbackInfoM67992f.m67994h(playbackInfoM67992f.f73992a.m68261u() ? 4 : 2);
        this.f73409A++;
        this.f73444i.m67544e0();
        m67284E1(playbackInfoM67994h, 1, 1, false, 5, C16907C.TIME_UNSET, -1, false);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: s */
    public CueGroup mo67388s() {
        m67288H1();
        return this.f73426R;
    }

    @Override // com.google.android.exoplayer2.Player
    public void setPlayWhenReady(boolean z2) {
        m67288H1();
        int iM67182m = this.f73456u.m67182m(z2, getPlaybackState());
        m67282D1(z2, iM67182m, m67300P0(z2, iM67182m));
    }

    @Override // com.google.android.exoplayer2.Player
    public void setRepeatMode(final int i3) {
        m67288H1();
        if (this.f73460y != i3) {
            this.f73460y = i3;
            this.f73444i.m67536Q0(i3);
            this.f73445j.m73728e(8, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.m
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onRepeatModeChanged(i3);
                }
            });
            m67281C1();
            this.f73445j.m73727c();
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void setShuffleModeEnabled(final boolean z2) {
        m67288H1();
        if (this.f73461z != z2) {
            this.f73461z = z2;
            this.f73444i.m67537T0(z2);
            this.f73445j.m73728e(9, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.k
                @Override // com.google.android.exoplayer2.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onShuffleModeEnabledChanged(z2);
                }
            });
            m67281C1();
            this.f73445j.m73727c();
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        m67288H1();
        if (surfaceView instanceof VideoDecoderOutputBufferRenderer) {
            m67361u1();
            m67371z1(surfaceView);
            m67367x1(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                m67373A1(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            m67361u1();
            this.f73418J = (SphericalGLSurfaceView) surfaceView;
            m67289I0(this.f73455t).m68028n(10000).m68027m(this.f73418J).m68026l();
            this.f73418J.m74365d(this.f73454s);
            m67371z1(this.f73418J.getVideoSurface());
            m67367x1(surfaceView.getHolder());
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVideoTextureView(TextureView textureView) {
        m67288H1();
        if (textureView == null) {
            m67375F0();
            return;
        }
        m67361u1();
        this.f73420L = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            Log.m73742i("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f73454s);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            m67371z1(null);
            m67353q1(0, 0);
        } else {
            m67369y1(surfaceTexture);
            m67353q1(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // com.google.android.exoplayer2.Player
    public void setVolume(float f3) {
        m67288H1();
        final float fM74048p = Util.m74048p(f3, 0.0f, 1.0f);
        if (this.f73424P == fM74048p) {
            return;
        }
        this.f73424P = fM74048p;
        m67365w1();
        this.f73445j.m73730g(22, new ListenerSet.Event() { // from class: com.google.android.exoplayer2.l
            @Override // com.google.android.exoplayer2.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onVolumeChanged(fM74048p);
            }
        });
    }

    @Override // com.google.android.exoplayer2.Player
    public void stop() {
        m67288H1();
        this.f73456u.m67182m(getPlayWhenReady(), 1);
        m67279B1(null);
        this.f73426R = new CueGroup(ImmutableList.m80208z(), this.f73433Y.f74009r);
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: t */
    public Looper mo67389t() {
        return this.f73450o;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: v */
    public Player.Commands mo67390v() {
        m67288H1();
        return this.f73411C;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: w */
    public VideoSize mo67391w() {
        m67288H1();
        return this.f73431W;
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: x */
    public void mo67392x(Player.Listener listener) {
        this.f73445j.m73726b((Player.Listener) Assertions.m73586e(listener));
    }

    @Override // com.google.android.exoplayer2.Player
    /* JADX INFO: renamed from: z */
    public MediaMetadata mo67393z() {
        m67288H1();
        return this.f73412D;
    }
}
