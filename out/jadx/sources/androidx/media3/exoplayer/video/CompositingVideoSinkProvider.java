package androidx.media3.exoplayer.video;

import android.content.Context;
import android.os.Handler;
import android.util.Pair;
import android.view.Surface;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.DebugViewProvider;
import androidx.media3.common.Effect;
import androidx.media3.common.Format;
import androidx.media3.common.FrameInfo;
import androidx.media3.common.PreviewingVideoGraph;
import androidx.media3.common.SurfaceInfo;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.VideoFrameProcessor;
import androidx.media3.common.VideoGraph;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.LongArrayQueue;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.audio.ExecutorC2760x0;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
final class CompositingVideoSinkProvider implements VideoSinkProvider {

    /* JADX INFO: renamed from: a */
    private final Context f43607a;

    /* JADX INFO: renamed from: b */
    private final PreviewingVideoGraph.Factory f43608b;

    /* JADX INFO: renamed from: c */
    private final VideoSink.RenderControl f43609c;

    /* JADX INFO: renamed from: d */
    private VideoSinkImpl f43610d;

    /* JADX INFO: renamed from: e */
    private List f43611e;

    /* JADX INFO: renamed from: f */
    private VideoFrameMetadataListener f43612f;

    /* JADX INFO: renamed from: g */
    private boolean f43613g;

    /* JADX INFO: loaded from: classes12.dex */
    private static final class ReflectivePreviewingSingleInputVideoGraphFactory implements PreviewingVideoGraph.Factory {

        /* JADX INFO: renamed from: a */
        private final VideoFrameProcessor.Factory f43614a;

        public ReflectivePreviewingSingleInputVideoGraphFactory(VideoFrameProcessor.Factory factory) {
            this.f43614a = factory;
        }

