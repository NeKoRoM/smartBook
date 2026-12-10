package com.google.android.exoplayer2.video;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.audio.ExecutorC2760x0;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.AbstractC10020r1;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecDecoderException;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.DebugViewProvider;
import com.google.android.exoplayer2.util.Effect;
import com.google.android.exoplayer2.util.FrameInfo;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.Size;
import com.google.android.exoplayer2.util.SurfaceInfo;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.VideoFrameProcessor;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.api.Service;
import com.google.common.collect.ImmutableList;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.C14170v8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import io.appmetrica.analytics.BuildConfig;
import io.appmetrica.analytics.impl.C24020c9;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public class MediaCodecVideoRenderer extends MediaCodecRenderer {

    /* JADX INFO: renamed from: q1 */
    private static final int[] f80734q1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: r1 */
    private static boolean f80735r1;

    /* JADX INFO: renamed from: s1 */
    private static boolean f80736s1;

    /* JADX INFO: renamed from: I0 */
    private final Context f80737I0;

    /* JADX INFO: renamed from: J0 */
    private final VideoFrameReleaseHelper f80738J0;

    /* JADX INFO: renamed from: K0 */
    private final VideoRendererEventListener.EventDispatcher f80739K0;

    /* JADX INFO: renamed from: L0 */
    private final VideoFrameProcessorManager f80740L0;

    /* JADX INFO: renamed from: M0 */
    private final long f80741M0;

    /* JADX INFO: renamed from: N0 */
    private final int f80742N0;

    /* JADX INFO: renamed from: O0 */
    private final boolean f80743O0;

    /* JADX INFO: renamed from: P0 */
    private CodecMaxValues f80744P0;

    /* JADX INFO: renamed from: Q0 */
    private boolean f80745Q0;

    /* JADX INFO: renamed from: R0 */
    private boolean f80746R0;

    /* JADX INFO: renamed from: S0 */
    private Surface f80747S0;

    /* JADX INFO: renamed from: T0 */
    private PlaceholderSurface f80748T0;

    /* JADX INFO: renamed from: U0 */
    private boolean f80749U0;

    /* JADX INFO: renamed from: V0 */
    private int f80750V0;

    /* JADX INFO: renamed from: W0 */
    private boolean f80751W0;

    /* JADX INFO: renamed from: X0 */
    private boolean f80752X0;

    /* JADX INFO: renamed from: Y0 */
    private boolean f80753Y0;

    /* JADX INFO: renamed from: Z0 */
    private long f80754Z0;

    /* JADX INFO: renamed from: a1 */
    private long f80755a1;

    /* JADX INFO: renamed from: b1 */
    private long f80756b1;

    /* JADX INFO: renamed from: c1 */
    private int f80757c1;

    /* JADX INFO: renamed from: d1 */
    private int f80758d1;

    /* JADX INFO: renamed from: e1 */
    private int f80759e1;

    /* JADX INFO: renamed from: f1 */
    private long f80760f1;

    /* JADX INFO: renamed from: g1 */
    private long f80761g1;

    /* JADX INFO: renamed from: h1 */
    private long f80762h1;

    /* JADX INFO: renamed from: i1 */
    private int f80763i1;

    /* JADX INFO: renamed from: j1 */
    private long f80764j1;

    /* JADX INFO: renamed from: k1 */
    private VideoSize f80765k1;

    /* JADX INFO: renamed from: l1 */
    private VideoSize f80766l1;

    /* JADX INFO: renamed from: m1 */
    private boolean f80767m1;

    /* JADX INFO: renamed from: n1 */
    private int f80768n1;

    /* JADX INFO: renamed from: o1 */
    OnFrameRenderedListenerV23 f80769o1;

    /* JADX INFO: renamed from: p1 */
    private VideoFrameMetadataListener f80770p1;

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    private static final class Api26 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m74217a(Context context) {
            DisplayManager displayManager = (DisplayManager) context.getSystemService(C14170v8.h.f104168d);
            Display display = displayManager != null ? displayManager.getDisplay(0) : null;
            if (display == null || !display.isHdr()) {
                return false;
            }
            for (int i3 : display.getHdrCapabilities().getSupportedHdrTypes()) {
                if (i3 == 1) {
                    return true;
                }
            }
            return false;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    protected static final class CodecMaxValues {

        /* JADX INFO: renamed from: a */
        public final int f80771a;

        /* JADX INFO: renamed from: b */
        public final int f80772b;

        /* JADX INFO: renamed from: c */
        public final int f80773c;

        public CodecMaxValues(int i3, int i4, int i5) {
            this.f80771a = i3;
            this.f80772b = i4;
            this.f80773c = i5;
        }
    }

    @RequiresApi
    private final class OnFrameRenderedListenerV23 implements MediaCodecAdapter.OnFrameRenderedListener, Handler.Callback {

        /* JADX INFO: renamed from: b */
        private final Handler f80774b;

        public OnFrameRenderedListenerV23(MediaCodecAdapter mediaCodecAdapter) {
            Handler handlerM74064x = Util.m74064x(this);
            this.f80774b = handlerM74064x;
            mediaCodecAdapter.mo70052m(this, handlerM74064x);
        }

        /* JADX INFO: renamed from: b */
        private void m74218b(long j3) {
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            if (this != mediaCodecVideoRenderer.f80769o1 || mediaCodecVideoRenderer.m70198Z() == null) {
                return;
            }
            if (j3 == Long.MAX_VALUE) {
                MediaCodecVideoRenderer.this.m74172P1();
                return;
            }
            try {
                MediaCodecVideoRenderer.this.m74203O1(j3);
            } catch (ExoPlaybackException e3) {
                MediaCodecVideoRenderer.this.m70193R0(e3);
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecAdapter.OnFrameRenderedListener
        /* JADX INFO: renamed from: a */
        public void mo70111a(MediaCodecAdapter mediaCodecAdapter, long j3, long j4) {
            if (Util.f80617a >= 30) {
                m74218b(j3);
            } else {
                this.f80774b.sendMessageAtFrontOfQueue(Message.obtain(this.f80774b, 0, (int) (j3 >> 32), (int) j3));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m74218b(Util.m74023e1(message.arg1, message.arg2));
            return true;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class VideoFrameProcessorManager {

        /* JADX INFO: renamed from: a */
        private final VideoFrameReleaseHelper f80776a;

        /* JADX INFO: renamed from: b */
        private final MediaCodecVideoRenderer f80777b;

        /* JADX INFO: renamed from: c */
        private final ArrayDeque f80778c;

        /* JADX INFO: renamed from: d */
        private final ArrayDeque f80779d;

        /* JADX INFO: renamed from: e */
        private Handler f80780e;

        /* JADX INFO: renamed from: f */
        private VideoFrameProcessor f80781f;

        /* JADX INFO: renamed from: g */
        private CopyOnWriteArrayList f80782g;

        /* JADX INFO: renamed from: h */
        private Format f80783h;

        /* JADX INFO: renamed from: i */
        private Pair f80784i;

        /* JADX INFO: renamed from: j */
        private Pair f80785j;

        /* JADX INFO: renamed from: k */
        private int f80786k;

        /* JADX INFO: renamed from: l */
        private boolean f80787l;

        /* JADX INFO: renamed from: m */
        private boolean f80788m;

        /* JADX INFO: renamed from: n */
        private boolean f80789n;

        /* JADX INFO: renamed from: o */
        private boolean f80790o;

        /* JADX INFO: renamed from: p */
        private long f80791p;

        /* JADX INFO: renamed from: q */
        private VideoSize f80792q;

        /* JADX INFO: renamed from: r */
        private long f80793r;

        /* JADX INFO: renamed from: s */
        private long f80794s;

        /* JADX INFO: loaded from: classes12.dex */
        private static final class VideoFrameProcessorAccessor {

            /* JADX INFO: renamed from: a */
            private static Constructor f80797a;

            /* JADX INFO: renamed from: b */
            private static Method f80798b;

            /* JADX INFO: renamed from: c */
            private static Method f80799c;

            /* JADX INFO: renamed from: d */
            private static Constructor f80800d;

            /* JADX INFO: renamed from: e */
            private static Method f80801e;

            /* JADX INFO: renamed from: a */
            public static Effect m74236a(float f3) throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
                m74238c();
                Object objNewInstance = f80797a.newInstance(null);
                f80798b.invoke(objNewInstance, Float.valueOf(f3));
                return (Effect) Assertions.m73586e(f80799c.invoke(objNewInstance, null));
            }

            /* JADX INFO: renamed from: b */
            public static VideoFrameProcessor.Factory m74237b() throws IllegalAccessException, InstantiationException, ClassNotFoundException, InvocationTargetException {
                m74238c();
                return (VideoFrameProcessor.Factory) Assertions.m73586e(f80801e.invoke(f80800d.newInstance(null), null));
            }

            /* JADX INFO: renamed from: c */
            private static void m74238c() throws ClassNotFoundException {
                if (f80797a == null || f80798b == null || f80799c == null) {
                    Class<?> cls = Class.forName("com.google.android.exoplayer2.effect.ScaleAndRotateTransformation$Builder");
                    f80797a = cls.getConstructor(null);
                    f80798b = cls.getMethod("setRotationDegrees", Float.TYPE);
                    f80799c = cls.getMethod("build", null);
                }
                if (f80800d == null || f80801e == null) {
                    Class<?> cls2 = Class.forName("com.google.android.exoplayer2.effect.DefaultVideoFrameProcessor$Factory$Builder");
                    f80800d = cls2.getConstructor(null);
                    f80801e = cls2.getMethod("build", null);
                }
            }
        }

        /* JADX INFO: renamed from: k */
        private void m74219k(long j3, boolean z2) {
            Assertions.m73590i(this.f80781f);
            this.f80781f.m74073c(j3);
            this.f80778c.remove();
            this.f80777b.f80761g1 = SystemClock.elapsedRealtime() * 1000;
            if (j3 != -2) {
                this.f80777b.m74202I1();
            }
            if (z2) {
                this.f80790o = true;
            }
        }

        /* JADX INFO: renamed from: a */
        public MediaFormat m74220a(MediaFormat mediaFormat) {
            if (Util.f80617a >= 29 && this.f80777b.f80737I0.getApplicationContext().getApplicationInfo().targetSdkVersion >= 29) {
                mediaFormat.setInteger("allow-frame-drop", 0);
            }
            return mediaFormat;
        }

        /* JADX INFO: renamed from: b */
        public void m74221b() {
            ((VideoFrameProcessor) Assertions.m73586e(this.f80781f)).m74076f(null);
            this.f80785j = null;
        }

        /* JADX INFO: renamed from: c */
        public void m74222c() {
            Assertions.m73590i(this.f80781f);
            this.f80781f.flush();
            this.f80778c.clear();
            this.f80780e.removeCallbacksAndMessages(null);
            if (this.f80788m) {
                this.f80788m = false;
                this.f80789n = false;
                this.f80790o = false;
            }
        }

        /* JADX INFO: renamed from: d */
        public long m74223d(long j3, long j4) {
            Assertions.m73588g(this.f80794s != C16907C.TIME_UNSET);
            return (j3 + j4) - this.f80794s;
        }

        /* JADX INFO: renamed from: e */
        public Surface m74224e() {
            return ((VideoFrameProcessor) Assertions.m73586e(this.f80781f)).m74071a();
        }

        /* JADX INFO: renamed from: f */
        public boolean m74225f() {
            return this.f80781f != null;
        }

        /* JADX INFO: renamed from: g */
        public boolean m74226g() {
            Pair pair = this.f80785j;
            return pair == null || !((Size) pair.second).equals(Size.f80586c);
        }

        /* JADX INFO: renamed from: h */
        public boolean m74227h(final Format format, long j3) throws ExoPlaybackException {
            int i3;
            Assertions.m73588g(!m74225f());
            if (!this.f80787l) {
                return false;
            }
            if (this.f80782g == null) {
                this.f80787l = false;
                return false;
            }
            this.f80780e = Util.m74062w();
            Pair pairM74215w1 = this.f80777b.m74215w1(format.f73609z);
            try {
                if (!MediaCodecVideoRenderer.m74195r1() && (i3 = format.f73605v) != 0) {
                    this.f80782g.add(0, VideoFrameProcessorAccessor.m74236a(i3));
                }
                VideoFrameProcessor.Factory factoryM74237b = VideoFrameProcessorAccessor.m74237b();
                Context context = this.f80777b.f80737I0;
                List list = (List) Assertions.m73586e(this.f80782g);
                DebugViewProvider debugViewProvider = DebugViewProvider.f80444a;
                ColorInfo colorInfo = (ColorInfo) pairM74215w1.first;
                ColorInfo colorInfo2 = (ColorInfo) pairM74215w1.second;
                Handler handler = this.f80780e;
                Objects.requireNonNull(handler);
                VideoFrameProcessor videoFrameProcessorM74078a = factoryM74237b.m74078a(context, list, debugViewProvider, colorInfo, colorInfo2, false, new ExecutorC2760x0(handler), new VideoFrameProcessor.Listener() { // from class: com.google.android.exoplayer2.video.MediaCodecVideoRenderer.VideoFrameProcessorManager.1
                });
                this.f80781f = videoFrameProcessorM74078a;
                videoFrameProcessorM74078a.m74072b(1);
                this.f80794s = j3;
                Pair pair = this.f80785j;
                if (pair != null) {
                    Size size = (Size) pair.second;
                    this.f80781f.m74076f(new SurfaceInfo((Surface) pair.first, size.m73900b(), size.m73899a()));
                }
                m74233o(format);
                return true;
            } catch (Exception e3) {
                throw this.f80777b.m67211h(e3, format, GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED);
            }
        }

        /* JADX INFO: renamed from: i */
        public boolean m74228i(Format format, long j3, boolean z2) {
            Assertions.m73590i(this.f80781f);
            Assertions.m73588g(this.f80786k != -1);
            if (this.f80781f.m74075e() >= this.f80786k) {
                return false;
            }
            this.f80781f.m74074d();
            Pair pair = this.f80784i;
            if (pair == null) {
                this.f80784i = Pair.create(Long.valueOf(j3), format);
            } else if (!Util.m74015c(format, pair.second)) {
                this.f80779d.add(Pair.create(Long.valueOf(j3), format));
            }
            if (z2) {
                this.f80788m = true;
                this.f80791p = j3;
            }
            return true;
        }

        /* JADX INFO: renamed from: j */
        public void m74229j(String str) {
            this.f80786k = Util.m73999V(this.f80777b.f80737I0, str, false);
        }

        /* JADX INFO: renamed from: l */
        public void m74230l(long j3, long j4) {
            Assertions.m73590i(this.f80781f);
            while (!this.f80778c.isEmpty()) {
                boolean z2 = false;
                boolean z3 = this.f80777b.getState() == 2;
                long jLongValue = ((Long) Assertions.m73586e((Long) this.f80778c.peek())).longValue();
                long j5 = jLongValue + this.f80794s;
                long jM74192o1 = this.f80777b.m74192o1(j3, j4, SystemClock.elapsedRealtime() * 1000, j5, z3);
                if (this.f80789n && this.f80778c.size() == 1) {
                    z2 = true;
                }
                if (this.f80777b.m74178a2(j3, jM74192o1)) {
                    m74219k(-1L, z2);
                    return;
                }
                if (!z3 || j3 == this.f80777b.f80754Z0 || jM74192o1 > 50000) {
                    return;
                }
                this.f80776a.m74258g(j5);
                long jM74256b = this.f80776a.m74256b(System.nanoTime() + (jM74192o1 * 1000));
                if (this.f80777b.m74208Z1((jM74256b - System.nanoTime()) / 1000, j4, z2)) {
                    m74219k(-2L, z2);
                } else {
                    if (!this.f80779d.isEmpty() && j5 > ((Long) ((Pair) this.f80779d.peek()).first).longValue()) {
                        this.f80784i = (Pair) this.f80779d.remove();
                    }
                    this.f80777b.m74171N1(jLongValue, jM74256b, (Format) this.f80784i.second);
                    if (this.f80793r >= j5) {
                        this.f80793r = C16907C.TIME_UNSET;
                        this.f80777b.m74168K1(this.f80792q);
                    }
                    m74219k(jM74256b, z2);
                }
            }
        }

        /* JADX INFO: renamed from: m */
        public boolean m74231m() {
            return this.f80790o;
        }

        /* JADX INFO: renamed from: n */
        public void m74232n() {
            ((VideoFrameProcessor) Assertions.m73586e(this.f80781f)).release();
            this.f80781f = null;
            Handler handler = this.f80780e;
            if (handler != null) {
                handler.removeCallbacksAndMessages(null);
            }
            CopyOnWriteArrayList copyOnWriteArrayList = this.f80782g;
            if (copyOnWriteArrayList != null) {
                copyOnWriteArrayList.clear();
            }
            this.f80778c.clear();
            this.f80787l = true;
        }

        /* JADX INFO: renamed from: o */
        public void m74233o(Format format) {
            ((VideoFrameProcessor) Assertions.m73586e(this.f80781f)).m74077g(new FrameInfo.Builder(format.f73602s, format.f73603t).m73685b(format.f73606w).m73684a());
            this.f80783h = format;
            if (this.f80788m) {
                this.f80788m = false;
                this.f80789n = false;
                this.f80790o = false;
            }
        }

        /* JADX INFO: renamed from: p */
        public void m74234p(Surface surface, Size size) {
            Pair pair = this.f80785j;
            if (pair != null && ((Surface) pair.first).equals(surface) && ((Size) this.f80785j.second).equals(size)) {
                return;
            }
            this.f80785j = Pair.create(surface, size);
            if (m74225f()) {
                ((VideoFrameProcessor) Assertions.m73586e(this.f80781f)).m74076f(new SurfaceInfo(surface, size.m73900b(), size.m73899a()));
            }
        }

        /* JADX INFO: renamed from: q */
        public void m74235q(List list) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.f80782g;
            if (copyOnWriteArrayList == null) {
                this.f80782g = new CopyOnWriteArrayList(list);
            } else {
                copyOnWriteArrayList.clear();
                this.f80782g.addAll(list);
            }
        }
    }

    /* JADX INFO: renamed from: A1 */
    private static List m74161A1(Context context, MediaCodecSelector mediaCodecSelector, Format format, boolean z2, boolean z3) {
        String str = format.f73597n;
        if (str == null) {
            return ImmutableList.m80208z();
        }
        if (Util.f80617a >= 26 && "video/dolby-vision".equals(str) && !Api26.m74217a(context)) {
            List listM70248n = MediaCodecUtil.m70248n(mediaCodecSelector, format, z2, z3);
            if (!listM70248n.isEmpty()) {
                return listM70248n;
            }
        }
        return MediaCodecUtil.m70256v(mediaCodecSelector, format, z2, z3);
    }

    /* JADX INFO: renamed from: B1 */
    protected static int m74162B1(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.f73598o == -1) {
            return m74198x1(mediaCodecInfo, format);
        }
        int size = format.f73599p.size();
        int length = 0;
        for (int i3 = 0; i3 < size; i3++) {
            length += ((byte[]) format.f73599p.get(i3)).length;
        }
        return format.f73598o + length;
    }

    /* JADX INFO: renamed from: C1 */
    private static int m74163C1(int i3, int i4) {
        return (i3 * 3) / (i4 * 2);
    }

    /* JADX INFO: renamed from: E1 */
    private static boolean m74164E1(long j3) {
        return j3 < -30000;
    }

    /* JADX INFO: renamed from: F1 */
    private static boolean m74165F1(long j3) {
        return j3 < -500000;
    }

    /* JADX INFO: renamed from: H1 */
    private void m74166H1() {
        if (this.f80757c1 > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.f80739K0.m74302n(this.f80757c1, jElapsedRealtime - this.f80756b1);
            this.f80757c1 = 0;
            this.f80756b1 = jElapsedRealtime;
        }
    }

    /* JADX INFO: renamed from: J1 */
    private void m74167J1() {
        int i3 = this.f80763i1;
        if (i3 != 0) {
            this.f80739K0.m74296B(this.f80762h1, i3);
            this.f80762h1 = 0L;
            this.f80763i1 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K1 */
    public void m74168K1(VideoSize videoSize) {
        if (videoSize.equals(VideoSize.f80856g) || videoSize.equals(this.f80766l1)) {
            return;
        }
        this.f80766l1 = videoSize;
        this.f80739K0.m74298D(videoSize);
    }

    /* JADX INFO: renamed from: L1 */
    private void m74169L1() {
        if (this.f80749U0) {
            this.f80739K0.m74295A(this.f80747S0);
        }
    }

    /* JADX INFO: renamed from: M1 */
    private void m74170M1() {
        VideoSize videoSize = this.f80766l1;
        if (videoSize != null) {
            this.f80739K0.m74298D(videoSize);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N1 */
    public void m74171N1(long j3, long j4, Format format) {
        VideoFrameMetadataListener videoFrameMetadataListener = this.f80770p1;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.mo67431d(j3, j4, format, m70202d0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P1 */
    public void m74172P1() {
        m70192Q0();
    }

    /* JADX INFO: renamed from: Q1 */
    private void m74173Q1() {
        Surface surface = this.f80747S0;
        PlaceholderSurface placeholderSurface = this.f80748T0;
        if (surface == placeholderSurface) {
            this.f80747S0 = null;
        }
        placeholderSurface.release();
        this.f80748T0 = null;
    }

    /* JADX INFO: renamed from: S1 */
    private void m74174S1(MediaCodecAdapter mediaCodecAdapter, Format format, int i3, long j3, boolean z2) {
        long jM74223d = this.f80740L0.m74225f() ? this.f80740L0.m74223d(j3, m70203g0()) * 1000 : System.nanoTime();
        if (z2) {
            m74171N1(j3, jM74223d, format);
        }
        if (Util.f80617a >= 21) {
            m74205T1(mediaCodecAdapter, i3, j3, jM74223d);
        } else {
            m74204R1(mediaCodecAdapter, i3, j3);
        }
    }

    /* JADX INFO: renamed from: U1 */
    private static void m74175U1(MediaCodecAdapter mediaCodecAdapter, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodecAdapter.mo70041b(bundle);
    }

    /* JADX INFO: renamed from: V1 */
    private void m74176V1() {
        this.f80755a1 = this.f80741M0 > 0 ? SystemClock.elapsedRealtime() + this.f80741M0 : C16907C.TIME_UNSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.android.exoplayer2.video.VideoFrameReleaseHelper] */
    /* JADX WARN: Type inference failed for: r0v8, types: [com.google.android.exoplayer2.video.MediaCodecVideoRenderer$VideoFrameProcessorManager] */
    /* JADX WARN: Type inference failed for: r4v0, types: [com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.video.MediaCodecVideoRenderer] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.google.android.exoplayer2.video.PlaceholderSurface] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: W1 */
    private void m74177W1(Object obj) throws ExoPlaybackException {
        ?? M74241c = obj instanceof Surface ? (Surface) obj : 0;
        if (M74241c == 0) {
            PlaceholderSurface placeholderSurface = this.f80748T0;
            if (placeholderSurface != null) {
                M74241c = placeholderSurface;
            } else {
                MediaCodecInfo mediaCodecInfoM70199a0 = m70199a0();
                if (mediaCodecInfoM70199a0 != null && m74180c2(mediaCodecInfoM70199a0)) {
                    M74241c = PlaceholderSurface.m74241c(this.f80737I0, mediaCodecInfoM70199a0.f76440g);
                    this.f80748T0 = M74241c;
                }
            }
        }
        if (this.f80747S0 == M74241c) {
            if (M74241c == 0 || M74241c == this.f80748T0) {
                return;
            }
            m74170M1();
            m74169L1();
            return;
        }
        this.f80747S0 = M74241c;
        this.f80738J0.m74263l(M74241c);
        this.f80749U0 = false;
        int state = getState();
        MediaCodecAdapter mediaCodecAdapterM70198Z = m70198Z();
        if (mediaCodecAdapterM70198Z != null && !this.f80740L0.m74225f()) {
            if (Util.f80617a < 23 || M74241c == 0 || this.f80745Q0) {
                m70188I0();
                m70207r0();
            } else {
                m74206X1(mediaCodecAdapterM70198Z, M74241c);
            }
        }
        if (M74241c == 0 || M74241c == this.f80748T0) {
            m74194q1();
            m74193p1();
            if (this.f80740L0.m74225f()) {
                this.f80740L0.m74221b();
                return;
            }
            return;
        }
        m74170M1();
        m74193p1();
        if (state == 2) {
            m74176V1();
        }
        if (this.f80740L0.m74225f()) {
            this.f80740L0.m74234p(M74241c, Size.f80586c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a2 */
    public boolean m74178a2(long j3, long j4) {
        boolean z2 = getState() == 2;
        boolean z3 = this.f80753Y0 ? !this.f80751W0 : z2 || this.f80752X0;
        long jElapsedRealtime = (SystemClock.elapsedRealtime() * 1000) - this.f80761g1;
        if (this.f80755a1 != C16907C.TIME_UNSET || j3 < m70203g0()) {
            return false;
        }
        return z3 || (z2 && m74209b2(j4, jElapsedRealtime));
    }

    /* JADX INFO: renamed from: c2 */
    private boolean m74180c2(MediaCodecInfo mediaCodecInfo) {
        return Util.f80617a >= 23 && !this.f80767m1 && !m74213s1(mediaCodecInfo.f76434a) && (!mediaCodecInfo.f76440g || PlaceholderSurface.m74240b(this.f80737I0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o1 */
    public long m74192o1(long j3, long j4, long j5, long j6, boolean z2) {
        long jM70204h0 = (long) ((j6 - j3) / ((double) m70204h0()));
        return z2 ? jM70204h0 - (j5 - j4) : jM70204h0;
    }

    /* JADX INFO: renamed from: p1 */
    private void m74193p1() {
        MediaCodecAdapter mediaCodecAdapterM70198Z;
        this.f80751W0 = false;
        if (Util.f80617a < 23 || !this.f80767m1 || (mediaCodecAdapterM70198Z = m70198Z()) == null) {
            return;
        }
        this.f80769o1 = new OnFrameRenderedListenerV23(mediaCodecAdapterM70198Z);
    }

    /* JADX INFO: renamed from: q1 */
    private void m74194q1() {
        this.f80766l1 = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r1 */
    public static boolean m74195r1() {
        return Util.f80617a >= 21;
    }

    /* JADX INFO: renamed from: t1 */
    private static void m74196t1(MediaFormat mediaFormat, int i3) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    /* JADX WARN: Code duplicated, block: B:89:0x0111  */
    /* JADX INFO: renamed from: v1 */
    private static boolean m74197v1() {
        byte b3 = Ascii.SUB;
        int i3 = Util.f80617a;
        if (i3 <= 28) {
            String str = Util.f80618b;
            str.hashCode();
            switch (str) {
                case "dangal":
                case "dangalFHD":
                case "dangalUHD":
                case "oneday":
                case "aquaman":
                case "magnolia":
                case "once":
                case "machuca":
                    return true;
            }
        }
        if (i3 <= 27 && "HWEML".equals(Util.f80618b)) {
            return true;
        }
        String str2 = Util.f80620d;
        str2.hashCode();
        switch (str2) {
            case "AFTJMST12":
            case "AFTKMST12":
            case "AFTA":
            case "AFTN":
            case "AFTR":
            case "AFTEU011":
            case "AFTEU014":
            case "AFTSO001":
            case "AFTEUFF014":
                return true;
            default:
                if (i3 <= 26) {
                    String str3 = Util.f80618b;
                    str3.hashCode();
                    switch (str3.hashCode()) {
                        case -2144781245:
                            if (!str3.equals("GIONEE_SWW1609")) {
                                b3 = -1;
                            } else {
                                b3 = 0;
                            }
                            break;
                        case -2144781185:
                            if (!str3.equals("GIONEE_SWW1627")) {
                                b3 = -1;
                            } else {
                                b3 = 1;
                            }
                            break;
                        case -2144781160:
                            if (!str3.equals("GIONEE_SWW1631")) {
                                b3 = -1;
                            } else {
                                b3 = 2;
                            }
                            break;
                        case -2097309513:
                            if (!str3.equals("K50a40")) {
                                b3 = -1;
                            } else {
                                b3 = 3;
                            }
                            break;
                        case -2022874474:
                            if (!str3.equals("CP8676_I02")) {
                                b3 = -1;
                            } else {
                                b3 = 4;
                            }
                            break;
                        case -1978993182:
                            if (!str3.equals("NX541J")) {
                                b3 = -1;
                            } else {
                                b3 = 5;
                            }
                            break;
                        case -1978990237:
                            if (!str3.equals("NX573J")) {
                                b3 = -1;
                            } else {
                                b3 = 6;
                            }
                            break;
                        case -1936688988:
                            if (!str3.equals("PGN528")) {
                                b3 = -1;
                            } else {
                                b3 = 7;
                            }
                            break;
                        case -1936688066:
                            if (!str3.equals("PGN610")) {
                                b3 = -1;
                            } else {
                                b3 = 8;
                            }
                            break;
                        case -1936688065:
                            if (!str3.equals("PGN611")) {
                                b3 = -1;
                            } else {
                                b3 = 9;
                            }
                            break;
                        case -1931988508:
                            if (!str3.equals("AquaPowerM")) {
                                b3 = -1;
                            } else {
                                b3 = 10;
                            }
                            break;
                        case -1885099851:
                            if (!str3.equals("RAIJIN")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52493VT;
                            }
                            break;
                        case -1696512866:
                            if (!str3.equals("XT1663")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52482FF;
                            }
                            break;
                        case -1680025915:
                            if (!str3.equals("ComioS1")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52480CR;
                            }
                            break;
                        case -1615810839:
                            if (!str3.equals("Phantom6")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52490SO;
                            }
                            break;
                        case -1600724499:
                            if (!str3.equals("pacificrim")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52489SI;
                            }
                            break;
                        case -1554255044:
                            if (!str3.equals("vernee_M5")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.DLE;
                            }
                            break;
                        case -1481772737:
                            if (!str3.equals("panell_dl")) {
                                b3 = -1;
                            } else {
                                b3 = 17;
                            }
                            break;
                        case -1481772730:
                            if (!str3.equals("panell_ds")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.DC2;
                            }
                            break;
                        case -1481772729:
                            if (!str3.equals("panell_dt")) {
                                b3 = -1;
                            } else {
                                b3 = 19;
                            }
                            break;
                        case -1320080169:
                            if (!str3.equals("GiONEE_GBL7319")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.DC4;
                            }
                            break;
                        case -1217592143:
                            if (!str3.equals("BRAVIA_ATV2")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.NAK;
                            }
                            break;
                        case -1180384755:
                            if (!str3.equals("iris60")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.SYN;
                            }
                            break;
                        case -1139198265:
                            if (!str3.equals("Slate_Pro")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.ETB;
                            }
                            break;
                        case -1052835013:
                            if (!str3.equals("namath")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.CAN;
                            }
                            break;
                        case -993250464:
                            if (!str3.equals("A10-70F")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52481EM;
                            }
                            break;
                        case -993250458:
                            if (!str3.equals("A10-70L")) {
                                b3 = -1;
                            }
                            break;
                        case -965403638:
                            if (!str3.equals("s905x018")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.ESC;
                            }
                            break;
                        case -958336948:
                            if (!str3.equals("ELUGA_Ray_X")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52483FS;
                            }
                            break;
                        case -879245230:
                            if (!str3.equals("tcl_eu")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52484GS;
                            }
                            break;
                        case -842500323:
                            if (!str3.equals("nicklaus_f")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52488RS;
                            }
                            break;
                        case -821392978:
                            if (!str3.equals("A7000-a")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.f52492US;
                            }
                            break;
                        case -797483286:
                            if (!str3.equals("SVP-DTV15")) {
                                b3 = -1;
                            } else {
                                b3 = 32;
                            }
                            break;
                        case -794946968:
                            if (!str3.equals("watson")) {
                                b3 = -1;
                            } else {
                                b3 = 33;
                            }
                            break;
                        case -788334647:
                            if (!str3.equals("whyred")) {
                                b3 = -1;
                            } else {
                                b3 = 34;
                            }
                            break;
                        case -782144577:
                            if (!str3.equals("OnePlus5T")) {
                                b3 = -1;
                            } else {
                                b3 = 35;
                            }
                            break;
                        case -575125681:
                            if (!str3.equals("GiONEE_CBL7513")) {
                                b3 = -1;
                            } else {
                                b3 = 36;
                            }
                            break;
                        case -521118391:
                            if (!str3.equals("GIONEE_GBL7360")) {
                                b3 = -1;
                            } else {
                                b3 = 37;
                            }
                            break;
                        case -430914369:
                            if (!str3.equals("Pixi4-7_3G")) {
                                b3 = -1;
                            } else {
                                b3 = 38;
                            }
                            break;
                        case -290434366:
                            if (!str3.equals("taido_row")) {
                                b3 = -1;
                            } else {
                                b3 = 39;
                            }
                            break;
                        case -282781963:
                            if (!str3.equals("BLACK-1X")) {
                                b3 = -1;
                            } else {
                                b3 = 40;
                            }
                            break;
                        case -277133239:
                            if (!str3.equals("Z12_PRO")) {
                                b3 = -1;
                            } else {
                                b3 = 41;
                            }
                            break;
                        case -173639913:
                            if (!str3.equals("ELUGA_A3_Pro")) {
                                b3 = -1;
                            } else {
                                b3 = 42;
                            }
                            break;
                        case -56598463:
                            if (!str3.equals("woods_fn")) {
                                b3 = -1;
                            } else {
                                b3 = 43;
                            }
                            break;
                        case 2126:
                            if (!str3.equals("C1")) {
                                b3 = -1;
                            } else {
                                b3 = 44;
                            }
                            break;
                        case 2564:
                            if (!str3.equals("Q5")) {
                                b3 = -1;
                            } else {
                                b3 = 45;
                            }
                            break;
                        case 2715:
                            if (!str3.equals("V1")) {
                                b3 = -1;
                            } else {
                                b3 = 46;
                            }
                            break;
                        case 2719:
                            if (!str3.equals("V5")) {
                                b3 = -1;
                            } else {
                                b3 = 47;
                            }
                            break;
                        case 3091:
                            if (!str3.equals("b5")) {
                                b3 = -1;
                            } else {
                                b3 = 48;
                            }
                            break;
                        case 3483:
                            if (!str3.equals("mh")) {
                                b3 = -1;
                            } else {
                                b3 = 49;
                            }
                            break;
                        case 73405:
                            if (!str3.equals("JGZ")) {
                                b3 = -1;
                            } else {
                                b3 = 50;
                            }
                            break;
                        case 75537:
                            if (!str3.equals("M04")) {
                                b3 = -1;
                            } else {
                                b3 = 51;
                            }
                            break;
                        case 75739:
                            if (!str3.equals("M5c")) {
                                b3 = -1;
                            } else {
                                b3 = 52;
                            }
                            break;
                        case 76779:
                            if (!str3.equals("MX6")) {
                                b3 = -1;
                            } else {
                                b3 = 53;
                            }
                            break;
                        case 78669:
                            if (!str3.equals("P85")) {
                                b3 = -1;
                            } else {
                                b3 = 54;
                            }
                            break;
                        case 79305:
                            if (!str3.equals("PLE")) {
                                b3 = -1;
                            } else {
                                b3 = 55;
                            }
                            break;
                        case 80618:
                            if (!str3.equals("QX1")) {
                                b3 = -1;
                            } else {
                                b3 = 56;
                            }
                            break;
                        case 88274:
                            if (!str3.equals("Z80")) {
                                b3 = -1;
                            } else {
                                b3 = 57;
                            }
                            break;
                        case 98846:
                            if (!str3.equals("cv1")) {
                                b3 = -1;
                            } else {
                                b3 = 58;
                            }
                            break;
                        case 98848:
                            if (!str3.equals("cv3")) {
                                b3 = -1;
                            } else {
                                b3 = 59;
                            }
                            break;
                        case 99329:
                            if (!str3.equals("deb")) {
                                b3 = -1;
                            } else {
                                b3 = 60;
                            }
                            break;
                        case 101481:
                            if (!str3.equals("flo")) {
                                b3 = -1;
                            } else {
                                b3 = 61;
                            }
                            break;
                        case 1513190:
                            if (!str3.equals("1601")) {
                                b3 = -1;
                            } else {
                                b3 = 62;
                            }
                            break;
                        case 1514184:
                            if (!str3.equals("1713")) {
                                b3 = -1;
                            } else {
                                b3 = Utf8.REPLACEMENT_BYTE;
                            }
                            break;
                        case 1514185:
                            if (!str3.equals("1714")) {
                                b3 = -1;
                            } else {
                                b3 = 64;
                            }
                            break;
                        case 2133089:
                            if (!str3.equals("F01H")) {
                                b3 = -1;
                            } else {
                                b3 = 65;
                            }
                            break;
                        case 2133091:
                            if (!str3.equals("F01J")) {
                                b3 = -1;
                            } else {
                                b3 = 66;
                            }
                            break;
                        case 2133120:
                            if (!str3.equals("F02H")) {
                                b3 = -1;
                            } else {
                                b3 = 67;
                            }
                            break;
                        case 2133151:
                            if (!str3.equals("F03H")) {
                                b3 = -1;
                            } else {
                                b3 = 68;
                            }
                            break;
                        case 2133182:
                            if (!str3.equals("F04H")) {
                                b3 = -1;
                            } else {
                                b3 = 69;
                            }
                            break;
                        case 2133184:
                            if (!str3.equals("F04J")) {
                                b3 = -1;
                            } else {
                                b3 = 70;
                            }
                            break;
                        case 2436959:
                            if (!str3.equals("P681")) {
                                b3 = -1;
                            } else {
                                b3 = 71;
                            }
                            break;
                        case 2463773:
                            if (!str3.equals("Q350")) {
                                b3 = -1;
                            } else {
                                b3 = 72;
                            }
                            break;
                        case 2464648:
                            if (!str3.equals("Q427")) {
                                b3 = -1;
                            } else {
                                b3 = 73;
                            }
                            break;
                        case 2689555:
                            if (!str3.equals("XE2X")) {
                                b3 = -1;
                            } else {
                                b3 = 74;
                            }
                            break;
                        case 3154429:
                            if (!str3.equals("fugu")) {
                                b3 = -1;
                            } else {
                                b3 = 75;
                            }
                            break;
                        case 3284551:
                            if (!str3.equals("kate")) {
                                b3 = -1;
                            } else {
                                b3 = 76;
                            }
                            break;
                        case 3351335:
                            if (!str3.equals("mido")) {
                                b3 = -1;
                            } else {
                                b3 = 77;
                            }
                            break;
                        case 3386211:
                            if (!str3.equals("p212")) {
                                b3 = -1;
                            } else {
                                b3 = 78;
                            }
                            break;
                        case 41325051:
                            if (!str3.equals("MEIZU_M5")) {
                                b3 = -1;
                            } else {
                                b3 = 79;
                            }
                            break;
                        case 51349633:
                            if (!str3.equals("601LV")) {
                                b3 = -1;
                            } else {
                                b3 = 80;
                            }
                            break;
                        case 51350594:
                            if (!str3.equals("602LV")) {
                                b3 = -1;
                            } else {
                                b3 = 81;
                            }
                            break;
                        case 55178625:
                            if (!str3.equals("Aura_Note_2")) {
                                b3 = -1;
                            } else {
                                b3 = 82;
                            }
                            break;
                        case 61542055:
                            if (!str3.equals("A1601")) {
                                b3 = -1;
                            } else {
                                b3 = 83;
                            }
                            break;
                        case 65355429:
                            if (!str3.equals("E5643")) {
                                b3 = -1;
                            } else {
                                b3 = 84;
                            }
                            break;
                        case 66214468:
                            if (!str3.equals("F3111")) {
                                b3 = -1;
                            } else {
                                b3 = 85;
                            }
                            break;
                        case 66214470:
                            if (!str3.equals("F3113")) {
                                b3 = -1;
                            } else {
                                b3 = 86;
                            }
                            break;
                        case 66214473:
                            if (!str3.equals("F3116")) {
                                b3 = -1;
                            } else {
                                b3 = 87;
                            }
                            break;
                        case 66215429:
                            if (!str3.equals("F3211")) {
                                b3 = -1;
                            } else {
                                b3 = 88;
                            }
                            break;
                        case 66215431:
                            if (!str3.equals("F3213")) {
                                b3 = -1;
                            } else {
                                b3 = 89;
                            }
                            break;
                        case 66215433:
                            if (!str3.equals("F3215")) {
                                b3 = -1;
                            } else {
                                b3 = 90;
                            }
                            break;
                        case 66216390:
                            if (!str3.equals("F3311")) {
                                b3 = -1;
                            } else {
                                b3 = 91;
                            }
                            break;
                        case 76402249:
                            if (!str3.equals("PRO7S")) {
                                b3 = -1;
                            } else {
                                b3 = 92;
                            }
                            break;
                        case 76404105:
                            if (!str3.equals("Q4260")) {
                                b3 = -1;
                            } else {
                                b3 = 93;
                            }
                            break;
                        case 76404911:
                            if (!str3.equals("Q4310")) {
                                b3 = -1;
                            } else {
                                b3 = 94;
                            }
                            break;
                        case 80963634:
                            if (!str3.equals("V23GB")) {
                                b3 = -1;
                            } else {
                                b3 = 95;
                            }
                            break;
                        case 82882791:
                            if (!str3.equals("X3_HK")) {
                                b3 = -1;
                            } else {
                                b3 = 96;
                            }
                            break;
                        case 98715550:
                            if (!str3.equals("i9031")) {
                                b3 = -1;
                            } else {
                                b3 = 97;
                            }
                            break;
                        case 101370885:
                            if (!str3.equals("l5460")) {
                                b3 = -1;
                            } else {
                                b3 = 98;
                            }
                            break;
                        case 102844228:
                            if (!str3.equals("le_x6")) {
                                b3 = -1;
                            } else {
                                b3 = 99;
                            }
                            break;
                        case 165221241:
                            if (!str3.equals("A2016a40")) {
                                b3 = -1;
                            } else {
                                b3 = 100;
                            }
                            break;
                        case 182191441:
                            if (!str3.equals("CPY83_I00")) {
                                b3 = -1;
                            } else {
                                b3 = 101;
                            }
                            break;
                        case 245388979:
                            if (!str3.equals("marino_f")) {
                                b3 = -1;
                            } else {
                                b3 = 102;
                            }
                            break;
                        case 287431619:
                            if (!str3.equals("griffin")) {
                                b3 = -1;
                            } else {
                                b3 = 103;
                            }
                            break;
                        case 307593612:
                            if (!str3.equals("A7010a48")) {
                                b3 = -1;
                            } else {
                                b3 = 104;
                            }
                            break;
                        case 308517133:
                            if (!str3.equals("A7020a48")) {
                                b3 = -1;
                            } else {
                                b3 = 105;
                            }
                            break;
                        case 316215098:
                            if (!str3.equals("TB3-730F")) {
                                b3 = -1;
                            } else {
                                b3 = 106;
                            }
                            break;
                        case 316215116:
                            if (!str3.equals("TB3-730X")) {
                                b3 = -1;
                            } else {
                                b3 = 107;
                            }
                            break;
                        case 316246811:
                            if (!str3.equals("TB3-850F")) {
                                b3 = -1;
                            } else {
                                b3 = 108;
                            }
                            break;
                        case 316246818:
                            if (!str3.equals("TB3-850M")) {
                                b3 = -1;
                            } else {
                                b3 = 109;
                            }
                            break;
                        case 407160593:
                            if (!str3.equals("Pixi5-10_4G")) {
                                b3 = -1;
                            } else {
                                b3 = 110;
                            }
                            break;
                        case 507412548:
                            if (!str3.equals("QM16XE_U")) {
                                b3 = -1;
                            } else {
                                b3 = 111;
                            }
                            break;
                        case 793982701:
                            if (!str3.equals("GIONEE_WBL5708")) {
                                b3 = -1;
                            } else {
                                b3 = 112;
                            }
                            break;
                        case 794038622:
                            if (!str3.equals("GIONEE_WBL7365")) {
                                b3 = -1;
                            } else {
                                b3 = 113;
                            }
                            break;
                        case 794040393:
                            if (!str3.equals("GIONEE_WBL7519")) {
                                b3 = -1;
                            } else {
                                b3 = 114;
                            }
                            break;
                        case 835649806:
                            if (!str3.equals("manning")) {
                                b3 = -1;
                            } else {
                                b3 = 115;
                            }
                            break;
                        case 917340916:
                            if (!str3.equals("A7000plus")) {
                                b3 = -1;
                            } else {
                                b3 = 116;
                            }
                            break;
                        case 958008161:
                            if (!str3.equals("j2xlteins")) {
                                b3 = -1;
                            } else {
                                b3 = 117;
                            }
                            break;
                        case 1060579533:
                            if (!str3.equals("panell_d")) {
                                b3 = -1;
                            } else {
                                b3 = 118;
                            }
                            break;
                        case 1150207623:
                            if (!str3.equals("LS-5017")) {
                                b3 = -1;
                            } else {
                                b3 = 119;
                            }
                            break;
                        case 1176899427:
                            if (!str3.equals("itel_S41")) {
                                b3 = -1;
                            } else {
                                b3 = 120;
                            }
                            break;
                        case 1280332038:
                            if (!str3.equals("hwALE-H")) {
                                b3 = -1;
                            } else {
                                b3 = 121;
                            }
                            break;
                        case 1306947716:
                            if (!str3.equals("EverStar_S")) {
                                b3 = -1;
                            } else {
                                b3 = 122;
                            }
                            break;
                        case 1349174697:
                            if (!str3.equals("htc_e56ml_dtul")) {
                                b3 = -1;
                            } else {
                                b3 = 123;
                            }
                            break;
                        case 1522194893:
                            if (!str3.equals("woods_f")) {
                                b3 = -1;
                            } else {
                                b3 = 124;
                            }
                            break;
                        case 1691543273:
                            if (!str3.equals("CPH1609")) {
                                b3 = -1;
                            } else {
                                b3 = 125;
                            }
                            break;
                        case 1691544261:
                            if (!str3.equals("CPH1715")) {
                                b3 = -1;
                            } else {
                                b3 = 126;
                            }
                            break;
                        case 1709443163:
                            if (!str3.equals("iball8735_9806")) {
                                b3 = -1;
                            } else {
                                b3 = Ascii.DEL;
                            }
                            break;
                        case 1865889110:
                            if (!str3.equals("santoni")) {
                                b3 = -1;
                            } else {
                                b3 = 128;
                            }
                            break;
                        case 1906253259:
                            if (!str3.equals("PB2-670M")) {
                                b3 = -1;
                            } else {
                                b3 = 129;
                            }
                            break;
                        case 1977196784:
                            if (!str3.equals("Infinix-X572")) {
                                b3 = -1;
                            } else {
                                b3 = 130;
                            }
                            break;
                        case 2006372676:
                            if (!str3.equals("BRAVIA_ATV3_4K")) {
                                b3 = -1;
                            } else {
                                b3 = 131;
                            }
                            break;
                        case 2019281702:
                            if (!str3.equals("DM-01K")) {
                                b3 = -1;
                            } else {
                                b3 = 132;
                            }
                            break;
                        case 2029784656:
                            if (!str3.equals("HWBLN-H")) {
                                b3 = -1;
                            } else {
                                b3 = 133;
                            }
                            break;
                        case 2030379515:
                            if (!str3.equals("HWCAM-H")) {
                                b3 = -1;
                            } else {
                                b3 = 134;
                            }
                            break;
                        case 2033393791:
                            if (!str3.equals("ASUS_X00AD_2")) {
                                b3 = -1;
                            } else {
                                b3 = 135;
                            }
                            break;
                        case 2047190025:
                            if (!str3.equals("ELUGA_Note")) {
                                b3 = -1;
                            } else {
                                b3 = 136;
                            }
                            break;
                        case 2047252157:
                            if (!str3.equals("ELUGA_Prim")) {
                                b3 = -1;
                            } else {
                                b3 = 137;
                            }
                            break;
                        case 2048319463:
                            if (!str3.equals("HWVNS-H")) {
                                b3 = -1;
                            } else {
                                b3 = 138;
                            }
                            break;
                        case 2048855701:
                            if (!str3.equals("HWWAS-H")) {
                                b3 = -1;
                            } else {
                                b3 = 139;
                            }
                            break;
                        default:
                            b3 = -1;
                            break;
                    }
                    switch (b3) {
                        default:
                            str2.hashCode();
                            if (!str2.equals("JSN-L21")) {
                            }
                        case 0:
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 5:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                        case 13:
                        case 14:
                        case 15:
                        case 16:
                        case 17:
                        case 18:
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                        case 23:
                        case 24:
                        case 25:
                        case 26:
                        case 27:
                        case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        case 29:
                        case 30:
                        case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        case 32:
                        case 33:
                        case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        case C24020c9.f164483J /* 35 */:
                        case 36:
                        case 37:
                        case C24020c9.f164484K /* 38 */:
                        case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                        case 40:
                        case 41:
                        case 42:
                        case 43:
                        case 44:
                        case 45:
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                        case IronSourceConstants.SET_USER_ID /* 52 */:
                        case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                        case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                        case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                        case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                        case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                        case 58:
                        case 59:
                        case C13864o6.f102389f /* 60 */:
                        case 61:
                        case IronSourceConstants.RETRY_LIMIT /* 62 */:
                        case 63:
                        case 64:
                        case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                        case 66:
                        case 67:
                        case 68:
                        case 69:
                        case IronSourceConstants.TEST_SUITE_LAUNCH_TS /* 70 */:
                        case IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY /* 71 */:
                        case IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN /* 72 */:
                        case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_OPEN_SUCCESSFULLY /* 73 */:
                        case IronSourceConstants.TEST_SUITE_WEB_CONTROLLER_FAILED_TO_LOAD /* 74 */:
                        case 75:
                        case 76:
                        case 77:
                        case 78:
                        case 79:
                        case 80:
                        case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT /* 81 */:
                        case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_WAS_ALREADY_INITIALIZED_EVENT /* 82 */:
                        case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_FAILED_TO_INITIALIZE_EVENT /* 83 */:
                        case IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_NOT_EXIST /* 84 */:
                        case 85:
                        case 86:
                        case 87:
                        case 88:
                        case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                        case 90:
                        case 91:
                        case 92:
                        case 93:
                        case 94:
                        case 95:
                        case 96:
                        case 97:
                        case 98:
                        case 99:
                        case 100:
                        case 101:
                        case 102:
                        case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                        case 104:
                        case 105:
                        case 106:
                        case 107:
                        case 108:
                        case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                        case InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS /* 110 */:
                        case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL /* 111 */:
                        case InterfaceC13347c3.d.b.INSTANCE_DESTROYED /* 112 */:
                        case 113:
                        case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                        case BuildConfig.API_LEVEL /* 115 */:
                        case 116:
                        case 117:
                        case 118:
                        case 119:
                        case 120:
                        case 121:
                        case 122:
                        case 123:
                        case MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES /* 124 */:
                        case 125:
                        case WebSocketProtocol.PAYLOAD_SHORT /* 126 */:
                        case 127:
                        case 128:
                        case TsExtractor.TS_STREAM_TYPE_AC3 /* 129 */:
                        case TsExtractor.TS_STREAM_TYPE_HDMV_DTS /* 130 */:
                        case 131:
                        case 132:
                        case 133:
                        case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                        case TsExtractor.TS_STREAM_TYPE_E_AC3 /* 135 */:
                        case 136:
                        case 137:
                        case TsExtractor.TS_STREAM_TYPE_DTS /* 138 */:
                        case 139:
                            return true;
                    }
                }
                return false;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:18:0x003f  */
    /* JADX INFO: renamed from: x1 */
    public static int m74198x1(MediaCodecInfo mediaCodecInfo, Format format) {
        int iIntValue;
        byte b3 = 1;
        int i3 = format.f73602s;
        int i4 = format.f73603t;
        if (i3 == -1 || i4 == -1) {
            return -1;
        }
        String str = format.f73597n;
        if ("video/dolby-vision".equals(str)) {
            Pair pairM70252r = MediaCodecUtil.m70252r(format);
            str = (pairM70252r == null || !((iIntValue = ((Integer) pairM70252r.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
        }
        str.hashCode();
        switch (str.hashCode()) {
            case -1664118616:
                if (!str.equals(MimeTypes.VIDEO_H263)) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1662735862:
                if (!str.equals(com.unity3d.services.core.device.MimeTypes.VIDEO_AV1)) {
                    b3 = -1;
                }
                break;
            case -1662541442:
                if (!str.equals("video/hevc")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 1187890754:
                if (!str.equals(MimeTypes.VIDEO_MP4V)) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 1331836730:
                if (!str.equals("video/avc")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 1599127256:
                if (!str.equals(MimeTypes.VIDEO_VP8)) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 1599127257:
                if (!str.equals(MimeTypes.VIDEO_VP9)) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 1:
            case 3:
            case 5:
                return m74163C1(i3 * i4, 2);
            case 2:
                return Math.max(2097152, m74163C1(i3 * i4, 2));
            case 4:
                String str2 = Util.f80620d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Util.f80619c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && mediaCodecInfo.f76440g)))) {
                    return -1;
                }
                return m74163C1(Util.m74040l(i3, 16) * Util.m74040l(i4, 16) * 256, 2);
            case 6:
                return m74163C1(i3 * i4, 4);
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: y1 */
    private static Point m74199y1(MediaCodecInfo mediaCodecInfo, Format format) {
        int i3 = format.f73603t;
        int i4 = format.f73602s;
        boolean z2 = i3 > i4;
        int i5 = z2 ? i3 : i4;
        if (z2) {
            i3 = i4;
        }
        float f3 = i3 / i5;
        for (int i6 : f80734q1) {
            int i7 = (int) (i6 * f3);
            if (i6 <= i5 || i7 <= i3) {
                break;
            }
            if (Util.f80617a >= 21) {
                int i8 = z2 ? i7 : i6;
                if (!z2) {
                    i6 = i7;
                }
                Point pointM70135c = mediaCodecInfo.m70135c(i8, i6);
                if (mediaCodecInfo.m70144w(pointM70135c.x, pointM70135c.y, format.f73604u)) {
                    return pointM70135c;
                }
            } else {
                try {
                    int iM74040l = Util.m74040l(i6, 16) * 16;
                    int iM74040l2 = Util.m74040l(i7, 16) * 16;
                    if (iM74040l * iM74040l2 <= MediaCodecUtil.m70230P()) {
                        int i9 = z2 ? iM74040l2 : iM74040l;
                        if (!z2) {
                            iM74040l = iM74040l2;
                        }
                        return new Point(i9, iM74040l);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: A0 */
    protected void mo68911A0() {
        super.mo68911A0();
        m74193p1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: B0 */
    protected void mo68912B0(DecoderInputBuffer decoderInputBuffer) {
        boolean z2 = this.f80767m1;
        if (!z2) {
            this.f80759e1++;
        }
        if (Util.f80617a >= 23 || !z2) {
            return;
        }
        m74203O1(decoderInputBuffer.f75034h);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: C0 */
    protected void mo70187C0(Format format) throws ExoPlaybackException {
        if (this.f80740L0.m74225f()) {
            return;
        }
        this.f80740L0.m74227h(format, m70203g0());
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: D */
    protected DecoderReuseEvaluation mo68913D(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation decoderReuseEvaluationM70136f = mediaCodecInfo.m70136f(format, format2);
        int i3 = decoderReuseEvaluationM70136f.f75046e;
        int i4 = format2.f73602s;
        CodecMaxValues codecMaxValues = this.f80744P0;
        if (i4 > codecMaxValues.f80771a || format2.f73603t > codecMaxValues.f80772b) {
            i3 |= 256;
        }
        if (m74162B1(mediaCodecInfo, format2) > this.f80744P0.f80773c) {
            i3 |= 64;
        }
        int i5 = i3;
        return new DecoderReuseEvaluation(mediaCodecInfo.f76434a, format, format2, i5 != 0 ? 0 : decoderReuseEvaluationM70136f.f75045d, i5);
    }

    /* JADX INFO: renamed from: D1 */
    protected MediaFormat m74200D1(Format format, String str, CodecMaxValues codecMaxValues, float f3, boolean z2, int i3) {
        Pair pairM70252r;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", format.f73602s);
        mediaFormat.setInteger("height", format.f73603t);
        MediaFormatUtil.m73763l(mediaFormat, format.f73599p);
        MediaFormatUtil.m73761j(mediaFormat, "frame-rate", format.f73604u);
        MediaFormatUtil.m73762k(mediaFormat, "rotation-degrees", format.f73605v);
        MediaFormatUtil.m73760i(mediaFormat, format.f73609z);
        if ("video/dolby-vision".equals(format.f73597n) && (pairM70252r = MediaCodecUtil.m70252r(format)) != null) {
            MediaFormatUtil.m73762k(mediaFormat, Scopes.PROFILE, ((Integer) pairM70252r.first).intValue());
        }
        mediaFormat.setInteger("max-width", codecMaxValues.f80771a);
        mediaFormat.setInteger("max-height", codecMaxValues.f80772b);
        MediaFormatUtil.m73762k(mediaFormat, "max-input-size", codecMaxValues.f80773c);
        if (Util.f80617a >= 23) {
            mediaFormat.setInteger(HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, 0);
            if (f3 != -1.0f) {
                mediaFormat.setFloat("operating-rate", f3);
            }
        }
        if (z2) {
            mediaFormat.setInteger("no-post-process", 1);
            mediaFormat.setInteger("auto-frc", 0);
        }
        if (i3 != 0) {
            m74196t1(mediaFormat, i3);
        }
        return mediaFormat;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: E0 */
    protected boolean mo68914E0(long j3, long j4, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, Format format) {
        Assertions.m73586e(mediaCodecAdapter);
        if (this.f80754Z0 == C16907C.TIME_UNSET) {
            this.f80754Z0 = j3;
        }
        if (j5 != this.f80760f1) {
            if (!this.f80740L0.m74225f()) {
                this.f80738J0.m74258g(j5);
            }
            this.f80760f1 = j5;
        }
        long jM70203g0 = j5 - m70203g0();
        if (z2 && !z3) {
            m74210d2(mediaCodecAdapter, i3, jM70203g0);
            return true;
        }
        boolean z4 = false;
        boolean z5 = getState() == 2;
        long jM74192o1 = m74192o1(j3, j4, SystemClock.elapsedRealtime() * 1000, j5, z5);
        if (this.f80747S0 == this.f80748T0) {
            if (!m74164E1(jM74192o1)) {
                return false;
            }
            m74210d2(mediaCodecAdapter, i3, jM70203g0);
            m74212f2(jM74192o1);
            return true;
        }
        if (m74178a2(j3, jM74192o1)) {
            if (!this.f80740L0.m74225f()) {
                z4 = true;
            } else if (!this.f80740L0.m74228i(format, jM70203g0, z3)) {
                return false;
            }
            m74174S1(mediaCodecAdapter, format, i3, jM70203g0, z4);
            m74212f2(jM74192o1);
            return true;
        }
        if (z5 && j3 != this.f80754Z0) {
            long jNanoTime = System.nanoTime();
            long jM74256b = this.f80738J0.m74256b((jM74192o1 * 1000) + jNanoTime);
            if (!this.f80740L0.m74225f()) {
                jM74192o1 = (jM74256b - jNanoTime) / 1000;
            }
            boolean z6 = this.f80755a1 != C16907C.TIME_UNSET;
            if (m74207Y1(jM74192o1, j4, z3) && m74201G1(j3, z6)) {
                return false;
            }
            if (m74208Z1(jM74192o1, j4, z3)) {
                if (z6) {
                    m74210d2(mediaCodecAdapter, i3, jM70203g0);
                } else {
                    m74214u1(mediaCodecAdapter, i3, jM70203g0);
                }
                m74212f2(jM74192o1);
                return true;
            }
            if (this.f80740L0.m74225f()) {
                this.f80740L0.m74230l(j3, j4);
                if (!this.f80740L0.m74228i(format, jM70203g0, z3)) {
                    return false;
                }
                m74174S1(mediaCodecAdapter, format, i3, jM70203g0, false);
                return true;
            }
            if (Util.f80617a >= 21) {
                if (jM74192o1 < 50000) {
                    if (jM74256b == this.f80764j1) {
                        m74210d2(mediaCodecAdapter, i3, jM70203g0);
                    } else {
                        m74171N1(jM70203g0, jM74256b, format);
                        m74205T1(mediaCodecAdapter, i3, jM70203g0, jM74256b);
                    }
                    m74212f2(jM74192o1);
                    this.f80764j1 = jM74256b;
                    return true;
                }
            } else if (jM74192o1 < 30000) {
                if (jM74192o1 > 11000) {
                    try {
                        Thread.sleep((jM74192o1 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                m74171N1(jM70203g0, jM74256b, format);
                m74204R1(mediaCodecAdapter, i3, jM70203g0);
                m74212f2(jM74192o1);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G1 */
    protected boolean m74201G1(long j3, boolean z2) throws ExoPlaybackException {
        int iM67205A = m67205A(j3);
        if (iM67205A == 0) {
            return false;
        }
        if (z2) {
            DecoderCounters decoderCounters = this.f76453D0;
            decoderCounters.f75021d += iM67205A;
            decoderCounters.f75023f += this.f80759e1;
        } else {
            this.f76453D0.f75027j++;
            m74211e2(iM67205A, this.f80759e1);
        }
        m70196W();
        if (this.f80740L0.m74225f()) {
            this.f80740L0.m74222c();
        }
        return true;
    }

    /* JADX INFO: renamed from: I1 */
    void m74202I1() {
        this.f80753Y0 = true;
        if (this.f80751W0) {
            return;
        }
        this.f80751W0 = true;
        this.f80739K0.m74295A(this.f80747S0);
        this.f80749U0 = true;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: K0 */
    protected void mo70189K0() {
        super.mo70189K0();
        this.f80759e1 = 0;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: N */
    protected MediaCodecDecoderException mo70191N(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecVideoDecoderException(th, mediaCodecInfo, this.f80747S0);
    }

    /* JADX INFO: renamed from: O1 */
    protected void m74203O1(long j3) {
        m70201b1(j3);
        m74168K1(this.f80765k1);
        this.f76453D0.f75022e++;
        m74202I1();
        mo70208z0(j3);
    }

    /* JADX INFO: renamed from: R1 */
    protected void m74204R1(MediaCodecAdapter mediaCodecAdapter, int i3, long j3) {
        TraceUtil.m73948a("releaseOutputBuffer");
        mediaCodecAdapter.mo70044e(i3, true);
        TraceUtil.m73950c();
        this.f76453D0.f75022e++;
        this.f80758d1 = 0;
        if (this.f80740L0.m74225f()) {
            return;
        }
        this.f80761g1 = SystemClock.elapsedRealtime() * 1000;
        m74168K1(this.f80765k1);
        m74202I1();
    }

    /* JADX INFO: renamed from: T1 */
    protected void m74205T1(MediaCodecAdapter mediaCodecAdapter, int i3, long j3, long j4) {
        TraceUtil.m73948a("releaseOutputBuffer");
        mediaCodecAdapter.mo70042c(i3, j4);
        TraceUtil.m73950c();
        this.f76453D0.f75022e++;
        this.f80758d1 = 0;
        if (this.f80740L0.m74225f()) {
            return;
        }
        this.f80761g1 = SystemClock.elapsedRealtime() * 1000;
        m74168K1(this.f80765k1);
        m74202I1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: U0 */
    protected boolean mo70194U0(MediaCodecInfo mediaCodecInfo) {
        return this.f80747S0 != null || m74180c2(mediaCodecInfo);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: X0 */
    protected int mo68917X0(MediaCodecSelector mediaCodecSelector, Format format) {
        boolean z2;
        int i3 = 0;
        if (!com.google.android.exoplayer2.util.MimeTypes.m73782s(format.f73597n)) {
            return AbstractC10020r1.m70603b(0);
        }
        boolean z3 = format.f73600q != null;
        List listM74161A1 = m74161A1(this.f80737I0, mediaCodecSelector, format, z3, false);
        if (z3 && listM74161A1.isEmpty()) {
            listM74161A1 = m74161A1(this.f80737I0, mediaCodecSelector, format, false, false);
        }
        if (listM74161A1.isEmpty()) {
            return AbstractC10020r1.m70603b(1);
        }
        if (!MediaCodecRenderer.m70176Y0(format)) {
            return AbstractC10020r1.m70603b(2);
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) listM74161A1.get(0);
        boolean zM70141o = mediaCodecInfo.m70141o(format);
        if (!zM70141o) {
            int i4 = 1;
            while (true) {
                if (i4 >= listM74161A1.size()) {
                    z2 = true;
                    break;
                }
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) listM74161A1.get(i4);
                if (mediaCodecInfo2.m70141o(format)) {
                    mediaCodecInfo = mediaCodecInfo2;
                    z2 = false;
                    zM70141o = true;
                    break;
                }
                i4++;
            }
        } else {
            z2 = true;
            break;
        }
        int i5 = zM70141o ? 4 : 3;
        int i6 = mediaCodecInfo.m70143r(format) ? 16 : 8;
        int i7 = mediaCodecInfo.f76441h ? 64 : 0;
        int i8 = z2 ? 128 : 0;
        if (Util.f80617a >= 26 && "video/dolby-vision".equals(format.f73597n) && !Api26.m74217a(this.f80737I0)) {
            i8 = 256;
        }
        if (zM70141o) {
            List listM74161A2 = m74161A1(this.f80737I0, mediaCodecSelector, format, z3, true);
            if (!listM74161A2.isEmpty()) {
                MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) MediaCodecUtil.m70257w(listM74161A2, format).get(0);
                if (mediaCodecInfo3.m70141o(format) && mediaCodecInfo3.m70143r(format)) {
                    i3 = 32;
                }
            }
        }
        return AbstractC10020r1.m70605d(i5, i6, i3, i7, i8);
    }

    /* JADX INFO: renamed from: X1 */
    protected void m74206X1(MediaCodecAdapter mediaCodecAdapter, Surface surface) {
        mediaCodecAdapter.mo70047h(surface);
    }

    /* JADX INFO: renamed from: Y1 */
    protected boolean m74207Y1(long j3, long j4, boolean z2) {
        return m74165F1(j3) && !z2;
    }

    /* JADX INFO: renamed from: Z1 */
    protected boolean m74208Z1(long j3, long j4, boolean z2) {
        return m74164E1(j3) && !z2;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: b0 */
    protected boolean mo70200b0() {
        return this.f80767m1 && Util.f80617a < 23;
    }

    /* JADX INFO: renamed from: b2 */
    protected boolean m74209b2(long j3, long j4) {
        return m74164E1(j3) && j4 > 100000;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: c0 */
    protected float mo68918c0(float f3, Format format, Format[] formatArr) {
        float fMax = -1.0f;
        for (Format format2 : formatArr) {
            float f4 = format2.f73604u;
            if (f4 != -1.0f) {
                fMax = Math.max(fMax, f4);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f3;
    }

    /* JADX INFO: renamed from: d2 */
    protected void m74210d2(MediaCodecAdapter mediaCodecAdapter, int i3, long j3) {
        TraceUtil.m73948a("skipVideoBuffer");
        mediaCodecAdapter.mo70044e(i3, false);
        TraceUtil.m73950c();
        this.f76453D0.f75023f++;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    /* JADX INFO: renamed from: e */
    public void mo67208e(float f3, float f4) throws ExoPlaybackException {
        super.mo67208e(f3, f4);
        this.f80738J0.m74259h(f3);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: e0 */
    protected List mo68919e0(MediaCodecSelector mediaCodecSelector, Format format, boolean z2) {
        return MediaCodecUtil.m70257w(m74161A1(this.f80737I0, mediaCodecSelector, format, z2, this.f80767m1), format);
    }

    /* JADX INFO: renamed from: e2 */
    protected void m74211e2(int i3, int i4) {
        DecoderCounters decoderCounters = this.f76453D0;
        decoderCounters.f75025h += i3;
        int i5 = i3 + i4;
        decoderCounters.f75024g += i5;
        this.f80757c1 += i5;
        int i6 = this.f80758d1 + i5;
        this.f80758d1 = i6;
        decoderCounters.f75026i = Math.max(i6, decoderCounters.f75026i);
        int i7 = this.f80742N0;
        if (i7 <= 0 || this.f80757c1 < i7) {
            return;
        }
        m74166H1();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: f0 */
    protected MediaCodecAdapter.Configuration mo68920f0(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f3) {
        PlaceholderSurface placeholderSurface = this.f80748T0;
        if (placeholderSurface != null && placeholderSurface.f80804b != mediaCodecInfo.f76440g) {
            m74173Q1();
        }
        String str = mediaCodecInfo.f76436c;
        CodecMaxValues codecMaxValuesM74216z1 = m74216z1(mediaCodecInfo, format, m67217n());
        this.f80744P0 = codecMaxValuesM74216z1;
        MediaFormat mediaFormatM74200D1 = m74200D1(format, str, codecMaxValuesM74216z1, f3, this.f80743O0, this.f80767m1 ? this.f80768n1 : 0);
        if (this.f80747S0 == null) {
            if (!m74180c2(mediaCodecInfo)) {
                throw new IllegalStateException();
            }
            if (this.f80748T0 == null) {
                this.f80748T0 = PlaceholderSurface.m74241c(this.f80737I0, mediaCodecInfo.f76440g);
            }
            this.f80747S0 = this.f80748T0;
        }
        if (this.f80740L0.m74225f()) {
            mediaFormatM74200D1 = this.f80740L0.m74220a(mediaFormatM74200D1);
        }
        return MediaCodecAdapter.Configuration.m70110b(mediaCodecInfo, mediaFormatM74200D1, format, this.f80740L0.m74225f() ? this.f80740L0.m74224e() : this.f80747S0, mediaCrypto);
    }

    /* JADX INFO: renamed from: f2 */
    protected void m74212f2(long j3) {
        this.f76453D0.m69059a(j3);
        this.f80762h1 += j3;
        this.f80763i1++;
    }

    @Override // com.google.android.exoplayer2.Renderer, com.google.android.exoplayer2.RendererCapabilities
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) throws ExoPlaybackException {
        Surface surface;
        if (i3 == 1) {
            m74177W1(obj);
            return;
        }
        if (i3 == 7) {
            this.f80770p1 = (VideoFrameMetadataListener) obj;
            return;
        }
        if (i3 == 10) {
            int iIntValue = ((Integer) obj).intValue();
            if (this.f80768n1 != iIntValue) {
                this.f80768n1 = iIntValue;
                if (this.f80767m1) {
                    m70188I0();
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 4) {
            this.f80750V0 = ((Integer) obj).intValue();
            MediaCodecAdapter mediaCodecAdapterM70198Z = m70198Z();
            if (mediaCodecAdapterM70198Z != null) {
                mediaCodecAdapterM70198Z.setVideoScalingMode(this.f80750V0);
                return;
            }
            return;
        }
        if (i3 == 5) {
            this.f80738J0.m74264n(((Integer) obj).intValue());
            return;
        }
        if (i3 == 13) {
            this.f80740L0.m74235q((List) Assertions.m73586e(obj));
            return;
        }
        if (i3 != 14) {
            super.handleMessage(i3, obj);
            return;
        }
        Size size = (Size) Assertions.m73586e(obj);
        if (size.m73900b() == 0 || size.m73899a() == 0 || (surface = this.f80747S0) == null) {
            return;
        }
        this.f80740L0.m74234p(surface, size);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: i0 */
    protected void mo70205i0(DecoderInputBuffer decoderInputBuffer) {
        if (this.f80746R0) {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.m73586e(decoderInputBuffer.f75035i);
            if (byteBuffer.remaining() >= 7) {
                byte b3 = byteBuffer.get();
                short s2 = byteBuffer.getShort();
                short s3 = byteBuffer.getShort();
                byte b4 = byteBuffer.get();
                byte b5 = byteBuffer.get();
                byteBuffer.position(0);
                if (b3 == -75 && s2 == 60 && s3 == 1 && b4 == 4) {
                    if (b5 == 0 || b5 == 1) {
                        byte[] bArr = new byte[byteBuffer.remaining()];
                        byteBuffer.get(bArr);
                        byteBuffer.position(0);
                        m74175U1(m70198Z(), bArr);
                    }
                }
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        boolean zIsEnded = super.isEnded();
        return this.f80740L0.m74225f() ? zIsEnded & this.f80740L0.m74231m() : zIsEnded;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        PlaceholderSurface placeholderSurface;
        if (super.isReady() && ((!this.f80740L0.m74225f() || this.f80740L0.m74226g()) && (this.f80751W0 || (((placeholderSurface = this.f80748T0) != null && this.f80747S0 == placeholderSurface) || m70198Z() == null || this.f80767m1)))) {
            this.f80755a1 = C16907C.TIME_UNSET;
            return true;
        }
        if (this.f80755a1 == C16907C.TIME_UNSET) {
            return false;
        }
        if (SystemClock.elapsedRealtime() < this.f80755a1) {
            return true;
        }
        this.f80755a1 = C16907C.TIME_UNSET;
        return false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: p */
    protected void mo67219p() {
        m74194q1();
        m74193p1();
        this.f80749U0 = false;
        this.f80769o1 = null;
        try {
            super.mo67219p();
        } finally {
            this.f80739K0.m74301m(this.f76453D0);
            this.f80739K0.m74298D(VideoSize.f80856g);
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: q */
    protected void mo67220q(boolean z2, boolean z3) {
        super.mo67220q(z2, z3);
        boolean z4 = m67213j().f74082a;
        Assertions.m73588g((z4 && this.f80768n1 == 0) ? false : true);
        if (this.f80767m1 != z4) {
            this.f80767m1 = z4;
            m70188I0();
        }
        this.f80739K0.m74303o(this.f76453D0);
        this.f80752X0 = z3;
        this.f80753Y0 = false;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: r */
    protected void mo67221r(long j3, boolean z2) throws ExoPlaybackException {
        super.mo67221r(j3, z2);
        if (this.f80740L0.m74225f()) {
            this.f80740L0.m74222c();
        }
        m74193p1();
        this.f80738J0.m74260i();
        this.f80760f1 = C16907C.TIME_UNSET;
        this.f80754Z0 = C16907C.TIME_UNSET;
        this.f80758d1 = 0;
        if (z2) {
            m74176V1();
        } else {
            this.f80755a1 = C16907C.TIME_UNSET;
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.Renderer
    public void render(long j3, long j4) throws ExoPlaybackException {
        super.render(j3, j4);
        if (this.f80740L0.m74225f()) {
            this.f80740L0.m74230l(j3, j4);
        }
    }

    /* JADX INFO: renamed from: s1 */
    protected boolean m74213s1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            try {
                if (!f80735r1) {
                    f80736s1 = m74197v1();
                    f80735r1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f80736s1;
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: t0 */
    protected void mo68924t0(Exception exc) {
        Log.m73737d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f80739K0.m74297C(exc);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: u */
    protected void mo67224u() {
        try {
            super.mo67224u();
        } finally {
            if (this.f80740L0.m74225f()) {
                this.f80740L0.m74232n();
            }
            if (this.f80748T0 != null) {
                m74173Q1();
            }
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: u0 */
    protected void mo68925u0(String str, MediaCodecAdapter.Configuration configuration, long j3, long j4) {
        this.f80739K0.m74299k(str, j3, j4);
        this.f80745Q0 = m74213s1(str);
        this.f80746R0 = ((MediaCodecInfo) Assertions.m73586e(m70199a0())).m70142p();
        if (Util.f80617a >= 23 && this.f80767m1) {
            this.f80769o1 = new OnFrameRenderedListenerV23((MediaCodecAdapter) Assertions.m73586e(m70198Z()));
        }
        this.f80740L0.m74229j(str);
    }

    /* JADX INFO: renamed from: u1 */
    protected void m74214u1(MediaCodecAdapter mediaCodecAdapter, int i3, long j3) {
        TraceUtil.m73948a("dropVideoBuffer");
        mediaCodecAdapter.mo70044e(i3, false);
        TraceUtil.m73950c();
        m74211e2(0, 1);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: v */
    protected void mo67225v() {
        super.mo67225v();
        this.f80757c1 = 0;
        this.f80756b1 = SystemClock.elapsedRealtime();
        this.f80761g1 = SystemClock.elapsedRealtime() * 1000;
        this.f80762h1 = 0L;
        this.f80763i1 = 0;
        this.f80738J0.m74261j();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: v0 */
    protected void mo68926v0(String str) {
        this.f80739K0.m74300l(str);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer, com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: w */
    protected void mo67226w() {
        this.f80755a1 = C16907C.TIME_UNSET;
        m74166H1();
        m74167J1();
        this.f80738J0.m74262k();
        super.mo67226w();
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: w0 */
    protected DecoderReuseEvaluation mo68927w0(FormatHolder formatHolder) throws ExoPlaybackException {
        DecoderReuseEvaluation decoderReuseEvaluationMo68927w0 = super.mo68927w0(formatHolder);
        this.f80739K0.m74304p(formatHolder.f73643b, decoderReuseEvaluationMo68927w0);
        return decoderReuseEvaluationMo68927w0;
    }

    /* JADX INFO: renamed from: w1 */
    protected Pair m74215w1(ColorInfo colorInfo) {
        if (ColorInfo.m74095f(colorInfo)) {
            return colorInfo.f80664d == 7 ? Pair.create(colorInfo, colorInfo.m74099b().m74105d(6).m74102a()) : Pair.create(colorInfo, colorInfo);
        }
        ColorInfo colorInfo2 = ColorInfo.f80655h;
        return Pair.create(colorInfo2, colorInfo2);
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: x0 */
    protected void mo68928x0(Format format, MediaFormat mediaFormat) {
        int integer;
        int i3;
        MediaCodecAdapter mediaCodecAdapterM70198Z = m70198Z();
        if (mediaCodecAdapterM70198Z != null) {
            mediaCodecAdapterM70198Z.setVideoScalingMode(this.f80750V0);
        }
        int i4 = 0;
        if (this.f80767m1) {
            i3 = format.f73602s;
            integer = format.f73603t;
        } else {
            Assertions.m73586e(mediaFormat);
            boolean z2 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z2 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z2 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i3 = integer2;
        }
        float f3 = format.f73606w;
        if (m74195r1()) {
            int i5 = format.f73605v;
            if (i5 == 90 || i5 == 270) {
                f3 = 1.0f / f3;
                int i6 = integer;
                integer = i3;
                i3 = i6;
            }
        } else if (!this.f80740L0.m74225f()) {
            i4 = format.f73605v;
        }
        this.f80765k1 = new VideoSize(i3, integer, i4, f3);
        this.f80738J0.m74257f(format.f73604u);
        if (this.f80740L0.m74225f()) {
            this.f80740L0.m74233o(format.m67570b().m67641n0(i3).m67620S(integer).m67633f0(i4).m67630c0(f3).m67608G());
        }
    }

    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: z0 */
    protected void mo70208z0(long j3) {
        super.mo70208z0(j3);
        if (this.f80767m1) {
            return;
        }
        this.f80759e1--;
    }

    /* JADX INFO: renamed from: z1 */
    protected CodecMaxValues m74216z1(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int iM74198x1;
        int iMax = format.f73602s;
        int iMax2 = format.f73603t;
        int iM74162B1 = m74162B1(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            if (iM74162B1 != -1 && (iM74198x1 = m74198x1(mediaCodecInfo, format)) != -1) {
                iM74162B1 = Math.min((int) (iM74162B1 * 1.5f), iM74198x1);
            }
            return new CodecMaxValues(iMax, iMax2, iM74162B1);
        }
        int length = formatArr.length;
        boolean z2 = false;
        for (int i3 = 0; i3 < length; i3++) {
            Format formatM67608G = formatArr[i3];
            if (format.f73609z != null && formatM67608G.f73609z == null) {
                formatM67608G = formatM67608G.m67570b().m67613L(format.f73609z).m67608G();
            }
            if (mediaCodecInfo.m70136f(format, formatM67608G).f75045d != 0) {
                int i4 = formatM67608G.f73602s;
                z2 |= i4 == -1 || formatM67608G.f73603t == -1;
                iMax = Math.max(iMax, i4);
                iMax2 = Math.max(iMax2, formatM67608G.f73603t);
                iM74162B1 = Math.max(iM74162B1, m74162B1(mediaCodecInfo, formatM67608G));
            }
        }
        if (z2) {
            Log.m73742i("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointM74199y1 = m74199y1(mediaCodecInfo, format);
            if (pointM74199y1 != null) {
                iMax = Math.max(iMax, pointM74199y1.x);
                iMax2 = Math.max(iMax2, pointM74199y1.y);
                iM74162B1 = Math.max(iM74162B1, m74198x1(mediaCodecInfo, format.m67570b().m67641n0(iMax).m67620S(iMax2).m67608G()));
                Log.m73742i("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new CodecMaxValues(iMax, iMax2, iM74162B1);
    }
}
