package androidx.media3.exoplayer;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioDeviceCallback;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.common.AudioAttributes;
import androidx.media3.common.BasePlayer;
import androidx.media3.common.C2509t0;
import androidx.media3.common.DeviceInfo;
import androidx.media3.common.FlagSet;
import androidx.media3.common.Format;
import androidx.media3.common.IllegalSeekPositionException;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MediaLibraryInfo;
import androidx.media3.common.MediaMetadata;
import androidx.media3.common.Metadata;
import androidx.media3.common.PlaybackParameters;
import androidx.media3.common.Player;
import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.Timeline;
import androidx.media3.common.Tracks;
import androidx.media3.common.VideoSize;
import androidx.media3.common.text.CueGroup;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.ConditionVariable;
import androidx.media3.common.util.HandlerWrapper;
import androidx.media3.common.util.ListenerSet;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.analytics.AnalyticsCollector;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.analytics.MediaMetricsListener;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.AbstractC2717c;
import androidx.media3.exoplayer.audio.AudioRendererEventListener;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.metadata.MetadataOutput;
import androidx.media3.exoplayer.source.MaskingMediaSource;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.exoplayer.source.ShuffleOrder;
import androidx.media3.exoplayer.source.TrackGroupArray;
import androidx.media3.exoplayer.text.TextOutput;
import androidx.media3.exoplayer.trackselection.ExoTrackSelection;
import androidx.media3.exoplayer.trackselection.TrackSelector;
import androidx.media3.exoplayer.trackselection.TrackSelectorResult;
import androidx.media3.exoplayer.upstream.BandwidthMeter;
import androidx.media3.exoplayer.video.AbstractC3049i;
import androidx.media3.exoplayer.video.VideoDecoderOutputBufferRenderer;
import androidx.media3.exoplayer.video.VideoFrameMetadataListener;
import androidx.media3.exoplayer.video.VideoRendererEventListener;
import androidx.media3.exoplayer.video.spherical.CameraMotionListener;
import androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.ImmutableList;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
final class ExoPlayerImpl extends BasePlayer implements ExoPlayer, ExoPlayer.AudioComponent, ExoPlayer.VideoComponent, ExoPlayer.TextComponent, ExoPlayer.DeviceComponent {

    /* JADX INFO: renamed from: A */
    private final AudioFocusManager f40510A;

    /* JADX INFO: renamed from: B */
    private final StreamVolumeManager f40511B;

    /* JADX INFO: renamed from: C */
    private final WakeLockManager f40512C;

    /* JADX INFO: renamed from: D */
    private final WifiLockManager f40513D;

    /* JADX INFO: renamed from: E */
    private final long f40514E;

    /* JADX INFO: renamed from: F */
    private AudioManager f40515F;

    /* JADX INFO: renamed from: G */
    private final boolean f40516G;

    /* JADX INFO: renamed from: H */
    private int f40517H;

    /* JADX INFO: renamed from: I */
    private boolean f40518I;

    /* JADX INFO: renamed from: J */
    private int f40519J;

    /* JADX INFO: renamed from: K */
    private int f40520K;

    /* JADX INFO: renamed from: L */
    private boolean f40521L;

    /* JADX INFO: renamed from: M */
    private int f40522M;

    /* JADX INFO: renamed from: N */
    private SeekParameters f40523N;

    /* JADX INFO: renamed from: O */
    private ShuffleOrder f40524O;

    /* JADX INFO: renamed from: P */
    private boolean f40525P;

    /* JADX INFO: renamed from: Q */
    private Player.Commands f40526Q;

    /* JADX INFO: renamed from: R */
    private MediaMetadata f40527R;

    /* JADX INFO: renamed from: S */
    private MediaMetadata f40528S;

    /* JADX INFO: renamed from: T */
    private Format f40529T;

    /* JADX INFO: renamed from: U */
    private Format f40530U;

    /* JADX INFO: renamed from: V */
    private AudioTrack f40531V;

    /* JADX INFO: renamed from: W */
    private Object f40532W;

    /* JADX INFO: renamed from: X */
    private Surface f40533X;

    /* JADX INFO: renamed from: Y */
    private SurfaceHolder f40534Y;

    /* JADX INFO: renamed from: Z */
    private SphericalGLSurfaceView f40535Z;

    /* JADX INFO: renamed from: a0 */
    private boolean f40536a0;

    /* JADX INFO: renamed from: b */
    final TrackSelectorResult f40537b;

    /* JADX INFO: renamed from: b0 */
    private TextureView f40538b0;

    /* JADX INFO: renamed from: c */
    final Player.Commands f40539c;

    /* JADX INFO: renamed from: c0 */
    private int f40540c0;

    /* JADX INFO: renamed from: d */
    private final ConditionVariable f40541d;

    /* JADX INFO: renamed from: d0 */
    private int f40542d0;

    /* JADX INFO: renamed from: e */
    private final Context f40543e;

    /* JADX INFO: renamed from: e0 */
    private Size f40544e0;

    /* JADX INFO: renamed from: f */
    private final Player f40545f;

    /* JADX INFO: renamed from: f0 */
    private DecoderCounters f40546f0;

    /* JADX INFO: renamed from: g */
    private final Renderer[] f40547g;

    /* JADX INFO: renamed from: g0 */
    private DecoderCounters f40548g0;

    /* JADX INFO: renamed from: h */
    private final TrackSelector f40549h;

    /* JADX INFO: renamed from: h0 */
    private int f40550h0;

    /* JADX INFO: renamed from: i */
    private final HandlerWrapper f40551i;

    /* JADX INFO: renamed from: i0 */
    private AudioAttributes f40552i0;

    /* JADX INFO: renamed from: j */
    private final ExoPlayerImplInternal.PlaybackInfoUpdateListener f40553j;

    /* JADX INFO: renamed from: j0 */
    private float f40554j0;

    /* JADX INFO: renamed from: k */
    private final ExoPlayerImplInternal f40555k;

    /* JADX INFO: renamed from: k0 */
    private boolean f40556k0;

    /* JADX INFO: renamed from: l */
    private final ListenerSet f40557l;

    /* JADX INFO: renamed from: l0 */
    private CueGroup f40558l0;

    /* JADX INFO: renamed from: m */
    private final CopyOnWriteArraySet f40559m;

    /* JADX INFO: renamed from: m0 */
    private boolean f40560m0;

    /* JADX INFO: renamed from: n */
    private final Timeline.Period f40561n;

    /* JADX INFO: renamed from: n0 */
    private boolean f40562n0;

    /* JADX INFO: renamed from: o */
    private final List f40563o;

    /* JADX INFO: renamed from: o0 */
    private PriorityTaskManager f40564o0;

    /* JADX INFO: renamed from: p */
    private final boolean f40565p;

    /* JADX INFO: renamed from: p0 */
    private boolean f40566p0;

    /* JADX INFO: renamed from: q */
    private final MediaSource.Factory f40567q;

    /* JADX INFO: renamed from: q0 */
    private boolean f40568q0;

    /* JADX INFO: renamed from: r */
    private final AnalyticsCollector f40569r;

    /* JADX INFO: renamed from: r0 */
    private DeviceInfo f40570r0;

    /* JADX INFO: renamed from: s */
    private final Looper f40571s;

    /* JADX INFO: renamed from: s0 */
    private VideoSize f40572s0;

    /* JADX INFO: renamed from: t */
    private final BandwidthMeter f40573t;

    /* JADX INFO: renamed from: t0 */
    private MediaMetadata f40574t0;

    /* JADX INFO: renamed from: u */
    private final long f40575u;

    /* JADX INFO: renamed from: u0 */
    private PlaybackInfo f40576u0;

    /* JADX INFO: renamed from: v */
    private final long f40577v;

    /* JADX INFO: renamed from: v0 */
    private int f40578v0;

    /* JADX INFO: renamed from: w */
    private final Clock f40579w;

    /* JADX INFO: renamed from: w0 */
    private int f40580w0;

    /* JADX INFO: renamed from: x */
    private final ComponentListener f40581x;

    /* JADX INFO: renamed from: x0 */
    private long f40582x0;

    /* JADX INFO: renamed from: y */
    private final FrameMetadataListener f40583y;