        @Override // androidx.media3.common.PreviewingVideoGraph.Factory
        /* JADX INFO: renamed from: a */
        public PreviewingVideoGraph mo32162a(Context context, ColorInfo colorInfo, ColorInfo colorInfo2, DebugViewProvider debugViewProvider, VideoGraph.Listener listener, Executor executor, List list, long j3) throws VideoFrameProcessingException {
            try {
                try {
                    return ((PreviewingVideoGraph.Factory) Class.forName("androidx.media3.effect.PreviewingSingleInputVideoGraph$Factory").getConstructor(VideoFrameProcessor.Factory.class).newInstance(this.f43614a)).mo32162a(context, colorInfo, colorInfo2, debugViewProvider, listener, executor, list, j3);
                } catch (Exception e3) {
                    e = e3;
                    throw VideoFrameProcessingException.m32496a(e);
                }
            } catch (Exception e4) {
                e = e4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes3.dex */
    static final class VideoSinkImpl implements VideoSink, VideoGraph.Listener {

        /* JADX INFO: renamed from: A */
        private boolean f43615A;

        /* JADX INFO: renamed from: a */
        private final Context f43616a;

        /* JADX INFO: renamed from: b */
        private final VideoSink.RenderControl f43617b;

        /* JADX INFO: renamed from: c */
        private final VideoFrameProcessor f43618c;

        /* JADX INFO: renamed from: g */
        private final Handler f43622g;

        /* JADX INFO: renamed from: h */
        private final int f43623h;

        /* JADX INFO: renamed from: i */
        private final ArrayList f43624i;

        /* JADX INFO: renamed from: j */
        private final Effect f43625j;

        /* JADX INFO: renamed from: k */
        private VideoSink.Listener f43626k;

        /* JADX INFO: renamed from: l */
        private Executor f43627l;

        /* JADX INFO: renamed from: m */
        private VideoFrameMetadataListener f43628m;

        /* JADX INFO: renamed from: n */
        private Format f43629n;

        /* JADX INFO: renamed from: o */
        private Pair f43630o;

        /* JADX INFO: renamed from: p */
        private boolean f43631p;

        /* JADX INFO: renamed from: q */
        private boolean f43632q;

        /* JADX INFO: renamed from: r */
        private boolean f43633r;

        /* JADX INFO: renamed from: t */
        private VideoSize f43635t;

        /* JADX INFO: renamed from: u */
        private VideoSize f43636u;

        /* JADX INFO: renamed from: v */
        private boolean f43637v;

        /* JADX INFO: renamed from: w */
        private long f43638w;

        /* JADX INFO: renamed from: x */
        private boolean f43639x;

        /* JADX INFO: renamed from: y */
        private long f43640y;

        /* JADX INFO: renamed from: z */
        private float f43641z;

        /* JADX INFO: renamed from: d */
        private final LongArrayQueue f43619d = new LongArrayQueue();

        /* JADX INFO: renamed from: e */
        private final TimedValueQueue f43620e = new TimedValueQueue();

        /* JADX INFO: renamed from: f */
        private final TimedValueQueue f43621f = new TimedValueQueue();

        /* JADX INFO: renamed from: s */
        private long f43634s = C16907C.TIME_UNSET;

        /* JADX INFO: loaded from: classes12.dex */
        private static final class ScaleAndRotateAccessor {

            /* JADX INFO: renamed from: a */
            private static Constructor f43642a;

            /* JADX INFO: renamed from: b */
            private static Method f43643b;

            /* JADX INFO: renamed from: c */
            private static Method f43644c;

            /* JADX INFO: renamed from: a */
            public static Effect m36907a(float f3) {
                try {
                    m36908b();
                    Object objNewInstance = f43642a.newInstance(null);
                    f43643b.invoke(objNewInstance, Float.valueOf(f3));
                    return (Effect) Assertions.m32644e(f43644c.invoke(objNewInstance, null));
                } catch (Exception e3) {
                    throw new IllegalStateException(e3);
                }
            }

            /* JADX INFO: renamed from: b */
            private static void m36908b() throws ClassNotFoundException {
                if (f43642a == null || f43643b == null || f43644c == null) {
                    Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
                    f43642a = cls.getConstructor(null);
                    f43643b = cls.getMethod("setRotationDegrees", Float.TYPE);
                    f43644c = cls.getMethod("build", null);
                }
            }
        }

        public VideoSinkImpl(Context context, PreviewingVideoGraph.Factory factory, VideoSink.RenderControl renderControl, Format format) {
            int i3;
            this.f43616a = context;
            this.f43617b = renderControl;
            this.f43623h = Util.m32976a0(context);
            VideoSize videoSize = VideoSize.f39645g;
            this.f43635t = videoSize;
            this.f43636u = videoSize;
            this.f43641z = 1.0f;
            Handler handlerM33032v = Util.m33032v();
            this.f43622g = handlerM33032v;
            ColorInfo colorInfo = format.f38959z;
            ColorInfo colorInfo2 = (colorInfo == null || !ColorInfo.m31787i(colorInfo)) ? ColorInfo.f38842j : format.f38959z;
            ColorInfo colorInfoM31797a = colorInfo2.f38853d == 7 ? colorInfo2.m31792b().m31801e(6).m31797a() : colorInfo2;
            DebugViewProvider debugViewProvider = DebugViewProvider.f38864a;
            Objects.requireNonNull(handlerM33032v);
            PreviewingVideoGraph previewingVideoGraphMo32162a = factory.mo32162a(context, colorInfo2, colorInfoM31797a, debugViewProvider, this, new ExecutorC2760x0(handlerM33032v), ImmutableList.m80208z(), 0L);
            this.f43618c = previewingVideoGraphMo32162a.m32504a(previewingVideoGraphMo32162a.m32506c());
            Pair pair = this.f43630o;
            if (pair != null) {
                Size size = (Size) pair.second;
                previewingVideoGraphMo32162a.m32505b(new SurfaceInfo((Surface) pair.first, size.m32883b(), size.m32882a()));
            }
            this.f43624i = new ArrayList();
            this.f43625j = (Util.f39943a >= 21 || (i3 = format.f38955v) == 0) ? null : ScaleAndRotateAccessor.m36907a(i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public /* synthetic */ void m36890i(VideoSize videoSize) {
            ((VideoSink.Listener) Assertions.m32644e(this.f43626k)).mo37016b(this, videoSize);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public /* synthetic */ void m36891j() {
            ((VideoSink.Listener) Assertions.m32644e(this.f43626k)).mo37015a(this);
        }

        /* JADX INFO: renamed from: k */
        private void m36892k(long j3) {
            final VideoSize videoSize;
            if (this.f43615A || this.f43626k == null || (videoSize = (VideoSize) this.f43621f.m32900j(j3)) == null) {
                return;
            }
            if (!videoSize.equals(VideoSize.f39645g) && !videoSize.equals(this.f43636u)) {
                this.f43636u = videoSize;
                ((Executor) Assertions.m32644e(this.f43627l)).execute(new Runnable() { // from class: androidx.media3.exoplayer.video.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f43794b.m36890i(videoSize);
                    }
                });
            }
            this.f43615A = true;
        }

        /* JADX INFO: renamed from: l */
        private void m36893l() {
            if (this.f43629n == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Effect effect = this.f43625j;
            if (effect != null) {
                arrayList.add(effect);
            }
            arrayList.addAll(this.f43624i);
            Format format = (Format) Assertions.m32644e(this.f43629n);
            this.f43618c.m32503f(1, arrayList, new FrameInfo.Builder(format.f38952s, format.f38953t).m31921b(format.f38956w).m31920a());
        }

        /* JADX INFO: renamed from: m */
        private boolean m36894m(long j3) {
            Long l2 = (Long) this.f43620e.m32900j(j3);
            if (l2 == null || l2.longValue() == this.f43640y) {
                return false;
            }
            this.f43640y = l2.longValue();
            return true;
        }

        /* JADX INFO: renamed from: o */
        private void m36895o(long j3, boolean z2) {
            this.f43618c.m32500c(j3);
            this.f43619d.m32781f();
            if (j3 == -2) {
                this.f43617b.mo37010n();
            } else {
                this.f43617b.mo37008m();
                if (!this.f43637v) {
                    if (this.f43626k != null) {
                        ((Executor) Assertions.m32644e(this.f43627l)).execute(new Runnable() { // from class: androidx.media3.exoplayer.video.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.f43796b.m36891j();
                            }
                        });
                    }
                    this.f43637v = true;
                }
            }
            if (z2) {
                this.f43633r = true;
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: a */
        public Surface mo36896a() {
            return this.f43618c.m32498a();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: b */
        public long mo36897b(long j3, boolean z2) {
            Assertions.m32646g(this.f43623h != -1);
            if (this.f43618c.m32502e() >= this.f43623h || !this.f43618c.m32501d()) {
                return C16907C.TIME_UNSET;
            }
            long j4 = this.f43638w;
            long j5 = j3 + j4;
            if (this.f43639x) {
                this.f43620e.m32896a(j5, Long.valueOf(j4));
                this.f43639x = false;
            }
            if (z2) {
                this.f43631p = true;
                this.f43634s = j5;
            }
            return j5 * 1000;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: c */
        public void mo36898c(VideoSink.Listener listener, Executor executor) {
            if (Util.m32981c(this.f43626k, listener)) {
                Assertions.m32646g(Util.m32981c(this.f43627l, executor));
            } else {
                this.f43626k = listener;
                this.f43627l = executor;
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: d */
        public void mo36899d(int i3, Format format) {
            if (i3 != 1) {
                throw new UnsupportedOperationException("Unsupported input type " + i3);
            }
            this.f43629n = format;
            m36893l();
            if (this.f43631p) {
                this.f43631p = false;
                this.f43632q = false;
                this.f43633r = false;
            }
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        /* JADX INFO: renamed from: e */
        public boolean mo36900e() {
            return Util.m33037x0(this.f43616a);
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void flush() {
            this.f43618c.flush();
            this.f43619d.m32778b();
            this.f43620e.m32897c();
            this.f43622g.removeCallbacksAndMessages(null);
            this.f43637v = false;
            if (this.f43631p) {
                this.f43631p = false;
                this.f43632q = false;
                this.f43633r = false;
            }
        }

        /* JADX INFO: renamed from: h */
        public void m36901h() {
            this.f43618c.m32499b(null);
            this.f43630o = null;
            this.f43637v = false;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean isEnded() {
            return this.f43633r;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public boolean isReady() {
            return this.f43637v;
        }

        /* JADX INFO: renamed from: n */
        public void m36902n() {
            this.f43618c.release();
            this.f43622g.removeCallbacksAndMessages(null);
            this.f43620e.m32897c();
            this.f43619d.m32778b();
            this.f43637v = false;
        }

        /* JADX INFO: renamed from: p */
        public void m36903p(Surface surface, Size size) {
            Pair pair = this.f43630o;
            if (pair != null && ((Surface) pair.first).equals(surface) && ((Size) this.f43630o.second).equals(size)) {
                return;
            }
            Pair pair2 = this.f43630o;
            this.f43637v = pair2 == null || ((Surface) pair2.first).equals(surface);
            this.f43630o = Pair.create(surface, size);
            this.f43618c.m32499b(new SurfaceInfo(surface, size.m32883b(), size.m32882a()));
        }

        /* JADX INFO: renamed from: q */
        public void m36904q(long j3) {
            this.f43639x = this.f43638w != j3;
            this.f43638w = j3;
        }

        /* JADX INFO: renamed from: r */
        public void m36905r(List list) {
            this.f43624i.clear();
            this.f43624i.addAll(list);
            m36893l();
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void render(long j3, long j4) {
            while (!this.f43619d.m32780e()) {
                long jM32779d = this.f43619d.m32779d();
                if (m36894m(jM32779d)) {
                    this.f43637v = false;
                }
                long j5 = jM32779d - this.f43640y;
                boolean z2 = this.f43632q && this.f43619d.m32782g() == 1;
                long jMo37004h = this.f43617b.mo37004h(jM32779d, j3, j4, this.f43641z);
                if (jMo37004h == -3) {
                    return;
                }
                if (j5 == -2) {
                    m36895o(-2L, z2);
                } else {
                    this.f43617b.mo37012o(jM32779d);
                    VideoFrameMetadataListener videoFrameMetadataListener = this.f43628m;
                    if (videoFrameMetadataListener != null) {
                        videoFrameMetadataListener.mo33690d(j5, jMo37004h == -1 ? System.nanoTime() : jMo37004h, (Format) Assertions.m32644e(this.f43629n), null);
                    }
                    if (jMo37004h == -1) {
                        jMo37004h = -1;
                    }
                    m36895o(jMo37004h, z2);
                    m36892k(jM32779d);
                }
            }
        }

        /* JADX INFO: renamed from: s */
        public void m36906s(VideoFrameMetadataListener videoFrameMetadataListener) {
            this.f43628m = videoFrameMetadataListener;
        }

        @Override // androidx.media3.exoplayer.video.VideoSink
        public void setPlaybackSpeed(float f3) {
            Assertions.m32640a(((double) f3) >= 0.0d);
            this.f43641z = f3;
        }
    }

    CompositingVideoSinkProvider(Context context, PreviewingVideoGraph.Factory factory, VideoSink.RenderControl renderControl) {
        this.f43607a = context;
        this.f43608b = factory;
        this.f43609c = renderControl;
    }

    public CompositingVideoSinkProvider(Context context, VideoFrameProcessor.Factory factory, VideoSink.RenderControl renderControl) {
        this(context, new ReflectivePreviewingSingleInputVideoGraphFactory(factory), renderControl);
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    /* JADX INFO: renamed from: a */
    public void mo36881a(VideoFrameMetadataListener videoFrameMetadataListener) {
        this.f43612f = videoFrameMetadataListener;
        if (isInitialized()) {
            ((VideoSinkImpl) Assertions.m32648i(this.f43610d)).m36906s(videoFrameMetadataListener);
        }
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    /* JADX INFO: renamed from: b */
    public void mo36882b(Format format) throws VideoSink.VideoSinkException {
        Assertions.m32646g(!this.f43613g && this.f43610d == null);
        Assertions.m32648i(this.f43611e);
        try {
            VideoSinkImpl videoSinkImpl = new VideoSinkImpl(this.f43607a, this.f43608b, this.f43609c, format);
            this.f43610d = videoSinkImpl;
            VideoFrameMetadataListener videoFrameMetadataListener = this.f43612f;
            if (videoFrameMetadataListener != null) {
                videoSinkImpl.m36906s(videoFrameMetadataListener);
            }
            this.f43610d.m36905r((List) Assertions.m32644e(this.f43611e));
        } catch (VideoFrameProcessingException e3) {
            throw new VideoSink.VideoSinkException(e3, format);
        }
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    /* JADX INFO: renamed from: c */
    public void mo36883c(Surface surface, Size size) {
        ((VideoSinkImpl) Assertions.m32648i(this.f43610d)).m36903p(surface, size);
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    /* JADX INFO: renamed from: d */
    public VideoSink mo36884d() {
        return (VideoSink) Assertions.m32648i(this.f43610d);
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    /* JADX INFO: renamed from: e */
    public void mo36885e(List list) {
        this.f43611e = list;
        if (isInitialized()) {
            ((VideoSinkImpl) Assertions.m32648i(this.f43610d)).m36905r(list);
        }
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    /* JADX INFO: renamed from: f */
    public void mo36886f() {
        ((VideoSinkImpl) Assertions.m32648i(this.f43610d)).m36901h();
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    /* JADX INFO: renamed from: g */
    public void mo36887g(long j3) {
        ((VideoSinkImpl) Assertions.m32648i(this.f43610d)).m36904q(j3);
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    public boolean isInitialized() {
        return this.f43610d != null;
    }

    @Override // androidx.media3.exoplayer.video.VideoSinkProvider
    public void release() {
        if (this.f43613g) {
            return;
        }
        VideoSinkImpl videoSinkImpl = this.f43610d;
        if (videoSinkImpl != null) {
            videoSinkImpl.m36902n();
            this.f43610d = null;
        }
        this.f43613g = true;
    }
}