    /* JADX INFO: renamed from: z */
    private final AudioBecomingNoisyManager f40584z;

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static final class Api23 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m33646a(Context context, AudioDeviceInfo[] audioDeviceInfoArr) {
            if (!Util.m32926B0(context)) {
                return true;
            }
            for (AudioDeviceInfo audioDeviceInfo : audioDeviceInfoArr) {
                if (audioDeviceInfo.getType() == 8 || audioDeviceInfo.getType() == 5 || audioDeviceInfo.getType() == 6 || audioDeviceInfo.getType() == 11 || audioDeviceInfo.getType() == 4 || audioDeviceInfo.getType() == 3) {
                    return true;
                }
                int i3 = Util.f39943a;
                if (i3 >= 26 && audioDeviceInfo.getType() == 22) {
                    return true;
                }
                if (i3 >= 28 && audioDeviceInfo.getType() == 23) {
                    return true;
                }
                if (i3 >= 31 && (audioDeviceInfo.getType() == 26 || audioDeviceInfo.getType() == 27)) {
                    return true;
                }
                if (i3 >= 33 && audioDeviceInfo.getType() == 30) {
                    return true;
                }
            }
            return false;
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static void m33647b(AudioManager audioManager, AudioDeviceCallback audioDeviceCallback, Handler handler) {
            audioManager.registerAudioDeviceCallback(audioDeviceCallback, handler);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static final class Api31 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static PlayerId m33648a(Context context, ExoPlayerImpl exoPlayerImpl, boolean z2) {
            MediaMetricsListener mediaMetricsListenerM34347D0 = MediaMetricsListener.m34347D0(context);
            if (mediaMetricsListenerM34347D0 == null) {
                Log.m32767i("ExoPlayerImpl", "MediaMetricsService unavailable.");
                return new PlayerId(LogSessionId.LOG_SESSION_ID_NONE);
            }
            if (z2) {
                exoPlayerImpl.m33640r0(mediaMetricsListenerM34347D0);
            }
            return new PlayerId(mediaMetricsListenerM34347D0.m34371K0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    final class ComponentListener implements VideoRendererEventListener, AudioRendererEventListener, TextOutput, MetadataOutput, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, SphericalGLSurfaceView.VideoSurfaceListener, AudioFocusManager.PlayerControl, AudioBecomingNoisyManager.EventListener, StreamVolumeManager.Listener, ExoPlayer.AudioOffloadListener {
        private ComponentListener() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: M */
        public /* synthetic */ void m33659M(Player.Listener listener) {
            listener.onMediaMetadataChanged(ExoPlayerImpl.this.f40527R);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: A */
        public /* synthetic */ void mo33665A(Format format) {
            AbstractC3049i.m37104i(this, format);
        }

        @Override // androidx.media3.exoplayer.StreamVolumeManager.Listener
        /* JADX INFO: renamed from: B */
        public void mo33666B(int i3) {
            final DeviceInfo deviceInfoM33630x0 = ExoPlayerImpl.m33630x0(ExoPlayerImpl.this.f40511B);
            if (deviceInfoM33630x0.equals(ExoPlayerImpl.this.f40570r0)) {
                return;
            }
            ExoPlayerImpl.this.f40570r0 = deviceInfoM33630x0;
            ExoPlayerImpl.this.f40557l.m32754l(29, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.x0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onDeviceInfoChanged(deviceInfoM33630x0);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: a */
        public void mo33667a(Exception exc) {
            ExoPlayerImpl.this.f40569r.mo34055a(exc);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: b */
        public void mo33668b(String str) {
            ExoPlayerImpl.this.f40569r.mo34056b(str);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: c */
        public void mo33669c(String str) {
            ExoPlayerImpl.this.f40569r.mo34057c(str);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: d */
        public void mo33670d(Exception exc) {
            ExoPlayerImpl.this.f40569r.mo34058d(exc);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: e */
        public void mo33671e(long j3, int i3) {
            ExoPlayerImpl.this.f40569r.mo34059e(j3, i3);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: f */
        public void mo33672f(long j3) {
            ExoPlayerImpl.this.f40569r.mo34060f(j3);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: g */
        public void mo33673g(Exception exc) {
            ExoPlayerImpl.this.f40569r.mo34061g(exc);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: h */
        public void mo33674h(Object obj, long j3) {
            ExoPlayerImpl.this.f40569r.mo34062h(obj, j3);
            if (ExoPlayerImpl.this.f40532W == obj) {
                ExoPlayerImpl.this.f40557l.m32754l(26, new C2509t0());
            }
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: i */
        public void mo33675i(int i3, long j3, long j4) {
            ExoPlayerImpl.this.f40569r.mo34063i(i3, j3, j4);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: j */
        public void mo33676j(AudioSink.AudioTrackConfig audioTrackConfig) {
            ExoPlayerImpl.this.f40569r.mo34064j(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: k */
        public void mo33677k(AudioSink.AudioTrackConfig audioTrackConfig) {
            ExoPlayerImpl.this.f40569r.mo34065k(audioTrackConfig);
        }

        @Override // androidx.media3.exoplayer.AudioBecomingNoisyManager.EventListener
        /* JADX INFO: renamed from: l */
        public void mo33409l() {
            ExoPlayerImpl.this.m33532C1(false, -1, 3);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: m */
        public void mo33678m(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.f40548g0 = decoderCounters;
            ExoPlayerImpl.this.f40569r.mo34066m(decoderCounters);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: n */
        public void mo33679n(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.f40546f0 = decoderCounters;
            ExoPlayerImpl.this.f40569r.mo34067n(decoderCounters);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: o */
        public void mo33680o(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ExoPlayerImpl.this.f40530U = format;
            ExoPlayerImpl.this.f40569r.mo34068o(format, decoderReuseEvaluation);
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public void onAudioDecoderInitialized(String str, long j3, long j4) {
            ExoPlayerImpl.this.f40569r.onAudioDecoderInitialized(str, j3, j4);
        }

        @Override // androidx.media3.exoplayer.text.TextOutput
        public void onCues(final CueGroup cueGroup) {
            ExoPlayerImpl.this.f40558l0 = cueGroup;
            ExoPlayerImpl.this.f40557l.m32754l(27, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.s0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onCues(cueGroup);
                }
            });
        }

        @Override // androidx.media3.exoplayer.text.TextOutput
        public void onCues(final List list) {
            ExoPlayerImpl.this.f40557l.m32754l(27, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.v0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onCues(list);
                }
            });
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public void onDroppedFrames(int i3, long j3) {
            ExoPlayerImpl.this.f40569r.onDroppedFrames(i3, j3);
        }

        @Override // androidx.media3.exoplayer.metadata.MetadataOutput
        public void onMetadata(final Metadata metadata) {
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.f40574t0 = exoPlayerImpl.f40574t0.m32032b().m32069K(metadata).m32066H();
            MediaMetadata mediaMetadataM33623u0 = ExoPlayerImpl.this.m33623u0();
            if (!mediaMetadataM33623u0.equals(ExoPlayerImpl.this.f40527R)) {
                ExoPlayerImpl.this.f40527R = mediaMetadataM33623u0;
                ExoPlayerImpl.this.f40557l.m32751i(14, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.t0
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        this.f43136a.m33659M((Player.Listener) obj);
                    }
                });
            }
            ExoPlayerImpl.this.f40557l.m32751i(28, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.u0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMetadata(metadata);
                }
            });
            ExoPlayerImpl.this.f40557l.m32750f();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        public void onSkipSilenceEnabledChanged(final boolean z2) {
            if (ExoPlayerImpl.this.f40556k0 == z2) {
                return;
            }
            ExoPlayerImpl.this.f40556k0 = z2;
            ExoPlayerImpl.this.f40557l.m32754l(23, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.z0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onSkipSilenceEnabledChanged(z2);
                }
            });
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i3, int i4) {
            ExoPlayerImpl.this.m33631x1(surfaceTexture);
            ExoPlayerImpl.this.m33607m1(i3, i4);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            ExoPlayerImpl.this.m33634y1(null);
            ExoPlayerImpl.this.m33607m1(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i3, int i4) {
            ExoPlayerImpl.this.m33607m1(i3, i4);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public void onVideoDecoderInitialized(String str, long j3, long j4) {
            ExoPlayerImpl.this.f40569r.onVideoDecoderInitialized(str, j3, j4);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        public void onVideoSizeChanged(final VideoSize videoSize) {
            ExoPlayerImpl.this.f40572s0 = videoSize;
            ExoPlayerImpl.this.f40557l.m32754l(25, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.w0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onVideoSizeChanged(videoSize);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: p */
        public void mo33681p(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.f40569r.mo34069p(decoderCounters);
            ExoPlayerImpl.this.f40530U = null;
            ExoPlayerImpl.this.f40548g0 = null;
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.VideoSurfaceListener
        /* JADX INFO: renamed from: q */
        public void mo33682q(Surface surface) {
            ExoPlayerImpl.this.m33634y1(null);
        }

        @Override // androidx.media3.exoplayer.video.spherical.SphericalGLSurfaceView.VideoSurfaceListener
        /* JADX INFO: renamed from: r */
        public void mo33683r(Surface surface) {
            ExoPlayerImpl.this.m33634y1(surface);
        }

        @Override // androidx.media3.exoplayer.StreamVolumeManager.Listener
        /* JADX INFO: renamed from: s */
        public void mo33684s(final int i3, final boolean z2) {
            ExoPlayerImpl.this.f40557l.m32754l(30, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.y0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onDeviceVolumeChanged(i3, z2);
                }
            });
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceChanged(SurfaceHolder surfaceHolder, int i3, int i4, int i5) {
            ExoPlayerImpl.this.m33607m1(i4, i5);
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceCreated(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.f40536a0) {
                ExoPlayerImpl.this.m33634y1(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            if (ExoPlayerImpl.this.f40536a0) {
                ExoPlayerImpl.this.m33634y1(null);
            }
            ExoPlayerImpl.this.m33607m1(0, 0);
        }

        @Override // androidx.media3.exoplayer.AudioFocusManager.PlayerControl
        /* JADX INFO: renamed from: t */
        public void mo33429t(float f3) {
            ExoPlayerImpl.this.m33619s1();
        }

        @Override // androidx.media3.exoplayer.AudioFocusManager.PlayerControl
        /* JADX INFO: renamed from: u */
        public void mo33430u(int i3) {
            boolean playWhenReady = ExoPlayerImpl.this.getPlayWhenReady();
            ExoPlayerImpl.this.m33532C1(playWhenReady, i3, ExoPlayerImpl.m33543G0(playWhenReady, i3));
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: v */
        public void mo33685v(Format format, DecoderReuseEvaluation decoderReuseEvaluation) {
            ExoPlayerImpl.this.f40529T = format;
            ExoPlayerImpl.this.f40569r.mo34071v(format, decoderReuseEvaluation);
        }

        @Override // androidx.media3.exoplayer.video.VideoRendererEventListener
        /* JADX INFO: renamed from: w */
        public void mo33686w(DecoderCounters decoderCounters) {
            ExoPlayerImpl.this.f40569r.mo34072w(decoderCounters);
            ExoPlayerImpl.this.f40529T = null;
            ExoPlayerImpl.this.f40546f0 = null;
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.AudioOffloadListener
        /* JADX INFO: renamed from: x */
        public /* synthetic */ void mo33514x(boolean z2) {
            AbstractC2846l.m35387a(this, z2);
        }

        @Override // androidx.media3.exoplayer.ExoPlayer.AudioOffloadListener
        /* JADX INFO: renamed from: y */
        public void mo33515y(boolean z2) {
            ExoPlayerImpl.this.m33544G1();
        }

        @Override // androidx.media3.exoplayer.audio.AudioRendererEventListener
        /* JADX INFO: renamed from: z */
        public /* synthetic */ void mo33687z(Format format) {
            AbstractC2717c.m34834f(this, format);
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class FrameMetadataListener implements VideoFrameMetadataListener, CameraMotionListener, PlayerMessage.Target {

        /* JADX INFO: renamed from: b */
        private VideoFrameMetadataListener f40586b;

        /* JADX INFO: renamed from: c */
        private CameraMotionListener f40587c;

        /* JADX INFO: renamed from: d */
        private VideoFrameMetadataListener f40588d;

        /* JADX INFO: renamed from: f */
        private CameraMotionListener f40589f;

        private FrameMetadataListener() {
        }

        @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
        /* JADX INFO: renamed from: a */
        public void mo33688a(long j3, float[] fArr) {
            CameraMotionListener cameraMotionListener = this.f40589f;
            if (cameraMotionListener != null) {
                cameraMotionListener.mo33688a(j3, fArr);
            }
            CameraMotionListener cameraMotionListener2 = this.f40587c;
            if (cameraMotionListener2 != null) {
                cameraMotionListener2.mo33688a(j3, fArr);
            }
        }

        @Override // androidx.media3.exoplayer.video.spherical.CameraMotionListener
        /* JADX INFO: renamed from: b */
        public void mo33689b() {
            CameraMotionListener cameraMotionListener = this.f40589f;
            if (cameraMotionListener != null) {
                cameraMotionListener.mo33689b();
            }
            CameraMotionListener cameraMotionListener2 = this.f40587c;
            if (cameraMotionListener2 != null) {
                cameraMotionListener2.mo33689b();
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoFrameMetadataListener
        /* JADX INFO: renamed from: d */
        public void mo33690d(long j3, long j4, Format format, MediaFormat mediaFormat) {
            VideoFrameMetadataListener videoFrameMetadataListener = this.f40588d;
            if (videoFrameMetadataListener != null) {
                videoFrameMetadataListener.mo33690d(j3, j4, format, mediaFormat);
            }
            VideoFrameMetadataListener videoFrameMetadataListener2 = this.f40586b;
            if (videoFrameMetadataListener2 != null) {
                videoFrameMetadataListener2.mo33690d(j3, j4, format, mediaFormat);
            }
        }

        @Override // androidx.media3.exoplayer.PlayerMessage.Target
        public void handleMessage(int i3, Object obj) {
            if (i3 == 7) {
                this.f40586b = (VideoFrameMetadataListener) obj;
                return;
            }
            if (i3 == 8) {
                this.f40587c = (CameraMotionListener) obj;
                return;
            }
            if (i3 != 10000) {
                return;
            }
            SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
            if (sphericalGLSurfaceView == null) {
                this.f40588d = null;
                this.f40589f = null;
            } else {
                this.f40588d = sphericalGLSurfaceView.getVideoFrameMetadataListener();
                this.f40589f = sphericalGLSurfaceView.getCameraMotionListener();
            }
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class MediaSourceHolderSnapshot implements MediaSourceInfoHolder {

        /* JADX INFO: renamed from: a */
        private final Object f40590a;

        /* JADX INFO: renamed from: b */
        private final MediaSource f40591b;

        /* JADX INFO: renamed from: c */
        private Timeline f40592c;

        public MediaSourceHolderSnapshot(Object obj, MaskingMediaSource maskingMediaSource) {
            this.f40590a = obj;
            this.f40591b = maskingMediaSource;
            this.f40592c = maskingMediaSource.m35997G0();
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        /* JADX INFO: renamed from: a */
        public Object mo33691a() {
            return this.f40590a;
        }

        @Override // androidx.media3.exoplayer.MediaSourceInfoHolder
        /* JADX INFO: renamed from: b */
        public Timeline mo33692b() {
            return this.f40592c;
        }

        /* JADX INFO: renamed from: c */
        public void m33693c(Timeline timeline) {
            this.f40592c = timeline;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @RequiresApi
    private final class NoSuitableOutputPlaybackSuppressionAudioDeviceCallback extends AudioDeviceCallback {
        private NoSuitableOutputPlaybackSuppressionAudioDeviceCallback() {
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesAdded(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (ExoPlayerImpl.this.m33556M0() && ExoPlayerImpl.this.f40576u0.f40766m == 3) {
                ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
                exoPlayerImpl.m33538E1(exoPlayerImpl.f40576u0.f40765l, 1, 0);
            }
        }

        @Override // android.media.AudioDeviceCallback
        public void onAudioDevicesRemoved(AudioDeviceInfo[] audioDeviceInfoArr) {
            if (ExoPlayerImpl.this.m33556M0()) {
                return;
            }
            ExoPlayerImpl exoPlayerImpl = ExoPlayerImpl.this;
            exoPlayerImpl.m33538E1(exoPlayerImpl.f40576u0.f40765l, 1, 3);
        }
    }

    static {
        MediaLibraryInfo.m32026a("media3.exoplayer");
    }

    public ExoPlayerImpl(ExoPlayer.Builder builder, Player player) throws Throwable {
        ExoPlayerImpl exoPlayerImpl;
        StreamVolumeManager streamVolumeManager;
        final ExoPlayerImpl exoPlayerImpl2 = this;
        ConditionVariable conditionVariable = new ConditionVariable();
        exoPlayerImpl2.f40541d = conditionVariable;
        try {
            Log.m32764f("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.2.1] [" + Util.f39947e + C14170v8.i.f104248e);
            Context applicationContext = builder.f40484a.getApplicationContext();
            exoPlayerImpl2.f40543e = applicationContext;
            AnalyticsCollector analyticsCollector = (AnalyticsCollector) builder.f40492i.apply(builder.f40485b);
            exoPlayerImpl2.f40569r = analyticsCollector;
            exoPlayerImpl2.f40564o0 = builder.f40494k;
            exoPlayerImpl2.f40552i0 = builder.f40495l;
            exoPlayerImpl2.f40540c0 = builder.f40501r;
            exoPlayerImpl2.f40542d0 = builder.f40502s;
            exoPlayerImpl2.f40556k0 = builder.f40499p;
            exoPlayerImpl2.f40514E = builder.f40509z;
            ComponentListener componentListener = new ComponentListener();
            exoPlayerImpl2.f40581x = componentListener;
            FrameMetadataListener frameMetadataListener = new FrameMetadataListener();
            exoPlayerImpl2.f40583y = frameMetadataListener;
            Handler handler = new Handler(builder.f40493j);
            Renderer[] rendererArrMo33492a = ((RenderersFactory) builder.f40487d.get()).mo33492a(handler, componentListener, componentListener, componentListener, componentListener);
            exoPlayerImpl2.f40547g = rendererArrMo33492a;
            Assertions.m32646g(rendererArrMo33492a.length > 0);
            TrackSelector trackSelector = (TrackSelector) builder.f40489f.get();
            exoPlayerImpl2.f40549h = trackSelector;
            exoPlayerImpl2.f40567q = (MediaSource.Factory) builder.f40488e.get();
            BandwidthMeter bandwidthMeter = (BandwidthMeter) builder.f40491h.get();
            exoPlayerImpl2.f40573t = bandwidthMeter;
            exoPlayerImpl2.f40565p = builder.f40503t;
            exoPlayerImpl2.f40523N = builder.f40504u;
            exoPlayerImpl2.f40575u = builder.f40505v;
            exoPlayerImpl2.f40577v = builder.f40506w;
            exoPlayerImpl2.f40525P = builder.f40479A;
            Looper looper = builder.f40493j;
            exoPlayerImpl2.f40571s = looper;
            Clock clock = builder.f40485b;
            exoPlayerImpl2.f40579w = clock;
            Player player2 = player == null ? exoPlayerImpl2 : player;
            exoPlayerImpl2.f40545f = player2;
            boolean z2 = builder.f40483E;
            exoPlayerImpl2.f40516G = z2;
            exoPlayerImpl2.f40557l = new ListenerSet(looper, clock, new ListenerSet.IterationFinishedEvent() { // from class: androidx.media3.exoplayer.j0
                @Override // androidx.media3.common.util.ListenerSet.IterationFinishedEvent
                /* JADX INFO: renamed from: a */
                public final void mo32755a(Object obj, FlagSet flagSet) {
                    this.f42102a.m33563Q0((Player.Listener) obj, flagSet);
                }
            });
            exoPlayerImpl2.f40559m = new CopyOnWriteArraySet();
            exoPlayerImpl2.f40563o = new ArrayList();
            exoPlayerImpl2.f40524O = new ShuffleOrder.DefaultShuffleOrder(0);
            TrackSelectorResult trackSelectorResult = new TrackSelectorResult(new RendererConfiguration[rendererArrMo33492a.length], new ExoTrackSelection[rendererArrMo33492a.length], Tracks.f39630c, null);
            exoPlayerImpl2.f40537b = trackSelectorResult;
            exoPlayerImpl2.f40561n = new Timeline.Period();
            Player.Commands commandsM32157e = new Player.Commands.Builder().m32155c(1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 35, 22, 24, 27, 28, 32).m32156d(29, trackSelector.mo36509g()).m32156d(23, builder.f40500q).m32156d(25, builder.f40500q).m32156d(33, builder.f40500q).m32156d(26, builder.f40500q).m32156d(34, builder.f40500q).m32157e();
            exoPlayerImpl2.f40539c = commandsM32157e;
            exoPlayerImpl2.f40526Q = new Player.Commands.Builder().m32154b(commandsM32157e).m32153a(4).m32153a(10).m32157e();
            exoPlayerImpl2.f40551i = clock.createHandler(looper, null);
            ExoPlayerImplInternal.PlaybackInfoUpdateListener playbackInfoUpdateListener = new ExoPlayerImplInternal.PlaybackInfoUpdateListener() { // from class: androidx.media3.exoplayer.k0
                @Override // androidx.media3.exoplayer.ExoPlayerImplInternal.PlaybackInfoUpdateListener
                /* JADX INFO: renamed from: a */
                public final void mo33829a(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
                    this.f42107a.m33567S0(playbackInfoUpdate);
                }
            };
            exoPlayerImpl2.f40553j = playbackInfoUpdateListener;
            exoPlayerImpl2.f40576u0 = PlaybackInfo.m33995k(trackSelectorResult);
            analyticsCollector.mo34054G(player2, looper);
            int i3 = Util.f39943a;
            try {
                ExoPlayerImplInternal exoPlayerImplInternal = new ExoPlayerImplInternal(rendererArrMo33492a, trackSelector, trackSelectorResult, (LoadControl) builder.f40490g.get(), bandwidthMeter, exoPlayerImpl2.f40517H, exoPlayerImpl2.f40518I, analyticsCollector, exoPlayerImpl2.f40523N, builder.f40507x, builder.f40508y, exoPlayerImpl2.f40525P, looper, clock, playbackInfoUpdateListener, i3 < 31 ? new PlayerId() : Api31.m33648a(applicationContext, exoPlayerImpl2, builder.f40480B), builder.f40481C);
                exoPlayerImpl2 = this;
                exoPlayerImpl2.f40555k = exoPlayerImplInternal;
                exoPlayerImpl2.f40554j0 = 1.0f;
                exoPlayerImpl2.f40517H = 0;
                MediaMetadata mediaMetadata = MediaMetadata.f39171K;
                exoPlayerImpl2.f40527R = mediaMetadata;
                exoPlayerImpl2.f40528S = mediaMetadata;
                exoPlayerImpl2.f40574t0 = mediaMetadata;
                exoPlayerImpl2.f40578v0 = -1;
                if (i3 < 21) {
                    exoPlayerImpl2.f40550h0 = exoPlayerImpl2.m33558N0(0);
                } else {
                    exoPlayerImpl2.f40550h0 = Util.m32933F(applicationContext);
                }
                exoPlayerImpl2.f40558l0 = CueGroup.f39822d;
                exoPlayerImpl2.f40560m0 = true;
                exoPlayerImpl2.mo31919l(analyticsCollector);
                bandwidthMeter.mo35673c(new Handler(looper), analyticsCollector);
                exoPlayerImpl2.m33641s0(componentListener);
                long j3 = builder.f40486c;
                if (j3 > 0) {
                    exoPlayerImplInternal.m33815u(j3);
                }
                AudioBecomingNoisyManager audioBecomingNoisyManager = new AudioBecomingNoisyManager(builder.f40484a, handler, componentListener);
                exoPlayerImpl2.f40584z = audioBecomingNoisyManager;
                audioBecomingNoisyManager.m33408b(builder.f40498o);
                AudioFocusManager audioFocusManager = new AudioFocusManager(builder.f40484a, handler, componentListener);
                exoPlayerImpl2.f40510A = audioFocusManager;
                audioFocusManager.m33425m(builder.f40496m ? exoPlayerImpl2.f40552i0 : null);
                if (!z2 || i3 < 23) {
                    streamVolumeManager = null;
                } else {
                    AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
                    exoPlayerImpl2.f40515F = audioManager;
                    streamVolumeManager = null;
                    Api23.m33647b(audioManager, new NoSuitableOutputPlaybackSuppressionAudioDeviceCallback(), new Handler(looper));
                }
                if (builder.f40500q) {
                    StreamVolumeManager streamVolumeManager2 = new StreamVolumeManager(builder.f40484a, handler, componentListener);
                    exoPlayerImpl2.f40511B = streamVolumeManager2;
                    streamVolumeManager2.m34043h(Util.m32997h0(exoPlayerImpl2.f40552i0.f38822d));
                } else {
                    exoPlayerImpl2.f40511B = streamVolumeManager;
                }
                WakeLockManager wakeLockManager = new WakeLockManager(builder.f40484a);
                exoPlayerImpl2.f40512C = wakeLockManager;
                wakeLockManager.m34047a(builder.f40497n != 0);
                WifiLockManager wifiLockManager = new WifiLockManager(builder.f40484a);
                exoPlayerImpl2.f40513D = wifiLockManager;
                wifiLockManager.m34050a(builder.f40497n == 2);
                exoPlayerImpl2.f40570r0 = m33630x0(exoPlayerImpl2.f40511B);
                exoPlayerImpl2.f40572s0 = VideoSize.f39645g;
                exoPlayerImpl2.f40544e0 = Size.f39927c;
                trackSelector.mo36511k(exoPlayerImpl2.f40552i0);
                exoPlayerImpl2.m33617r1(1, 10, Integer.valueOf(exoPlayerImpl2.f40550h0));
                exoPlayerImpl2.m33617r1(2, 10, Integer.valueOf(exoPlayerImpl2.f40550h0));
                exoPlayerImpl2.m33617r1(1, 3, exoPlayerImpl2.f40552i0);
                exoPlayerImpl2.m33617r1(2, 4, Integer.valueOf(exoPlayerImpl2.f40540c0));
                exoPlayerImpl2.m33617r1(2, 5, Integer.valueOf(exoPlayerImpl2.f40542d0));
                exoPlayerImpl2.m33617r1(1, 9, Boolean.valueOf(exoPlayerImpl2.f40556k0));
                exoPlayerImpl2.m33617r1(2, 7, frameMetadataListener);
                exoPlayerImpl2.m33617r1(6, 8, frameMetadataListener);
                conditionVariable.m32685f();
            } catch (Throwable th) {
                th = th;
                exoPlayerImpl = this;
                exoPlayerImpl.f40541d.m32685f();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            exoPlayerImpl = exoPlayerImpl2;
        }
    }

    /* JADX INFO: renamed from: A0 */
    private Pair m33526A0(PlaybackInfo playbackInfo, PlaybackInfo playbackInfo2, boolean z2, int i3, boolean z3, boolean z4) {
        Timeline timeline = playbackInfo2.f40754a;
        Timeline timeline2 = playbackInfo.f40754a;
        if (timeline2.m32362u() && timeline.m32362u()) {
            return new Pair(Boolean.FALSE, -1);
        }
        int i4 = 3;
        if (timeline2.m32362u() != timeline.m32362u()) {
            return new Pair(Boolean.TRUE, 3);
        }
        if (timeline.m32361r(timeline.mo32285l(playbackInfo2.f40755b.f42654a, this.f40561n).f39477d, this.f38834a).f39503b.equals(timeline2.m32361r(timeline2.mo32285l(playbackInfo.f40755b.f42654a, this.f40561n).f39477d, this.f38834a).f39503b)) {
            if (z2 && i3 == 0 && playbackInfo2.f40755b.f42657d < playbackInfo.f40755b.f42657d) {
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

    /* JADX INFO: renamed from: A1 */
    private void m33527A1(ExoPlaybackException exoPlaybackException) {
        PlaybackInfo playbackInfo = this.f40576u0;
        PlaybackInfo playbackInfoM33999c = playbackInfo.m33999c(playbackInfo.f40755b);
        playbackInfoM33999c.f40769p = playbackInfoM33999c.f40771r;
        playbackInfoM33999c.f40770q = 0L;
        PlaybackInfo playbackInfoM34004h = playbackInfoM33999c.m34004h(1);
        if (exoPlaybackException != null) {
            playbackInfoM34004h = playbackInfoM34004h.m34002f(exoPlaybackException);
        }
        this.f40519J++;
        this.f40555k.m33810h1();
        m33535D1(playbackInfoM34004h, 0, 1, false, 5, C16907C.TIME_UNSET, -1, false);
    }

    /* JADX INFO: renamed from: B1 */
    private void m33529B1() {
        Player.Commands commands = this.f40526Q;
        Player.Commands commandsM32941J = Util.m32941J(this.f40545f, this.f40539c);
        this.f40526Q = commandsM32941J;
        if (commandsM32941J.equals(commands)) {
            return;
        }
        this.f40557l.m32751i(13, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.g0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                this.f41674a.m33573V0((Player.Listener) obj);
            }
        });
    }

    /* JADX INFO: renamed from: C0 */
    private long m33531C0(PlaybackInfo playbackInfo) {
        if (!playbackInfo.f40755b.m36008c()) {
            return Util.m33016n1(m33534D0(playbackInfo));
        }
        playbackInfo.f40754a.mo32285l(playbackInfo.f40755b.f42654a, this.f40561n);
        return playbackInfo.f40756c == C16907C.TIME_UNSET ? playbackInfo.f40754a.m32361r(m33537E0(playbackInfo), this.f38834a).m32391d() : this.f40561n.m32380q() + Util.m33016n1(playbackInfo.f40756c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C1 */
    public void m33532C1(boolean z2, int i3, int i4) {
        boolean z3 = z2 && i3 != -1;
        int iM33627w0 = m33627w0(z3, i3);
        PlaybackInfo playbackInfo = this.f40576u0;
        if (playbackInfo.f40765l == z3 && playbackInfo.f40766m == iM33627w0) {
            return;
        }
        m33538E1(z3, i4, iM33627w0);
    }

    /* JADX INFO: renamed from: D0 */
    private long m33534D0(PlaybackInfo playbackInfo) {
        if (playbackInfo.f40754a.m32362u()) {
            return Util.m32936G0(this.f40582x0);
        }
        long jM34007m = playbackInfo.f40768o ? playbackInfo.m34007m() : playbackInfo.f40771r;
        return playbackInfo.f40755b.m36008c() ? jM34007m : m33609n1(playbackInfo.f40754a, playbackInfo.f40755b, jM34007m);
    }

    /* JADX INFO: renamed from: D1 */
    private void m33535D1(final PlaybackInfo playbackInfo, final int i3, final int i4, boolean z2, final int i5, long j3, int i6, boolean z3) {
        PlaybackInfo playbackInfo2 = this.f40576u0;
        this.f40576u0 = playbackInfo;
        boolean zEquals = playbackInfo2.f40754a.equals(playbackInfo.f40754a);
        Pair pairM33526A0 = m33526A0(playbackInfo, playbackInfo2, z2, i5, !zEquals, z3);
        boolean zBooleanValue = ((Boolean) pairM33526A0.first).booleanValue();
        final int iIntValue = ((Integer) pairM33526A0.second).intValue();
        final MediaItem mediaItem = null;
        if (zBooleanValue) {
            if (!playbackInfo.f40754a.m32362u()) {
                mediaItem = playbackInfo.f40754a.m32361r(playbackInfo.f40754a.mo32285l(playbackInfo.f40755b.f42654a, this.f40561n).f39477d, this.f38834a).f39505d;
            }
            this.f40574t0 = MediaMetadata.f39171K;
        }
        if (!playbackInfo2.f40763j.equals(playbackInfo.f40763j)) {
            this.f40574t0 = this.f40574t0.m32032b().m32070L(playbackInfo.f40763j).m32066H();
        }
        MediaMetadata mediaMetadataM33623u0 = m33623u0();
        boolean zEquals2 = mediaMetadataM33623u0.equals(this.f40527R);
        this.f40527R = mediaMetadataM33623u0;
        boolean z4 = playbackInfo2.f40765l != playbackInfo.f40765l;
        boolean z5 = playbackInfo2.f40758e != playbackInfo.f40758e;
        if (z5 || z4) {
            m33544G1();
        }
        boolean z6 = playbackInfo2.f40760g;
        boolean z7 = playbackInfo.f40760g;
        boolean z8 = z6 != z7;
        if (z8) {
            m33541F1(z7);
        }
        if (!zEquals) {
            this.f40557l.m32751i(0, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.l0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33575W0(playbackInfo, i3, (Player.Listener) obj);
                }
            });
        }
        if (z2) {
            final Player.PositionInfo positionInfoM33550J0 = m33550J0(i5, playbackInfo2, i6);
            final Player.PositionInfo positionInfoM33548I0 = m33548I0(j3);
            this.f40557l.m32751i(11, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.v
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33577X0(i5, positionInfoM33550J0, positionInfoM33548I0, (Player.Listener) obj);
                }
            });
        }
        if (zBooleanValue) {
            this.f40557l.m32751i(1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.w
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaItemTransition(mediaItem, iIntValue);
                }
            });
        }
        if (playbackInfo2.f40759f != playbackInfo.f40759f) {
            this.f40557l.m32751i(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.x
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33581Z0(playbackInfo, (Player.Listener) obj);
                }
            });
            if (playbackInfo.f40759f != null) {
                this.f40557l.m32751i(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.y
                    @Override // androidx.media3.common.util.ListenerSet.Event
                    public final void invoke(Object obj) {
                        ExoPlayerImpl.m33583a1(playbackInfo, (Player.Listener) obj);
                    }
                });
            }
        }
        TrackSelectorResult trackSelectorResult = playbackInfo2.f40762i;
        TrackSelectorResult trackSelectorResult2 = playbackInfo.f40762i;
        if (trackSelectorResult != trackSelectorResult2) {
            this.f40549h.mo36626h(trackSelectorResult2.f43348e);
            this.f40557l.m32751i(2, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.z
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33585b1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (!zEquals2) {
            final MediaMetadata mediaMetadata = this.f40527R;
            this.f40557l.m32751i(14, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.a0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ((Player.Listener) obj).onMediaMetadataChanged(mediaMetadata);
                }
            });
        }
        if (z8) {
            this.f40557l.m32751i(3, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.b0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33589d1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (z5 || z4) {
            this.f40557l.m32751i(-1, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.c0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33591e1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (z5) {
            this.f40557l.m32751i(4, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.d0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33593f1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (z4) {
            this.f40557l.m32751i(5, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.m0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33595g1(playbackInfo, i4, (Player.Listener) obj);
                }
            });
        }
        if (playbackInfo2.f40766m != playbackInfo.f40766m) {
            this.f40557l.m32751i(6, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.n0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33597h1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (playbackInfo2.m34008n() != playbackInfo.m34008n()) {
            this.f40557l.m32751i(7, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.o0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33599i1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        if (!playbackInfo2.f40767n.equals(playbackInfo.f40767n)) {
            this.f40557l.m32751i(12, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.u
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33601j1(playbackInfo, (Player.Listener) obj);
                }
            });
        }
        m33529B1();
        this.f40557l.m32750f();
        if (playbackInfo2.f40768o != playbackInfo.f40768o) {
            Iterator it = this.f40559m.iterator();
            while (it.hasNext()) {
                ((ExoPlayer.AudioOffloadListener) it.next()).mo33515y(playbackInfo.f40768o);
            }
        }
    }

    /* JADX INFO: renamed from: E0 */
    private int m33537E0(PlaybackInfo playbackInfo) {
        return playbackInfo.f40754a.m32362u() ? this.f40578v0 : playbackInfo.f40754a.mo32285l(playbackInfo.f40755b.f42654a, this.f40561n).f39477d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E1 */
    public void m33538E1(boolean z2, int i3, int i4) {
        this.f40519J++;
        PlaybackInfo playbackInfoM33997a = this.f40576u0;
        if (playbackInfoM33997a.f40768o) {
            playbackInfoM33997a = playbackInfoM33997a.m33997a();
        }
        PlaybackInfo playbackInfoM34001e = playbackInfoM33997a.m34001e(z2, i4);
        this.f40555k.m33804T0(z2, i4);
        m33535D1(playbackInfoM34001e, 0, i3, false, 5, C16907C.TIME_UNSET, -1, false);
    }

    /* JADX INFO: renamed from: F0 */
    private Pair m33540F0(Timeline timeline, Timeline timeline2, int i3, long j3) {
        boolean zM32362u = timeline.m32362u();
        long j4 = C16907C.TIME_UNSET;
        if (zM32362u || timeline2.m32362u()) {
            boolean z2 = !timeline.m32362u() && timeline2.m32362u();
            int i4 = z2 ? -1 : i3;
            if (!z2) {
                j4 = j3;
            }
            return m33605l1(timeline2, i4, j4);
        }
        Pair pairM32359n = timeline.m32359n(this.f38834a, this.f40561n, i3, Util.m32936G0(j3));
        Object obj = ((Pair) Util.m32999i(pairM32359n)).first;
        if (timeline2.mo32281f(obj) != -1) {
            return pairM32359n;
        }
        Object objM33696B0 = ExoPlayerImplInternal.m33696B0(this.f38834a, this.f40561n, this.f40517H, this.f40518I, obj, timeline, timeline2);
        if (objM33696B0 == null) {
            return m33605l1(timeline2, -1, C16907C.TIME_UNSET);
        }
        timeline2.mo32285l(objM33696B0, this.f40561n);
        int i5 = this.f40561n.f39477d;
        return m33605l1(timeline2, i5, timeline2.m32361r(i5, this.f38834a).m32391d());
    }

    /* JADX INFO: renamed from: F1 */
    private void m33541F1(boolean z2) {
        PriorityTaskManager priorityTaskManager = this.f40564o0;
        if (priorityTaskManager != null) {
            if (z2 && !this.f40566p0) {
                priorityTaskManager.m32163a(0);
                this.f40566p0 = true;
            } else {
                if (z2 || !this.f40566p0) {
                    return;
                }
                priorityTaskManager.m32166d(0);
                this.f40566p0 = false;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public static int m33543G0(boolean z2, int i3) {
        return (!z2 || i3 == 1) ? 1 : 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G1 */
    public void m33544G1() {
        int playbackState = getPlaybackState();
        if (playbackState != 1) {
            if (playbackState == 2 || playbackState == 3) {
                this.f40512C.m34048b(getPlayWhenReady() && !m33639O0());
                this.f40513D.m34051b(getPlayWhenReady());
                return;
            } else if (playbackState != 4) {
                throw new IllegalStateException();
            }
        }
        this.f40512C.m34048b(false);
        this.f40513D.m34051b(false);
    }

    /* JADX INFO: renamed from: H1 */
    private void m33546H1() {
        this.f40541d.m32682c();
        if (Thread.currentThread() != m33637B0().getThread()) {
            String strM32927C = Util.m32927C("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), m33637B0().getThread().getName());
            if (this.f40560m0) {
                throw new IllegalStateException(strM32927C);
            }
            Log.m32768j("ExoPlayerImpl", strM32927C, this.f40562n0 ? null : new IllegalStateException());
            this.f40562n0 = true;
        }
    }

    /* JADX INFO: renamed from: I0 */
    private Player.PositionInfo m33548I0(long j3) {
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        int iMo32281f;
        int currentMediaItemIndex = getCurrentMediaItemIndex();
        if (this.f40576u0.f40754a.m32362u()) {
            obj = null;
            mediaItem = null;
            obj2 = null;
            iMo32281f = -1;
        } else {
            PlaybackInfo playbackInfo = this.f40576u0;
            Object obj3 = playbackInfo.f40755b.f42654a;
            playbackInfo.f40754a.mo32285l(obj3, this.f40561n);
            iMo32281f = this.f40576u0.f40754a.mo32281f(obj3);
            obj2 = obj3;
            obj = this.f40576u0.f40754a.m32361r(currentMediaItemIndex, this.f38834a).f39503b;
            mediaItem = this.f38834a.f39505d;
        }
        long jM33016n1 = Util.m33016n1(j3);
        long jM33016n2 = this.f40576u0.f40755b.m36008c() ? Util.m33016n1(m33552K0(this.f40576u0)) : jM33016n1;
        MediaSource.MediaPeriodId mediaPeriodId = this.f40576u0.f40755b;
        return new Player.PositionInfo(obj, currentMediaItemIndex, mediaItem, obj2, iMo32281f, jM33016n1, jM33016n2, mediaPeriodId.f42655b, mediaPeriodId.f42656c);
    }

    /* JADX INFO: renamed from: J0 */
    private Player.PositionInfo m33550J0(int i3, PlaybackInfo playbackInfo, int i4) {
        int i5;
        Object obj;
        MediaItem mediaItem;
        Object obj2;
        int i6;
        long jM33552K0;
        long jM33552K1;
        Timeline.Period period = new Timeline.Period();
        if (playbackInfo.f40754a.m32362u()) {
            i5 = i4;
            obj = null;
            mediaItem = null;
            obj2 = null;
            i6 = -1;
        } else {
            Object obj3 = playbackInfo.f40755b.f42654a;
            playbackInfo.f40754a.mo32285l(obj3, period);
            int i7 = period.f39477d;
            int iMo32281f = playbackInfo.f40754a.mo32281f(obj3);
            Object obj4 = playbackInfo.f40754a.m32361r(i7, this.f38834a).f39503b;
            mediaItem = this.f38834a.f39505d;
            obj2 = obj3;
            i6 = iMo32281f;
            obj = obj4;
            i5 = i7;
        }
        if (i3 == 0) {
            if (playbackInfo.f40755b.m36008c()) {
                MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f40755b;
                jM33552K0 = period.m32368e(mediaPeriodId.f42655b, mediaPeriodId.f42656c);
                jM33552K1 = m33552K0(playbackInfo);
            } else {
                jM33552K0 = playbackInfo.f40755b.f42658e != -1 ? m33552K0(this.f40576u0) : period.f39479g + period.f39478f;
                jM33552K1 = jM33552K0;
            }
        } else if (playbackInfo.f40755b.m36008c()) {
            jM33552K0 = playbackInfo.f40771r;
            jM33552K1 = m33552K0(playbackInfo);
        } else {
            jM33552K0 = period.f39479g + playbackInfo.f40771r;
            jM33552K1 = jM33552K0;
        }
        long jM33016n1 = Util.m33016n1(jM33552K0);
        long jM33016n2 = Util.m33016n1(jM33552K1);
        MediaSource.MediaPeriodId mediaPeriodId2 = playbackInfo.f40755b;
        return new Player.PositionInfo(obj, i5, mediaItem, obj2, i6, jM33016n1, jM33016n2, mediaPeriodId2.f42655b, mediaPeriodId2.f42656c);
    }

    /* JADX INFO: renamed from: K0 */
    private static long m33552K0(PlaybackInfo playbackInfo) {
        Timeline.Window window = new Timeline.Window();
        Timeline.Period period = new Timeline.Period();
        playbackInfo.f40754a.mo32285l(playbackInfo.f40755b.f42654a, period);
        return playbackInfo.f40756c == C16907C.TIME_UNSET ? playbackInfo.f40754a.m32361r(period.f39477d, window).m32392e() : period.m32381r() + playbackInfo.f40756c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public void m33565R0(ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        long j3;
        boolean z2;
        long jM33609n1;
        int i3 = this.f40519J - playbackInfoUpdate.f40653c;
        this.f40519J = i3;
        boolean z3 = true;
        if (playbackInfoUpdate.f40654d) {
            this.f40520K = playbackInfoUpdate.f40655e;
            this.f40521L = true;
        }
        if (playbackInfoUpdate.f40656f) {
            this.f40522M = playbackInfoUpdate.f40657g;
        }
        if (i3 == 0) {
            Timeline timeline = playbackInfoUpdate.f40652b.f40754a;
            if (!this.f40576u0.f40754a.m32362u() && timeline.m32362u()) {
                this.f40578v0 = -1;
                this.f40582x0 = 0L;
                this.f40580w0 = 0;
            }
            if (!timeline.m32362u()) {
                List listM34027J = ((PlaylistTimeline) timeline).m34027J();
                Assertions.m32646g(listM34027J.size() == this.f40563o.size());
                for (int i4 = 0; i4 < listM34027J.size(); i4++) {
                    ((MediaSourceHolderSnapshot) this.f40563o.get(i4)).m33693c((Timeline) listM34027J.get(i4));
                }
            }
            if (this.f40521L) {
                if (playbackInfoUpdate.f40652b.f40755b.equals(this.f40576u0.f40755b) && playbackInfoUpdate.f40652b.f40757d == this.f40576u0.f40771r) {
                    z3 = false;
                }
                if (z3) {
                    if (timeline.m32362u() || playbackInfoUpdate.f40652b.f40755b.m36008c()) {
                        jM33609n1 = playbackInfoUpdate.f40652b.f40757d;
                    } else {
                        PlaybackInfo playbackInfo = playbackInfoUpdate.f40652b;
                        jM33609n1 = m33609n1(timeline, playbackInfo.f40755b, playbackInfo.f40757d);
                    }
                    j3 = jM33609n1;
                } else {
                    j3 = -9223372036854775807L;
                }
                z2 = z3;
            } else {
                j3 = -9223372036854775807L;
                z2 = false;
            }
            this.f40521L = false;
            m33535D1(playbackInfoUpdate.f40652b, 1, this.f40522M, z2, this.f40520K, j3, -1, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M0 */
    public boolean m33556M0() {
        AudioManager audioManager = this.f40515F;
        if (audioManager == null || Util.f39943a < 23) {
            return true;
        }
        return Api23.m33646a(this.f40543e, audioManager.getDevices(2));
    }

    /* JADX INFO: renamed from: N0 */
    private int m33558N0(int i3) {
        AudioTrack audioTrack = this.f40531V;
        if (audioTrack != null && audioTrack.getAudioSessionId() != i3) {
            this.f40531V.release();
            this.f40531V = null;
        }
        if (this.f40531V == null) {
            this.f40531V = new AudioTrack(3, 4000, 4, 2, 2, 0, i3);
        }
        return this.f40531V.getAudioSessionId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public /* synthetic */ void m33563Q0(Player.Listener listener, FlagSet flagSet) {
        listener.onEvents(this.f40545f, new Player.Events(flagSet));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public /* synthetic */ void m33567S0(final ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate) {
        this.f40551i.post(new Runnable() { // from class: androidx.media3.exoplayer.f0
            @Override // java.lang.Runnable
            public final void run() {
                this.f41670b.m33565R0(playbackInfoUpdate);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public static /* synthetic */ void m33569T0(Player.Listener listener) {
        listener.onPlayerError(ExoPlaybackException.m33505m(new ExoTimeoutException(1), 1003));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public /* synthetic */ void m33573V0(Player.Listener listener) {
        listener.onAvailableCommandsChanged(this.f40526Q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public static /* synthetic */ void m33575W0(PlaybackInfo playbackInfo, int i3, Player.Listener listener) {
        listener.onTimelineChanged(playbackInfo.f40754a, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public static /* synthetic */ void m33577X0(int i3, Player.PositionInfo positionInfo, Player.PositionInfo positionInfo2, Player.Listener listener) {
        listener.onPositionDiscontinuity(i3);
        listener.onPositionDiscontinuity(positionInfo, positionInfo2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static /* synthetic */ void m33581Z0(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlayerErrorChanged(playbackInfo.f40759f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static /* synthetic */ void m33583a1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlayerError(playbackInfo.f40759f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public static /* synthetic */ void m33585b1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onTracksChanged(playbackInfo.f40762i.f43347d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public static /* synthetic */ void m33589d1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onLoadingChanged(playbackInfo.f40760g);
        listener.onIsLoadingChanged(playbackInfo.f40760g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public static /* synthetic */ void m33591e1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlayerStateChanged(playbackInfo.f40765l, playbackInfo.f40758e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static /* synthetic */ void m33593f1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlaybackStateChanged(playbackInfo.f40758e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public static /* synthetic */ void m33595g1(PlaybackInfo playbackInfo, int i3, Player.Listener listener) {
        listener.onPlayWhenReadyChanged(playbackInfo.f40765l, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public static /* synthetic */ void m33597h1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlaybackSuppressionReasonChanged(playbackInfo.f40766m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public static /* synthetic */ void m33599i1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onIsPlayingChanged(playbackInfo.m34008n());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public static /* synthetic */ void m33601j1(PlaybackInfo playbackInfo, Player.Listener listener) {
        listener.onPlaybackParametersChanged(playbackInfo.f40767n);
    }

    /* JADX INFO: renamed from: k1 */
    private PlaybackInfo m33603k1(PlaybackInfo playbackInfo, Timeline timeline, Pair pair) {
        Assertions.m32640a(timeline.m32362u() || pair != null);
        Timeline timeline2 = playbackInfo.f40754a;
        long jM33531C0 = m33531C0(playbackInfo);
        PlaybackInfo playbackInfoM34006j = playbackInfo.m34006j(timeline);
        if (timeline.m32362u()) {
            MediaSource.MediaPeriodId mediaPeriodIdM33996l = PlaybackInfo.m33996l();
            long jM32936G0 = Util.m32936G0(this.f40582x0);
            PlaybackInfo playbackInfoM33999c = playbackInfoM34006j.m34000d(mediaPeriodIdM33996l, jM32936G0, jM32936G0, jM32936G0, 0L, TrackGroupArray.f42894f, this.f40537b, ImmutableList.m80208z()).m33999c(mediaPeriodIdM33996l);
            playbackInfoM33999c.f40769p = playbackInfoM33999c.f40771r;
            return playbackInfoM33999c;
        }
        Object obj = playbackInfoM34006j.f40755b.f42654a;
        boolean zEquals = obj.equals(((Pair) Util.m32999i(pair)).first);
        MediaSource.MediaPeriodId mediaPeriodId = !zEquals ? new MediaSource.MediaPeriodId(pair.first) : playbackInfoM34006j.f40755b;
        long jLongValue = ((Long) pair.second).longValue();
        long jM32936G1 = Util.m32936G0(jM33531C0);
        if (!timeline2.m32362u()) {
            jM32936G1 -= timeline2.mo32285l(obj, this.f40561n).m32381r();
        }
        if (!zEquals || jLongValue < jM32936G1) {
            Assertions.m32646g(!mediaPeriodId.m36008c());
            PlaybackInfo playbackInfoM33999c2 = playbackInfoM34006j.m34000d(mediaPeriodId, jLongValue, jLongValue, jLongValue, 0L, !zEquals ? TrackGroupArray.f42894f : playbackInfoM34006j.f40761h, !zEquals ? this.f40537b : playbackInfoM34006j.f40762i, !zEquals ? ImmutableList.m80208z() : playbackInfoM34006j.f40763j).m33999c(mediaPeriodId);
            playbackInfoM33999c2.f40769p = jLongValue;
            return playbackInfoM33999c2;
        }
        if (jLongValue == jM32936G1) {
            int iMo32281f = timeline.mo32281f(playbackInfoM34006j.f40764k.f42654a);
            if (iMo32281f == -1 || timeline.m32358j(iMo32281f, this.f40561n).f39477d != timeline.mo32285l(mediaPeriodId.f42654a, this.f40561n).f39477d) {
                timeline.mo32285l(mediaPeriodId.f42654a, this.f40561n);
                long jM32368e = mediaPeriodId.m36008c() ? this.f40561n.m32368e(mediaPeriodId.f42655b, mediaPeriodId.f42656c) : this.f40561n.f39478f;
                playbackInfoM34006j = playbackInfoM34006j.m34000d(mediaPeriodId, playbackInfoM34006j.f40771r, playbackInfoM34006j.f40771r, playbackInfoM34006j.f40757d, jM32368e - playbackInfoM34006j.f40771r, playbackInfoM34006j.f40761h, playbackInfoM34006j.f40762i, playbackInfoM34006j.f40763j).m33999c(mediaPeriodId);
                playbackInfoM34006j.f40769p = jM32368e;
            }
        } else {
            Assertions.m32646g(!mediaPeriodId.m36008c());
            long jMax = Math.max(0L, playbackInfoM34006j.f40770q - (jLongValue - jM32936G1));
            long j3 = playbackInfoM34006j.f40769p;
            if (playbackInfoM34006j.f40764k.equals(playbackInfoM34006j.f40755b)) {
                j3 = jLongValue + jMax;
            }
            playbackInfoM34006j = playbackInfoM34006j.m34000d(mediaPeriodId, jLongValue, jLongValue, jLongValue, jMax, playbackInfoM34006j.f40761h, playbackInfoM34006j.f40762i, playbackInfoM34006j.f40763j);
            playbackInfoM34006j.f40769p = j3;
        }
        return playbackInfoM34006j;
    }

    /* JADX INFO: renamed from: l1 */
    private Pair m33605l1(Timeline timeline, int i3, long j3) {
        if (timeline.m32362u()) {
            this.f40578v0 = i3;
            if (j3 == C16907C.TIME_UNSET) {
                j3 = 0;
            }
            this.f40582x0 = j3;
            this.f40580w0 = 0;
            return null;
        }
        if (i3 == -1 || i3 >= timeline.mo32290t()) {
            i3 = timeline.mo32280e(this.f40518I);
            j3 = timeline.m32361r(i3, this.f38834a).m32391d();
        }
        return timeline.m32359n(this.f38834a, this.f40561n, i3, Util.m32936G0(j3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public void m33607m1(final int i3, final int i4) {
        if (i3 == this.f40544e0.m32883b() && i4 == this.f40544e0.m32882a()) {
            return;
        }
        this.f40544e0 = new Size(i3, i4);
        this.f40557l.m32754l(24, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.h0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onSurfaceSizeChanged(i3, i4);
            }
        });
        m33617r1(2, 14, new Size(i3, i4));
    }

    /* JADX INFO: renamed from: n1 */
    private long m33609n1(Timeline timeline, MediaSource.MediaPeriodId mediaPeriodId, long j3) {
        timeline.mo32285l(mediaPeriodId.f42654a, this.f40561n);
        return j3 + this.f40561n.m32381r();
    }

    /* JADX INFO: renamed from: o1 */
    private PlaybackInfo m33611o1(PlaybackInfo playbackInfo, int i3, int i4) {
        int iM33537E0 = m33537E0(playbackInfo);
        long jM33531C0 = m33531C0(playbackInfo);
        Timeline timeline = playbackInfo.f40754a;
        int size = this.f40563o.size();
        this.f40519J++;
        m33613p1(i3, i4);
        Timeline timelineM33633y0 = m33633y0();
        PlaybackInfo playbackInfoM33603k1 = m33603k1(playbackInfo, timelineM33633y0, m33540F0(timeline, timelineM33633y0, iM33537E0, jM33531C0));
        int i5 = playbackInfoM33603k1.f40758e;
        if (i5 != 1 && i5 != 4 && i3 < i4 && i4 == size && iM33537E0 >= playbackInfoM33603k1.f40754a.mo32290t()) {
            playbackInfoM33603k1 = playbackInfoM33603k1.m34004h(4);
        }
        this.f40555k.m33814p0(i3, i4, this.f40524O);
        return playbackInfoM33603k1;
    }

    /* JADX INFO: renamed from: p1 */
    private void m33613p1(int i3, int i4) {
        for (int i5 = i4 - 1; i5 >= i3; i5--) {
            this.f40563o.remove(i5);
        }
        this.f40524O = this.f40524O.mo36185a(i3, i4);
    }

    /* JADX INFO: renamed from: q1 */
    private void m33615q1() {
        if (this.f40535Z != null) {
            m33636z0(this.f40583y).m34023n(10000).m34022m(null).m34021l();
            this.f40535Z.m37155i(this.f40581x);
            this.f40535Z = null;
        }
        TextureView textureView = this.f40538b0;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != this.f40581x) {
                Log.m32767i("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.f40538b0.setSurfaceTextureListener(null);
            }
            this.f40538b0 = null;
        }
        SurfaceHolder surfaceHolder = this.f40534Y;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this.f40581x);
            this.f40534Y = null;
        }
    }

    /* JADX INFO: renamed from: r1 */
    private void m33617r1(int i3, int i4, Object obj) {
        for (Renderer renderer : this.f40547g) {
            if (renderer.getTrackType() == i3) {
                m33636z0(renderer).m34023n(i4).m34022m(obj).m34021l();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s1 */
    public void m33619s1() {
        m33617r1(1, 2, Float.valueOf(this.f40554j0 * this.f40510A.m33423g()));
    }

    /* JADX INFO: renamed from: t0 */
    private List m33621t0(int i3, List list) {
        ArrayList arrayList = new ArrayList();
        for (int i4 = 0; i4 < list.size(); i4++) {
            MediaSourceList.MediaSourceHolder mediaSourceHolder = new MediaSourceList.MediaSourceHolder((MediaSource) list.get(i4), this.f40565p);
            arrayList.add(mediaSourceHolder);
            this.f40563o.add(i4 + i3, new MediaSourceHolderSnapshot(mediaSourceHolder.f40731b, mediaSourceHolder.f40730a));
        }
        this.f40524O = this.f40524O.cloneAndInsert(i3, arrayList.size());
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public MediaMetadata m33623u0() {
        Timeline currentTimeline = getCurrentTimeline();
        if (currentTimeline.m32362u()) {
            return this.f40574t0;
        }
        return this.f40574t0.m32032b().m32068J(currentTimeline.m32361r(getCurrentMediaItemIndex(), this.f38834a).f39505d.f39030g).m32066H();
    }

    /* JADX INFO: renamed from: v1 */
    private void m33625v1(List list, int i3, long j3, boolean z2) {
        int i4;
        long j4;
        int iM33537E0 = m33537E0(this.f40576u0);
        long currentPosition = getCurrentPosition();
        this.f40519J++;
        if (!this.f40563o.isEmpty()) {
            m33613p1(0, this.f40563o.size());
        }
        List listM33621t0 = m33621t0(0, list);
        Timeline timelineM33633y0 = m33633y0();
        if (!timelineM33633y0.m32362u() && i3 >= timelineM33633y0.mo32290t()) {
            throw new IllegalSeekPositionException(timelineM33633y0, i3, j3);
        }
        if (z2) {
            int iMo32280e = timelineM33633y0.mo32280e(this.f40518I);
            j4 = C16907C.TIME_UNSET;
            i4 = iMo32280e;
        } else if (i3 == -1) {
            i4 = iM33537E0;
            j4 = currentPosition;
        } else {
            i4 = i3;
            j4 = j3;
        }
        PlaybackInfo playbackInfoM33603k1 = m33603k1(this.f40576u0, timelineM33633y0, m33605l1(timelineM33633y0, i4, j4));
        int i5 = playbackInfoM33603k1.f40758e;
        if (i4 != -1 && i5 != 1) {
            i5 = (timelineM33633y0.m32362u() || i4 >= timelineM33633y0.mo32290t()) ? 4 : 2;
        }
        PlaybackInfo playbackInfoM34004h = playbackInfoM33603k1.m34004h(i5);
        this.f40555k.m33803Q0(listM33621t0, i4, Util.m32936G0(j4), this.f40524O);
        m33535D1(playbackInfoM34004h, 0, 1, (this.f40576u0.f40755b.f42654a.equals(playbackInfoM34004h.f40755b.f42654a) || this.f40576u0.f40754a.m32362u()) ? false : true, 4, m33534D0(playbackInfoM34004h), -1, false);
    }

    /* JADX INFO: renamed from: w0 */
    private int m33627w0(boolean z2, int i3) {
        if (z2 && i3 != 1) {
            return 1;
        }
        if (!this.f40516G) {
            return 0;
        }
        if (!z2 || m33556M0()) {
            return (z2 || this.f40576u0.f40766m != 3) ? 0 : 3;
        }
        return 3;
    }

    /* JADX INFO: renamed from: w1 */
    private void m33628w1(SurfaceHolder surfaceHolder) {
        this.f40536a0 = false;
        this.f40534Y = surfaceHolder;
        surfaceHolder.addCallback(this.f40581x);
        Surface surface = this.f40534Y.getSurface();
        if (surface == null || !surface.isValid()) {
            m33607m1(0, 0);
        } else {
            Rect surfaceFrame = this.f40534Y.getSurfaceFrame();
            m33607m1(surfaceFrame.width(), surfaceFrame.height());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static DeviceInfo m33630x0(StreamVolumeManager streamVolumeManager) {
        return new DeviceInfo.Builder(0).m31812g(streamVolumeManager != null ? streamVolumeManager.m34041d() : 0).m31811f(streamVolumeManager != null ? streamVolumeManager.m34040c() : 0).m31810e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x1 */
    public void m33631x1(SurfaceTexture surfaceTexture) {
        Surface surface = new Surface(surfaceTexture);
        m33634y1(surface);
        this.f40533X = surface;
    }

    /* JADX INFO: renamed from: y0 */
    private Timeline m33633y0() {
        return new PlaylistTimeline(this.f40563o, this.f40524O);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y1 */
    public void m33634y1(Object obj) {
        ArrayList arrayList = new ArrayList();
        boolean z2 = false;
        for (Renderer renderer : this.f40547g) {
            if (renderer.getTrackType() == 2) {
                arrayList.add(m33636z0(renderer).m34023n(1).m34022m(obj).m34021l());
            }
        }
        Object obj2 = this.f40532W;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((PlayerMessage) it.next()).m34010a(this.f40514E);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z2 = true;
            }
            Object obj3 = this.f40532W;
            Surface surface = this.f40533X;
            if (obj3 == surface) {
                surface.release();
                this.f40533X = null;
            }
        }
        this.f40532W = obj;
        if (z2) {
            m33527A1(ExoPlaybackException.m33505m(new ExoTimeoutException(3), 1003));
        }
    }

    /* JADX INFO: renamed from: z0 */
    private PlayerMessage m33636z0(PlayerMessage.Target target) {
        int iM33537E0 = m33537E0(this.f40576u0);
        ExoPlayerImplInternal exoPlayerImplInternal = this.f40555k;
        return new PlayerMessage(exoPlayerImplInternal, target, this.f40576u0.f40754a, iM33537E0 == -1 ? 0 : iM33537E0, this.f40579w, exoPlayerImplInternal.m33801B());
    }

    /* JADX INFO: renamed from: B0 */
    public Looper m33637B0() {
        return this.f40571s;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public ExoPlaybackException mo31917c() {
        m33546H1();
        return this.f40576u0.f40759f;
    }

    /* JADX INFO: renamed from: O0 */
    public boolean m33639O0() {
        m33546H1();
        return this.f40576u0.f40768o;
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: a */
    public void mo32148a(int i3, int i4) {
        m33546H1();
        Assertions.m32640a(i3 >= 0 && i4 >= i3);
        int size = this.f40563o.size();
        int iMin = Math.min(i4, size);
        if (i3 >= size || i3 == iMin) {
            return;
        }
        PlaybackInfo playbackInfoM33611o1 = m33611o1(this.f40576u0, i3, iMin);
        m33535D1(playbackInfoM33611o1, 0, 1, !playbackInfoM33611o1.f40755b.f42654a.equals(this.f40576u0.f40755b.f42654a), 4, m33534D0(playbackInfoM33611o1), -1, false);
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: e */
    public DecoderCounters mo33508e() {
        m33546H1();
        return this.f40546f0;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: f */
    public DecoderCounters mo33509f() {
        m33546H1();
        return this.f40548g0;
    }

    @Override // androidx.media3.common.Player
    public long getContentPosition() {
        m33546H1();
        return m33531C0(this.f40576u0);
    }

    @Override // androidx.media3.common.Player
    public int getCurrentAdGroupIndex() {
        m33546H1();
        if (isPlayingAd()) {
            return this.f40576u0.f40755b.f42655b;
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public int getCurrentAdIndexInAdGroup() {
        m33546H1();
        if (isPlayingAd()) {
            return this.f40576u0.f40755b.f42656c;
        }
        return -1;
    }

    @Override // androidx.media3.common.Player
    public int getCurrentMediaItemIndex() {
        m33546H1();
        int iM33537E0 = m33537E0(this.f40576u0);
        if (iM33537E0 == -1) {
            return 0;
        }
        return iM33537E0;
    }

    @Override // androidx.media3.common.Player
    public int getCurrentPeriodIndex() {
        m33546H1();
        if (this.f40576u0.f40754a.m32362u()) {
            return this.f40580w0;
        }
        PlaybackInfo playbackInfo = this.f40576u0;
        return playbackInfo.f40754a.mo32281f(playbackInfo.f40755b.f42654a);
    }

    @Override // androidx.media3.common.Player
    public long getCurrentPosition() {
        m33546H1();
        return Util.m33016n1(m33534D0(this.f40576u0));
    }

    @Override // androidx.media3.common.Player
    public Timeline getCurrentTimeline() {
        m33546H1();
        return this.f40576u0.f40754a;
    }

    @Override // androidx.media3.common.Player
    public Tracks getCurrentTracks() {
        m33546H1();
        return this.f40576u0.f40762i.f43347d;
    }

    @Override // androidx.media3.common.Player
    public long getDuration() {
        m33546H1();
        if (!isPlayingAd()) {
            return mo31776d();
        }
        PlaybackInfo playbackInfo = this.f40576u0;
        MediaSource.MediaPeriodId mediaPeriodId = playbackInfo.f40755b;
        playbackInfo.f40754a.mo32285l(mediaPeriodId.f42654a, this.f40561n);
        return Util.m33016n1(this.f40561n.m32368e(mediaPeriodId.f42655b, mediaPeriodId.f42656c));
    }

    @Override // androidx.media3.common.Player
    public boolean getPlayWhenReady() {
        m33546H1();
        return this.f40576u0.f40765l;
    }

    @Override // androidx.media3.common.Player
    public PlaybackParameters getPlaybackParameters() {
        m33546H1();
        return this.f40576u0.f40767n;
    }

    @Override // androidx.media3.common.Player
    public int getPlaybackState() {
        m33546H1();
        return this.f40576u0.f40758e;
    }

    @Override // androidx.media3.common.Player
    public int getPlaybackSuppressionReason() {
        m33546H1();
        return this.f40576u0.f40766m;
    }

    @Override // androidx.media3.common.Player
    public int getRepeatMode() {
        m33546H1();
        return this.f40517H;
    }

    @Override // androidx.media3.common.Player
    public boolean getShuffleModeEnabled() {
        m33546H1();
        return this.f40518I;
    }

    @Override // androidx.media3.common.Player
    public long getTotalBufferedDuration() {
        m33546H1();
        return Util.m33016n1(this.f40576u0.f40770q);
    }

    @Override // androidx.media3.common.Player
    public float getVolume() {
        m33546H1();
        return this.f40554j0;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: h */
    public Format mo33510h() {
        m33546H1();
        return this.f40529T;
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: i */
    public Format mo33511i() {
        m33546H1();
        return this.f40530U;
    }

    @Override // androidx.media3.common.Player
    public boolean isPlayingAd() {
        m33546H1();
        return this.f40576u0.f40755b.m36008c();
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: j */
    public void mo33512j(MediaSource mediaSource, boolean z2) {
        m33546H1();
        m33643u1(Collections.singletonList(mediaSource), z2);
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: k */
    public void mo31918k(Player.Listener listener) {
        m33546H1();
        this.f40557l.m32753k((Player.Listener) Assertions.m32644e(listener));
    }

    @Override // androidx.media3.common.Player
    /* JADX INFO: renamed from: l */
    public void mo31919l(Player.Listener listener) {
        this.f40557l.m32747c((Player.Listener) Assertions.m32644e(listener));
    }

    @Override // androidx.media3.exoplayer.ExoPlayer
    /* JADX INFO: renamed from: m */
    public void mo33513m(MediaSource mediaSource) {
        m33546H1();
        m33642t1(Collections.singletonList(mediaSource));
    }

    @Override // androidx.media3.common.BasePlayer
    /* JADX INFO: renamed from: p */
    public void mo31779p(int i3, long j3, int i4, boolean z2) {
        m33546H1();
        Assertions.m32640a(i3 >= 0);
        this.f40569r.mo34070q();
        Timeline timeline = this.f40576u0.f40754a;
        if (timeline.m32362u() || i3 < timeline.mo32290t()) {
            this.f40519J++;
            if (isPlayingAd()) {
                Log.m32767i("ExoPlayerImpl", "seekTo ignored because an ad is playing");
                ExoPlayerImplInternal.PlaybackInfoUpdate playbackInfoUpdate = new ExoPlayerImplInternal.PlaybackInfoUpdate(this.f40576u0);
                playbackInfoUpdate.m33825b(1);
                this.f40553j.mo33829a(playbackInfoUpdate);
                return;
            }
            PlaybackInfo playbackInfoM34004h = this.f40576u0;
            int i5 = playbackInfoM34004h.f40758e;
            if (i5 == 3 || (i5 == 4 && !timeline.m32362u())) {
                playbackInfoM34004h = this.f40576u0.m34004h(2);
            }
            int currentMediaItemIndex = getCurrentMediaItemIndex();
            PlaybackInfo playbackInfoM33603k1 = m33603k1(playbackInfoM34004h, timeline, m33605l1(timeline, i3, j3));
            this.f40555k.m33802D0(timeline, i3, Util.m32936G0(j3));
            m33535D1(playbackInfoM33603k1, 0, 1, true, 1, m33534D0(playbackInfoM33603k1), currentMediaItemIndex, z2);
        }
    }

    @Override // androidx.media3.common.Player
    public void prepare() {
        m33546H1();
        boolean playWhenReady = getPlayWhenReady();
        int iM33426p = this.f40510A.m33426p(playWhenReady, 2);
        m33532C1(playWhenReady, iM33426p, m33543G0(playWhenReady, iM33426p));
        PlaybackInfo playbackInfo = this.f40576u0;
        if (playbackInfo.f40758e != 1) {
            return;
        }
        PlaybackInfo playbackInfoM34002f = playbackInfo.m34002f(null);
        PlaybackInfo playbackInfoM34004h = playbackInfoM34002f.m34004h(playbackInfoM34002f.f40754a.m32362u() ? 4 : 2);
        this.f40519J++;
        this.f40555k.m33812j0();
        m33535D1(playbackInfoM34004h, 1, 1, false, 5, C16907C.TIME_UNSET, -1, false);
    }

    /* JADX INFO: renamed from: r0 */
    public void m33640r0(AnalyticsListener analyticsListener) {
        this.f40569r.mo34053C((AnalyticsListener) Assertions.m32644e(analyticsListener));
    }

    @Override // androidx.media3.common.Player
    public void release() {
        AudioTrack audioTrack;
        Log.m32764f("ExoPlayerImpl", "Release " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.2.1] [" + Util.f39947e + "] [" + MediaLibraryInfo.m32027b() + C14170v8.i.f104248e);
        m33546H1();
        if (Util.f39943a < 21 && (audioTrack = this.f40531V) != null) {
            audioTrack.release();
            this.f40531V = null;
        }
        this.f40584z.m33408b(false);
        StreamVolumeManager streamVolumeManager = this.f40511B;
        if (streamVolumeManager != null) {
            streamVolumeManager.m34042g();
        }
        this.f40512C.m34048b(false);
        this.f40513D.m34051b(false);
        this.f40510A.m33424i();
        if (!this.f40555k.m33813l0()) {
            this.f40557l.m32754l(10, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.i0
                @Override // androidx.media3.common.util.ListenerSet.Event
                public final void invoke(Object obj) {
                    ExoPlayerImpl.m33569T0((Player.Listener) obj);
                }
            });
        }
        this.f40557l.m32752j();
        this.f40551i.removeCallbacksAndMessages(null);
        this.f40573t.mo35672b(this.f40569r);
        PlaybackInfo playbackInfo = this.f40576u0;
        if (playbackInfo.f40768o) {
            this.f40576u0 = playbackInfo.m33997a();
        }
        PlaybackInfo playbackInfoM34004h = this.f40576u0.m34004h(1);
        this.f40576u0 = playbackInfoM34004h;
        PlaybackInfo playbackInfoM33999c = playbackInfoM34004h.m33999c(playbackInfoM34004h.f40755b);
        this.f40576u0 = playbackInfoM33999c;
        playbackInfoM33999c.f40769p = playbackInfoM33999c.f40771r;
        this.f40576u0.f40770q = 0L;
        this.f40569r.release();
        this.f40549h.mo36510i();
        m33615q1();
        Surface surface = this.f40533X;
        if (surface != null) {
            surface.release();
            this.f40533X = null;
        }
        if (this.f40566p0) {
            ((PriorityTaskManager) Assertions.m32644e(this.f40564o0)).m32166d(0);
            this.f40566p0 = false;
        }
        this.f40558l0 = CueGroup.f39822d;
        this.f40568q0 = true;
    }

    /* JADX INFO: renamed from: s0 */
    public void m33641s0(ExoPlayer.AudioOffloadListener audioOffloadListener) {
        this.f40559m.add(audioOffloadListener);
    }

    @Override // androidx.media3.common.Player
    public void setPlayWhenReady(boolean z2) {
        m33546H1();
        int iM33426p = this.f40510A.m33426p(z2, getPlaybackState());
        m33532C1(z2, iM33426p, m33543G0(z2, iM33426p));
    }

    @Override // androidx.media3.common.Player
    public void setVideoSurfaceView(SurfaceView surfaceView) {
        m33546H1();
        if (surfaceView instanceof VideoDecoderOutputBufferRenderer) {
            m33615q1();
            m33634y1(surfaceView);
            m33628w1(surfaceView.getHolder());
        } else {
            if (!(surfaceView instanceof SphericalGLSurfaceView)) {
                m33645z1(surfaceView == null ? null : surfaceView.getHolder());
                return;
            }
            m33615q1();
            this.f40535Z = (SphericalGLSurfaceView) surfaceView;
            m33636z0(this.f40583y).m34023n(10000).m34022m(this.f40535Z).m34021l();
            this.f40535Z.m37154d(this.f40581x);
            m33634y1(this.f40535Z.getVideoSurface());
            m33628w1(surfaceView.getHolder());
        }
    }

    @Override // androidx.media3.common.Player
    public void setVideoTextureView(TextureView textureView) {
        m33546H1();
        if (textureView == null) {
            m33644v0();
            return;
        }
        m33615q1();
        this.f40538b0 = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            Log.m32767i("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f40581x);
        SurfaceTexture surfaceTexture = textureView.isAvailable() ? textureView.getSurfaceTexture() : null;
        if (surfaceTexture == null) {
            m33634y1(null);
            m33607m1(0, 0);
        } else {
            m33631x1(surfaceTexture);
            m33607m1(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // androidx.media3.common.Player
    public void setVolume(float f3) {
        m33546H1();
        final float fM33017o = Util.m33017o(f3, 0.0f, 1.0f);
        if (this.f40554j0 == fM33017o) {
            return;
        }
        this.f40554j0 = fM33017o;
        m33619s1();
        this.f40557l.m32754l(22, new ListenerSet.Event() { // from class: androidx.media3.exoplayer.e0
            @Override // androidx.media3.common.util.ListenerSet.Event
            public final void invoke(Object obj) {
                ((Player.Listener) obj).onVolumeChanged(fM33017o);
            }
        });
    }

    @Override // androidx.media3.common.Player
    public void stop() {
        m33546H1();
        this.f40510A.m33426p(getPlayWhenReady(), 1);
        m33527A1(null);
        this.f40558l0 = new CueGroup(ImmutableList.m80208z(), this.f40576u0.f40771r);
    }

    /* JADX INFO: renamed from: t1 */
    public void m33642t1(List list) {
        m33546H1();
        m33643u1(list, true);
    }

    /* JADX INFO: renamed from: u1 */
    public void m33643u1(List list, boolean z2) {
        m33546H1();
        m33625v1(list, -1, C16907C.TIME_UNSET, z2);
    }

    /* JADX INFO: renamed from: v0 */
    public void m33644v0() {
        m33546H1();
        m33615q1();
        m33634y1(null);
        m33607m1(0, 0);
    }

    /* JADX INFO: renamed from: z1 */
    public void m33645z1(SurfaceHolder surfaceHolder) {
        m33546H1();
        if (surfaceHolder == null) {
            m33644v0();
            return;
        }
        m33615q1();
        this.f40536a0 = true;
        this.f40534Y = surfaceHolder;
        surfaceHolder.addCallback(this.f40581x);
        Surface surface = surfaceHolder.getSurface();
        if (surface == null || !surface.isValid()) {
            m33634y1(null);
            m33607m1(0, 0);
        } else {
            m33634y1(surface);
            Rect surfaceFrame = surfaceHolder.getSurfaceFrame();
            m33607m1(surfaceFrame.width(), surfaceFrame.height());
        }
    }
}
