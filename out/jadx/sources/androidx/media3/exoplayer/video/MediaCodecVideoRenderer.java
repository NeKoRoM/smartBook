package androidx.media3.exoplayer.video;

import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Pair;
import android.view.Display;
import android.view.Surface;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.common.Format;
import androidx.media3.common.VideoFrameProcessor;
import androidx.media3.common.VideoSize;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Clock;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.MediaFormatUtil;
import androidx.media3.common.util.Size;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.AbstractC2909r1;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.mediacodec.MediaCodecAdapter;
import androidx.media3.exoplayer.mediacodec.MediaCodecDecoderException;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecRenderer;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import androidx.media3.exoplayer.mediacodec.MediaCodecUtil;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.drive.MetadataChangeSet;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.gms.games.GamesStatusCodes;
import com.google.api.Service;
import com.google.common.base.Supplier;
import com.google.common.base.Suppliers;
import com.google.common.collect.ImmutableList;
import com.google.common.util.concurrent.MoreExecutors;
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
import java.nio.ByteBuffer;
import java.util.List;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: loaded from: classes9.dex */
@UnstableApi
public class MediaCodecVideoRenderer extends MediaCodecRenderer implements VideoSink.RenderControl {

    /* JADX INFO: renamed from: r1 */
    private static final int[] f43694r1 = {1920, 1600, 1440, 1280, 960, 854, 640, 540, 480};

    /* JADX INFO: renamed from: s1 */
    private static boolean f43695s1;

    /* JADX INFO: renamed from: t1 */
    private static boolean f43696t1;

    /* JADX INFO: renamed from: I0 */
    private final Context f43697I0;

    /* JADX INFO: renamed from: J0 */
    private final VideoFrameReleaseHelper f43698J0;

    /* JADX INFO: renamed from: K0 */
    private final VideoSinkProvider f43699K0;

    /* JADX INFO: renamed from: L0 */
    private final VideoRendererEventListener.EventDispatcher f43700L0;

    /* JADX INFO: renamed from: M0 */
    private final long f43701M0;

    /* JADX INFO: renamed from: N0 */
    private final int f43702N0;

    /* JADX INFO: renamed from: O0 */
    private final boolean f43703O0;

    /* JADX INFO: renamed from: P0 */
    private CodecMaxValues f43704P0;

    /* JADX INFO: renamed from: Q0 */
    private boolean f43705Q0;

    /* JADX INFO: renamed from: R0 */
    private boolean f43706R0;

    /* JADX INFO: renamed from: S0 */
    private Surface f43707S0;

    /* JADX INFO: renamed from: T0 */
    private PlaceholderSurface f43708T0;

    /* JADX INFO: renamed from: U0 */
    private boolean f43709U0;

    /* JADX INFO: renamed from: V0 */
    private int f43710V0;

    /* JADX INFO: renamed from: W0 */
    private int f43711W0;

    /* JADX INFO: renamed from: X0 */
    private long f43712X0;

    /* JADX INFO: renamed from: Y0 */
    private long f43713Y0;

    /* JADX INFO: renamed from: Z0 */
    private long f43714Z0;

    /* JADX INFO: renamed from: a1 */
    private int f43715a1;

    /* JADX INFO: renamed from: b1 */
    private int f43716b1;

    /* JADX INFO: renamed from: c1 */
    private int f43717c1;

    /* JADX INFO: renamed from: d1 */
    private long f43718d1;

    /* JADX INFO: renamed from: e1 */
    private long f43719e1;

    /* JADX INFO: renamed from: f1 */
    private long f43720f1;

    /* JADX INFO: renamed from: g1 */
    private int f43721g1;

    /* JADX INFO: renamed from: h1 */
    private long f43722h1;

    /* JADX INFO: renamed from: i1 */
    private VideoSize f43723i1;

    /* JADX INFO: renamed from: j1 */
    private VideoSize f43724j1;

    /* JADX INFO: renamed from: k1 */
    private boolean f43725k1;

    /* JADX INFO: renamed from: l1 */
    private boolean f43726l1;

    /* JADX INFO: renamed from: m1 */
    private boolean f43727m1;

    /* JADX INFO: renamed from: n1 */
    private int f43728n1;

    /* JADX INFO: renamed from: o1 */
    OnFrameRenderedListenerV23 f43729o1;

    /* JADX INFO: renamed from: p1 */
    private VideoFrameMetadataListener f43730p1;

    /* JADX INFO: renamed from: q1 */
    private VideoSink f43731q1;

    /* JADX INFO: loaded from: classes6.dex */
    @RequiresApi
    private static final class Api26 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static boolean m37017a(Context context) {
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

    /* JADX INFO: loaded from: classes12.dex */
    protected static final class CodecMaxValues {

        /* JADX INFO: renamed from: a */
        public final int f43733a;

        /* JADX INFO: renamed from: b */
        public final int f43734b;

        /* JADX INFO: renamed from: c */
        public final int f43735c;

        public CodecMaxValues(int i3, int i4, int i5) {
            this.f43733a = i3;
            this.f43734b = i4;
            this.f43735c = i5;
        }
    }

    @RequiresApi
    private final class OnFrameRenderedListenerV23 implements MediaCodecAdapter.OnFrameRenderedListener, Handler.Callback {

        /* JADX INFO: renamed from: b */
        private final Handler f43736b;

        public OnFrameRenderedListenerV23(MediaCodecAdapter mediaCodecAdapter) {
            Handler handlerM33034w = Util.m33034w(this);
            this.f43736b = handlerM33034w;
            mediaCodecAdapter.mo35409l(this, handlerM33034w);
        }

        /* JADX INFO: renamed from: b */
        private void m37018b(long j3) {
            MediaCodecVideoRenderer mediaCodecVideoRenderer = MediaCodecVideoRenderer.this;
            if (this != mediaCodecVideoRenderer.f43729o1 || mediaCodecVideoRenderer.m35552k0() == null) {
                return;
            }
            if (j3 == Long.MAX_VALUE) {
                MediaCodecVideoRenderer.this.m36979X1();
                return;
            }
            try {
                MediaCodecVideoRenderer.this.m36999W1(j3);
            } catch (ExoPlaybackException e3) {
                MediaCodecVideoRenderer.this.m35548g1(e3);
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecAdapter.OnFrameRenderedListener
        /* JADX INFO: renamed from: a */
        public void mo35460a(MediaCodecAdapter mediaCodecAdapter, long j3, long j4) {
            if (Util.f39943a >= 30) {
                m37018b(j3);
            } else {
                this.f43736b.sendMessageAtFrontOfQueue(Message.obtain(this.f43736b, 0, (int) (j3 >> 32), (int) j3));
            }
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 0) {
                return false;
            }
            m37018b(Util.m33007k1(message.arg1, message.arg2));
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes12.dex */
    static final class ReflectiveDefaultVideoFrameProcessorFactory implements VideoFrameProcessor.Factory {

        /* JADX INFO: renamed from: a */
        private static final Supplier f43738a = Suppliers.m79369a(new Supplier() { // from class: androidx.media3.exoplayer.video.f
            @Override // com.google.common.base.Supplier
            public final Object get() {
                return MediaCodecVideoRenderer.ReflectiveDefaultVideoFrameProcessorFactory.m37020b();
            }
        });

        private ReflectiveDefaultVideoFrameProcessorFactory() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static /* synthetic */ VideoFrameProcessor.Factory m37020b() {
            try {
                Class<?> cls = Class.forName("androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder");
                return (VideoFrameProcessor.Factory) Assertions.m32644e(cls.getMethod("build", null).invoke(cls.getConstructor(null).newInstance(null), null));
            } catch (Exception e3) {
                throw new IllegalStateException(e3);
            }
        }
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j3, boolean z2, Handler handler, VideoRendererEventListener videoRendererEventListener, int i3) {
        this(context, factory, mediaCodecSelector, j3, z2, handler, videoRendererEventListener, i3, 30.0f);
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j3, boolean z2, Handler handler, VideoRendererEventListener videoRendererEventListener, int i3, float f3) {
        this(context, factory, mediaCodecSelector, j3, z2, handler, videoRendererEventListener, i3, f3, new ReflectiveDefaultVideoFrameProcessorFactory());
    }

    public MediaCodecVideoRenderer(Context context, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, long j3, boolean z2, Handler handler, VideoRendererEventListener videoRendererEventListener, int i3, float f3, VideoFrameProcessor.Factory factory2) {
        super(2, factory, mediaCodecSelector, z2, f3);
        this.f43701M0 = j3;
        this.f43702N0 = i3;
        Context applicationContext = context.getApplicationContext();
        this.f43697I0 = applicationContext;
        this.f43698J0 = new VideoFrameReleaseHelper(applicationContext);
        this.f43700L0 = new VideoRendererEventListener.EventDispatcher(handler, videoRendererEventListener);
        this.f43699K0 = new CompositingVideoSinkProvider(context, factory2, this);
        this.f43703O0 = m36961A1();
        this.f43713Y0 = C16907C.TIME_UNSET;
        this.f43710V0 = 1;
        this.f43723i1 = VideoSize.f39645g;
        this.f43728n1 = 0;
        this.f43711W0 = 0;
    }

    /* JADX INFO: renamed from: A1 */
    private static boolean m36961A1() {
        return "NVIDIA".equals(Util.f39945c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:48:0x0099  */
    /* JADX WARN: Code duplicated, block: B:6:0x0021  */
    /* JADX WARN: Code duplicated, block: B:89:0x0111  */
    /* JADX INFO: renamed from: C1 */
    private static boolean m36962C1() {
        byte b3 = Ascii.SUB;
        int i3 = Util.f39943a;
        if (i3 <= 28) {
            String str = Util.f39944b;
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
        if (i3 <= 27 && "HWEML".equals(Util.f39944b)) {
            return true;
        }
        String str2 = Util.f39946d;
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
                    String str3 = Util.f39944b;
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
    /* JADX WARN: Code duplicated, block: B:18:0x0045  */
    /* JADX INFO: renamed from: D1 */
    public static int m36963D1(MediaCodecInfo mediaCodecInfo, Format format) {
        int iIntValue;
        byte b3 = 1;
        int i3 = format.f38952s;
        int i4 = format.f38953t;
        if (i3 == -1 || i4 == -1) {
            return -1;
        }
        String str = (String) Assertions.m32644e(format.f38947n);
        if ("video/dolby-vision".equals(str)) {
            Pair pairM35604r = MediaCodecUtil.m35604r(format);
            str = (pairM35604r == null || !((iIntValue = ((Integer) pairM35604r.first).intValue()) == 512 || iIntValue == 1 || iIntValue == 2)) ? "video/hevc" : "video/avc";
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
                return m36967I1(i3 * i4, 2);
            case 2:
                return Math.max(2097152, m36967I1(i3 * i4, 2));
            case 4:
                String str2 = Util.f39946d;
                if ("BRAVIA 4K 2015".equals(str2) || ("Amazon".equals(Util.f39945c) && ("KFSOWI".equals(str2) || ("AFTS".equals(str2) && mediaCodecInfo.f42178g)))) {
                    return -1;
                }
                return m36967I1(Util.m33005k(i3, 16) * Util.m33005k(i4, 16) * 256, 2);
            case 6:
                return m36967I1(i3 * i4, 4);
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: E1 */
    private static Point m36964E1(MediaCodecInfo mediaCodecInfo, Format format) {
        int i3 = format.f38953t;
        int i4 = format.f38952s;
        boolean z2 = i3 > i4;
        int i5 = z2 ? i3 : i4;
        if (z2) {
            i3 = i4;
        }
        float f3 = i3 / i5;
        for (int i6 : f43694r1) {
            int i7 = (int) (i6 * f3);
            if (i6 <= i5 || i7 <= i3) {
                break;
            }
            if (Util.f39943a >= 21) {
                int i8 = z2 ? i7 : i6;
                if (!z2) {
                    i6 = i7;
                }
                Point pointM35482b = mediaCodecInfo.m35482b(i8, i6);
                float f4 = format.f38954u;
                if (pointM35482b != null && mediaCodecInfo.m35491v(pointM35482b.x, pointM35482b.y, f4)) {
                    return pointM35482b;
                }
            } else {
                try {
                    int iM33005k = Util.m33005k(i6, 16) * 16;
                    int iM33005k2 = Util.m33005k(i7, 16) * 16;
                    if (iM33005k * iM33005k2 <= MediaCodecUtil.m35582P()) {
                        int i9 = z2 ? iM33005k2 : iM33005k;
                        if (!z2) {
                            iM33005k = iM33005k2;
                        }
                        return new Point(i9, iM33005k);
                    }
                } catch (MediaCodecUtil.DecoderQueryException unused) {
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: G1 */
    private static List m36965G1(Context context, MediaCodecSelector mediaCodecSelector, Format format, boolean z2, boolean z3) {
        String str = format.f38947n;
        if (str == null) {
            return ImmutableList.m80208z();
        }
        if (Util.f39943a >= 26 && "video/dolby-vision".equals(str) && !Api26.m37017a(context)) {
            List listM35600n = MediaCodecUtil.m35600n(mediaCodecSelector, format, z2, z3);
            if (!listM35600n.isEmpty()) {
                return listM35600n;
            }
        }
        return MediaCodecUtil.m35608v(mediaCodecSelector, format, z2, z3);
    }

    /* JADX INFO: renamed from: H1 */
    protected static int m36966H1(MediaCodecInfo mediaCodecInfo, Format format) {
        if (format.f38948o == -1) {
            return m36963D1(mediaCodecInfo, format);
        }
        int size = format.f38949p.size();
        int length = 0;
        for (int i3 = 0; i3 < size; i3++) {
            length += ((byte[]) format.f38949p.get(i3)).length;
        }
        return format.f38948o + length;
    }

    /* JADX INFO: renamed from: I1 */
    private static int m36967I1(int i3, int i4) {
        return (i3 * 3) / (i4 * 2);
    }

    /* JADX INFO: renamed from: K1 */
    private static boolean m36968K1(long j3) {
        return j3 < -30000;
    }

    /* JADX INFO: renamed from: L1 */
    private static boolean m36969L1(long j3) {
        return j3 < -500000;
    }

    /* JADX INFO: renamed from: M1 */
    private void m36970M1(int i3) {
        MediaCodecAdapter mediaCodecAdapterM35552k0;
        this.f43711W0 = Math.min(this.f43711W0, i3);
        if (Util.f39943a < 23 || !this.f43727m1 || (mediaCodecAdapterM35552k0 = m35552k0()) == null) {
            return;
        }
        this.f43729o1 = new OnFrameRenderedListenerV23(mediaCodecAdapterM35552k0);
    }

    /* JADX INFO: renamed from: O1 */
    private void m36971O1() {
        if (this.f43715a1 > 0) {
            long jElapsedRealtime = m33454r().elapsedRealtime();
            this.f43700L0.m37089n(this.f43715a1, jElapsedRealtime - this.f43714Z0);
            this.f43715a1 = 0;
            this.f43714Z0 = jElapsedRealtime;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P1 */
    public void m36972P1() {
        Surface surface = this.f43707S0;
        if (surface == null || this.f43711W0 == 3) {
            return;
        }
        this.f43711W0 = 3;
        this.f43700L0.m37082A(surface);
        this.f43709U0 = true;
    }

    /* JADX INFO: renamed from: Q1 */
    private void m36973Q1() {
        int i3 = this.f43721g1;
        if (i3 != 0) {
            this.f43700L0.m37083B(this.f43720f1, i3);
            this.f43720f1 = 0L;
            this.f43721g1 = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R1 */
    public void m36974R1(VideoSize videoSize) {
        if (videoSize.equals(VideoSize.f39645g) || videoSize.equals(this.f43724j1)) {
            return;
        }
        this.f43724j1 = videoSize;
        this.f43700L0.m37085D(videoSize);
    }

    /* JADX INFO: renamed from: S1 */
    private void m36975S1() {
        Surface surface = this.f43707S0;
        if (surface == null || !this.f43709U0) {
            return;
        }
        this.f43700L0.m37082A(surface);
    }

    /* JADX INFO: renamed from: T1 */
    private void m36976T1() {
        VideoSize videoSize = this.f43724j1;
        if (videoSize != null) {
            this.f43700L0.m37085D(videoSize);
        }
    }

    /* JADX INFO: renamed from: U1 */
    private void m36977U1(MediaFormat mediaFormat) {
        VideoSink videoSink = this.f43731q1;
        if (videoSink == null || videoSink.mo36900e()) {
            return;
        }
        mediaFormat.setInteger("allow-frame-drop", 0);
    }

    /* JADX INFO: renamed from: V1 */
    private void m36978V1(long j3, long j4, Format format) {
        VideoFrameMetadataListener videoFrameMetadataListener = this.f43730p1;
        if (videoFrameMetadataListener != null) {
            videoFrameMetadataListener.mo33690d(j3, j4, format, m35556o0());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X1 */
    public void m36979X1() {
        m35547f1();
    }

    /* JADX INFO: renamed from: Y1 */
    private void m36980Y1() {
        Surface surface = this.f43707S0;
        PlaceholderSurface placeholderSurface = this.f43708T0;
        if (surface == placeholderSurface) {
            this.f43707S0 = null;
        }
        if (placeholderSurface != null) {
            placeholderSurface.release();
            this.f43708T0 = null;
        }
    }

    /* JADX INFO: renamed from: a2 */
    private void m36981a2(MediaCodecAdapter mediaCodecAdapter, int i3, long j3, long j4) {
        if (Util.f39943a >= 21) {
            m37001b2(mediaCodecAdapter, i3, j3, j4);
        } else {
            m37000Z1(mediaCodecAdapter, i3, j3);
        }
    }

    /* JADX INFO: renamed from: c2 */
    private static void m36982c2(MediaCodecAdapter mediaCodecAdapter, byte[] bArr) {
        Bundle bundle = new Bundle();
        bundle.putByteArray("hdr10-plus-info", bArr);
        mediaCodecAdapter.mo35399b(bundle);
    }

    /* JADX INFO: renamed from: d2 */
    private void m36983d2() {
        this.f43713Y0 = this.f43701M0 > 0 ? m33454r().elapsedRealtime() + this.f43701M0 : C16907C.TIME_UNSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.media3.exoplayer.video.VideoFrameReleaseHelper] */
    /* JADX WARN: Type inference failed for: r0v8, types: [androidx.media3.exoplayer.video.VideoSinkProvider] */
    /* JADX WARN: Type inference failed for: r5v0, types: [androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.video.MediaCodecVideoRenderer] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [android.view.Surface] */
    /* JADX WARN: Type inference failed for: r6v8, types: [androidx.media3.exoplayer.video.PlaceholderSurface] */
    /* JADX WARN: Type inference failed for: r6v9 */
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
    /* JADX INFO: renamed from: e2 */
    private void m36984e2(Object obj) throws ExoPlaybackException {
        ?? M37023c = obj instanceof Surface ? (Surface) obj : 0;
        if (M37023c == 0) {
            PlaceholderSurface placeholderSurface = this.f43708T0;
            if (placeholderSurface != null) {
                M37023c = placeholderSurface;
            } else {
                MediaCodecInfo mediaCodecInfoM35554l0 = m35554l0();
                if (mediaCodecInfoM35554l0 != null && m36986l2(mediaCodecInfoM35554l0)) {
                    M37023c = PlaceholderSurface.m37023c(this.f43697I0, mediaCodecInfoM35554l0.f42178g);
                    this.f43708T0 = M37023c;
                }
            }
        }
        if (this.f43707S0 == M37023c) {
            if (M37023c == 0 || M37023c == this.f43708T0) {
                return;
            }
            m36976T1();
            m36975S1();
            return;
        }
        this.f43707S0 = M37023c;
        this.f43698J0.m37046m(M37023c);
        this.f43709U0 = false;
        int state = getState();
        MediaCodecAdapter mediaCodecAdapterM35552k0 = m35552k0();
        if (mediaCodecAdapterM35552k0 != null && !this.f43699K0.isInitialized()) {
            if (Util.f39943a < 23 || M37023c == 0 || this.f43705Q0) {
                m35543X0();
                m35539G0();
            } else {
                m37002f2(mediaCodecAdapterM35552k0, M37023c);
            }
        }
        if (M37023c == 0 || M37023c == this.f43708T0) {
            this.f43724j1 = null;
            m36970M1(1);
            if (this.f43699K0.isInitialized()) {
                this.f43699K0.mo36886f();
                return;
            }
            return;
        }
        m36976T1();
        m36970M1(1);
        if (state == 2) {
            m36983d2();
        }
        if (this.f43699K0.isInitialized()) {
            this.f43699K0.mo36883c(M37023c, Size.f39927c);
        }
    }

    /* JADX INFO: renamed from: i2 */
    private boolean m36985i2(long j3, long j4) {
        if (this.f43713Y0 != C16907C.TIME_UNSET) {
            return false;
        }
        boolean z2 = getState() == 2;
        int i3 = this.f43711W0;
        if (i3 == 0) {
            return z2;
        }
        if (i3 == 1) {
            return true;
        }
        if (i3 == 2) {
            return j3 >= m35559s0();
        }
        if (i3 == 3) {
            return z2 && m37006j2(j4, Util.m32936G0(m33454r().elapsedRealtime()) - this.f43719e1);
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: l2 */
    private boolean m36986l2(MediaCodecInfo mediaCodecInfo) {
        return Util.f39943a >= 23 && !this.f43727m1 && !m37014y1(mediaCodecInfo.f42172a) && (!mediaCodecInfo.f42178g || PlaceholderSurface.m37022b(this.f43697I0));
    }

    /* JADX INFO: renamed from: w1 */
    private static long m36992w1(long j3, long j4, long j5, boolean z2, float f3, Clock clock) {
        long j6 = (long) ((j5 - j3) / ((double) f3));
        return z2 ? j6 - (Util.m32936G0(clock.elapsedRealtime()) - j4) : j6;
    }

    /* JADX INFO: renamed from: x1 */
    private static boolean m36993x1() {
        return Util.f39943a >= 21;
    }

    /* JADX INFO: renamed from: z1 */
    private static void m36994z1(MediaFormat mediaFormat, int i3) {
        mediaFormat.setFeatureEnabled("tunneled-playback", true);
        mediaFormat.setInteger("audio-session-id", i3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: A */
    protected void mo33432A(boolean z2, boolean z3) {
        super.mo33432A(z2, z3);
        boolean z4 = m33455s().f40804b;
        Assertions.m32646g((z4 && this.f43728n1 == 0) ? false : true);
        if (this.f43727m1 != z4) {
            this.f43727m1 = z4;
            m35543X0();
        }
        this.f43700L0.m37090o(this.f42191D0);
        this.f43711W0 = z3 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: B */
    protected void mo33433B(long j3, boolean z2) throws ExoPlaybackException {
        VideoSink videoSink = this.f43731q1;
        if (videoSink != null) {
            videoSink.flush();
        }
        super.mo33433B(j3, z2);
        if (this.f43699K0.isInitialized()) {
            this.f43699K0.mo36887g(m35558r0());
        }
        m36970M1(1);
        this.f43698J0.m37043j();
        this.f43718d1 = C16907C.TIME_UNSET;
        this.f43712X0 = C16907C.TIME_UNSET;
        this.f43716b1 = 0;
        if (z2) {
            m36983d2();
        } else {
            this.f43713Y0 = C16907C.TIME_UNSET;
        }
    }

    /* JADX INFO: renamed from: B1 */
    protected void m36995B1(MediaCodecAdapter mediaCodecAdapter, int i3, long j3) {
        TraceUtil.m32914a("dropVideoBuffer");
        mediaCodecAdapter.mo35402e(i3, false);
        TraceUtil.m32916c();
        m37011n2(0, 1);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: C */
    protected void mo33434C() {
        super.mo33434C();
        if (this.f43699K0.isInitialized()) {
            this.f43699K0.release();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: E */
    protected void mo33436E() {
        try {
            super.mo33436E();
        } finally {
            this.f43726l1 = false;
            if (this.f43708T0 != null) {
                m36980Y1();
            }
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: F */
    protected void mo33437F() {
        super.mo33437F();
        this.f43715a1 = 0;
        long jElapsedRealtime = m33454r().elapsedRealtime();
        this.f43714Z0 = jElapsedRealtime;
        this.f43719e1 = Util.m32936G0(jElapsedRealtime);
        this.f43720f1 = 0L;
        this.f43721g1 = 0;
        this.f43698J0.m37044k();
    }

    /* JADX INFO: renamed from: F1 */
    protected CodecMaxValues m36996F1(MediaCodecInfo mediaCodecInfo, Format format, Format[] formatArr) {
        int iM36963D1;
        int iMax = format.f38952s;
        int iMax2 = format.f38953t;
        int iM36966H1 = m36966H1(mediaCodecInfo, format);
        if (formatArr.length == 1) {
            if (iM36966H1 != -1 && (iM36963D1 = m36963D1(mediaCodecInfo, format)) != -1) {
                iM36966H1 = Math.min((int) (iM36966H1 * 1.5f), iM36963D1);
            }
            return new CodecMaxValues(iMax, iMax2, iM36966H1);
        }
        int length = formatArr.length;
        boolean z2 = false;
        for (int i3 = 0; i3 < length; i3++) {
            Format formatM31882H = formatArr[i3];
            if (format.f38959z != null && formatM31882H.f38959z == null) {
                formatM31882H = formatM31882H.m31843b().m31887M(format.f38959z).m31882H();
            }
            if (mediaCodecInfo.m35483e(format, formatM31882H).f40412d != 0) {
                int i4 = formatM31882H.f38952s;
                z2 |= i4 == -1 || formatM31882H.f38953t == -1;
                iMax = Math.max(iMax, i4);
                iMax2 = Math.max(iMax2, formatM31882H.f38953t);
                iM36966H1 = Math.max(iM36966H1, m36966H1(mediaCodecInfo, formatM31882H));
            }
        }
        if (z2) {
            Log.m32767i("MediaCodecVideoRenderer", "Resolutions unknown. Codec max resolution: " + iMax + "x" + iMax2);
            Point pointM36964E1 = m36964E1(mediaCodecInfo, format);
            if (pointM36964E1 != null) {
                iMax = Math.max(iMax, pointM36964E1.x);
                iMax2 = Math.max(iMax2, pointM36964E1.y);
                iM36966H1 = Math.max(iM36966H1, m36963D1(mediaCodecInfo, format.m31843b().m31916p0(iMax).m31895U(iMax2).m31882H()));
                Log.m32767i("MediaCodecVideoRenderer", "Codec max resolution adjusted to: " + iMax + "x" + iMax2);
            }
        }
        return new CodecMaxValues(iMax, iMax2, iM36966H1);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: G */
    protected void mo33438G() {
        this.f43713Y0 = C16907C.TIME_UNSET;
        m36971O1();
        m36973Q1();
        this.f43698J0.m37045l();
        super.mo33438G();
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: I0 */
    protected void mo34775I0(Exception exc) {
        Log.m32762d("MediaCodecVideoRenderer", "Video codec error", exc);
        this.f43700L0.m37084C(exc);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: J0 */
    protected void mo34776J0(String str, MediaCodecAdapter.Configuration configuration, long j3, long j4) {
        this.f43700L0.m37086k(str, j3, j4);
        this.f43705Q0 = m37014y1(str);
        this.f43706R0 = ((MediaCodecInfo) Assertions.m32644e(m35554l0())).m35489o();
        if (Util.f39943a < 23 || !this.f43727m1) {
            return;
        }
        this.f43729o1 = new OnFrameRenderedListenerV23((MediaCodecAdapter) Assertions.m32644e(m35552k0()));
    }

    /* JADX INFO: renamed from: J1 */
    protected MediaFormat m36997J1(Format format, String str, CodecMaxValues codecMaxValues, float f3, boolean z2, int i3) {
        Pair pairM35604r;
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString("mime", str);
        mediaFormat.setInteger("width", format.f38952s);
        mediaFormat.setInteger("height", format.f38953t);
        MediaFormatUtil.m32794l(mediaFormat, format.f38949p);
        MediaFormatUtil.m32792j(mediaFormat, "frame-rate", format.f38954u);
        MediaFormatUtil.m32793k(mediaFormat, "rotation-degrees", format.f38955v);
        MediaFormatUtil.m32791i(mediaFormat, format.f38959z);
        if ("video/dolby-vision".equals(format.f38947n) && (pairM35604r = MediaCodecUtil.m35604r(format)) != null) {
            MediaFormatUtil.m32793k(mediaFormat, Scopes.PROFILE, ((Integer) pairM35604r.first).intValue());
        }
        mediaFormat.setInteger("max-width", codecMaxValues.f43733a);
        mediaFormat.setInteger("max-height", codecMaxValues.f43734b);
        MediaFormatUtil.m32793k(mediaFormat, "max-input-size", codecMaxValues.f43735c);
        if (Util.f39943a >= 23) {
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
            m36994z1(mediaFormat, i3);
        }
        return mediaFormat;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: K0 */
    protected void mo34777K0(String str) {
        this.f43700L0.m37087l(str);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: L0 */
    protected DecoderReuseEvaluation mo34778L0(FormatHolder formatHolder) throws ExoPlaybackException {
        DecoderReuseEvaluation decoderReuseEvaluationMo34778L0 = super.mo34778L0(formatHolder);
        this.f43700L0.m37091p((Format) Assertions.m32644e(formatHolder.f40669b), decoderReuseEvaluationMo34778L0);
        return decoderReuseEvaluationMo34778L0;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: M0 */
    protected void mo34779M0(Format format, MediaFormat mediaFormat) {
        int integer;
        int i3;
        MediaCodecAdapter mediaCodecAdapterM35552k0 = m35552k0();
        if (mediaCodecAdapterM35552k0 != null) {
            mediaCodecAdapterM35552k0.setVideoScalingMode(this.f43710V0);
        }
        int i4 = 0;
        if (this.f43727m1) {
            i3 = format.f38952s;
            integer = format.f38953t;
        } else {
            Assertions.m32644e(mediaFormat);
            boolean z2 = mediaFormat.containsKey("crop-right") && mediaFormat.containsKey("crop-left") && mediaFormat.containsKey("crop-bottom") && mediaFormat.containsKey("crop-top");
            int integer2 = z2 ? (mediaFormat.getInteger("crop-right") - mediaFormat.getInteger("crop-left")) + 1 : mediaFormat.getInteger("width");
            integer = z2 ? (mediaFormat.getInteger("crop-bottom") - mediaFormat.getInteger("crop-top")) + 1 : mediaFormat.getInteger("height");
            i3 = integer2;
        }
        float f3 = format.f38956w;
        if (m36993x1()) {
            int i5 = format.f38955v;
            if (i5 == 90 || i5 == 270) {
                f3 = 1.0f / f3;
                int i6 = integer;
                integer = i3;
                i3 = i6;
            }
        } else if (this.f43731q1 == null) {
            i4 = format.f38955v;
        }
        this.f43723i1 = new VideoSize(i3, integer, i4, f3);
        this.f43698J0.m37040g(format.f38954u);
        VideoSink videoSink = this.f43731q1;
        if (videoSink != null) {
            videoSink.mo36899d(1, format.m31843b().m31916p0(i3).m31895U(integer).m31908h0(i4).m31905e0(f3).m31882H());
        }
    }

    /* JADX INFO: renamed from: N1 */
    protected boolean m36998N1(long j3, boolean z2) throws ExoPlaybackException {
        int iM33442L = m33442L(j3);
        if (iM33442L == 0) {
            return false;
        }
        if (z2) {
            DecoderCounters decoderCounters = this.f42191D0;
            decoderCounters.f40400d += iM33442L;
            decoderCounters.f40402f += this.f43717c1;
        } else {
            this.f42191D0.f40406j++;
            m37011n2(iM33442L, this.f43717c1);
        }
        m35549h0();
        VideoSink videoSink = this.f43731q1;
        if (videoSink != null) {
            videoSink.flush();
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: O */
    protected DecoderReuseEvaluation mo34781O(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        DecoderReuseEvaluation decoderReuseEvaluationM35483e = mediaCodecInfo.m35483e(format, format2);
        int i3 = decoderReuseEvaluationM35483e.f40413e;
        CodecMaxValues codecMaxValues = (CodecMaxValues) Assertions.m32644e(this.f43704P0);
        if (format2.f38952s > codecMaxValues.f43733a || format2.f38953t > codecMaxValues.f43734b) {
            i3 |= 256;
        }
        if (m36966H1(mediaCodecInfo, format2) > codecMaxValues.f43735c) {
            i3 |= 64;
        }
        int i4 = i3;
        return new DecoderReuseEvaluation(mediaCodecInfo.f42172a, format, format2, i4 != 0 ? 0 : decoderReuseEvaluationM35483e.f40412d, i4);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: O0 */
    protected void mo35540O0(long j3) {
        super.mo35540O0(j3);
        if (this.f43727m1) {
            return;
        }
        this.f43717c1--;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: P0 */
    protected void mo34782P0() {
        super.mo34782P0();
        m36970M1(2);
        if (this.f43699K0.isInitialized()) {
            this.f43699K0.mo36887g(m35558r0());
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: Q0 */
    protected void mo35541Q0(DecoderInputBuffer decoderInputBuffer) {
        boolean z2 = this.f43727m1;
        if (!z2) {
            this.f43717c1++;
        }
        if (Util.f39943a >= 23 || !z2) {
            return;
        }
        m36999W1(decoderInputBuffer.f40327h);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: R0 */
    protected void mo35542R0(Format format) throws ExoPlaybackException {
        if (this.f43725k1 && !this.f43726l1 && !this.f43699K0.isInitialized()) {
            try {
                this.f43699K0.mo36882b(format);
                this.f43699K0.mo36887g(m35558r0());
                VideoFrameMetadataListener videoFrameMetadataListener = this.f43730p1;
                if (videoFrameMetadataListener != null) {
                    this.f43699K0.mo36881a(videoFrameMetadataListener);
                }
            } catch (VideoSink.VideoSinkException e3) {
                throw m33452p(e3, format, GamesStatusCodes.STATUS_REAL_TIME_CONNECTION_FAILED);
            }
        }
        if (this.f43731q1 == null && this.f43699K0.isInitialized()) {
            VideoSink videoSinkMo36884d = this.f43699K0.mo36884d();
            this.f43731q1 = videoSinkMo36884d;
            videoSinkMo36884d.mo36898c(new VideoSink.Listener() { // from class: androidx.media3.exoplayer.video.MediaCodecVideoRenderer.1
                @Override // androidx.media3.exoplayer.video.VideoSink.Listener
                /* JADX INFO: renamed from: a */
                public void mo37015a(VideoSink videoSink) {
                    MediaCodecVideoRenderer.this.m36972P1();
                }

                @Override // androidx.media3.exoplayer.video.VideoSink.Listener
                /* JADX INFO: renamed from: b */
                public void mo37016b(VideoSink videoSink, VideoSize videoSize) {
                    MediaCodecVideoRenderer.this.m36974R1(videoSize);
                }
            }, MoreExecutors.m82163a());
        }
        this.f43726l1 = true;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: T0 */
    protected boolean mo34783T0(long j3, long j4, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, Format format) {
        Assertions.m32644e(mediaCodecAdapter);
        if (this.f43712X0 == C16907C.TIME_UNSET) {
            this.f43712X0 = j3;
        }
        if (j5 != this.f43718d1) {
            if (this.f43731q1 == null) {
                this.f43698J0.m37041h(j5);
            }
            this.f43718d1 = j5;
        }
        long jM35558r0 = j5 - m35558r0();
        if (z2 && !z3) {
            m37009m2(mediaCodecAdapter, i3, jM35558r0);
            return true;
        }
        boolean z4 = getState() == 2;
        long jM36992w1 = m36992w1(j3, j4, j5, z4, m35560t0(), m33454r());
        if (this.f43707S0 == this.f43708T0) {
            if (!m36968K1(jM36992w1)) {
                return false;
            }
            m37009m2(mediaCodecAdapter, i3, jM35558r0);
            m37013o2(jM36992w1);
            return true;
        }
        VideoSink videoSink = this.f43731q1;
        if (videoSink != null) {
            videoSink.render(j3, j4);
            long jMo36897b = this.f43731q1.mo36897b(jM35558r0, z3);
            if (jMo36897b == C16907C.TIME_UNSET) {
                return false;
            }
            m36981a2(mediaCodecAdapter, i3, jM35558r0, jMo36897b);
            return true;
        }
        if (m36985i2(j3, jM36992w1)) {
            long jNanoTime = m33454r().nanoTime();
            m36978V1(jM35558r0, jNanoTime, format);
            m36981a2(mediaCodecAdapter, i3, jM35558r0, jNanoTime);
            m37013o2(jM36992w1);
            return true;
        }
        if (z4 && j3 != this.f43712X0) {
            long jNanoTime2 = m33454r().nanoTime();
            long jM37039b = this.f43698J0.m37039b((jM36992w1 * 1000) + jNanoTime2);
            long j6 = (jM37039b - jNanoTime2) / 1000;
            boolean z5 = this.f43713Y0 != C16907C.TIME_UNSET;
            if (m37003g2(j6, j4, z3) && m36998N1(j3, z5)) {
                return false;
            }
            if (m37005h2(j6, j4, z3)) {
                if (z5) {
                    m37009m2(mediaCodecAdapter, i3, jM35558r0);
                } else {
                    m36995B1(mediaCodecAdapter, i3, jM35558r0);
                }
                m37013o2(j6);
                return true;
            }
            if (Util.f39943a >= 21) {
                if (j6 < 50000) {
                    if (m37007k2() && jM37039b == this.f43722h1) {
                        m37009m2(mediaCodecAdapter, i3, jM35558r0);
                    } else {
                        m36978V1(jM35558r0, jM37039b, format);
                        m37001b2(mediaCodecAdapter, i3, jM35558r0, jM37039b);
                    }
                    m37013o2(j6);
                    this.f43722h1 = jM37039b;
                    return true;
                }
            } else if (j6 < 30000) {
                if (j6 > 11000) {
                    try {
                        Thread.sleep((j6 - 10000) / 1000);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return false;
                    }
                }
                m36978V1(jM35558r0, jM37039b, format);
                m37000Z1(mediaCodecAdapter, i3, jM35558r0);
                m37013o2(j6);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: W1 */
    protected void m36999W1(long j3) {
        m35557q1(j3);
        m36974R1(this.f43723i1);
        this.f42191D0.f40401e++;
        m36972P1();
        mo35540O0(j3);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: Y */
    protected MediaCodecDecoderException mo35544Y(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecVideoDecoderException(th, mediaCodecInfo, this.f43707S0);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: Z0 */
    protected void mo35545Z0() {
        super.mo35545Z0();
        this.f43717c1 = 0;
    }

    /* JADX INFO: renamed from: Z1 */
    protected void m37000Z1(MediaCodecAdapter mediaCodecAdapter, int i3, long j3) {
        TraceUtil.m32914a("releaseOutputBuffer");
        mediaCodecAdapter.mo35402e(i3, true);
        TraceUtil.m32916c();
        this.f42191D0.f40401e++;
        this.f43716b1 = 0;
        if (this.f43731q1 == null) {
            this.f43719e1 = Util.m32936G0(m33454r().elapsedRealtime());
            m36974R1(this.f43723i1);
            m36972P1();
        }
    }

    /* JADX INFO: renamed from: b2 */
    protected void m37001b2(MediaCodecAdapter mediaCodecAdapter, int i3, long j3, long j4) {
        TraceUtil.m32914a("releaseOutputBuffer");
        mediaCodecAdapter.mo35400c(i3, j4);
        TraceUtil.m32916c();
        this.f42191D0.f40401e++;
        this.f43716b1 = 0;
        if (this.f43731q1 == null) {
            this.f43719e1 = Util.m32936G0(m33454r().elapsedRealtime());
            m36974R1(this.f43723i1);
            m36972P1();
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: e */
    public void mo33445e(float f3, float f4) throws ExoPlaybackException {
        super.mo33445e(f3, f4);
        this.f43698J0.m37042i(f3);
        VideoSink videoSink = this.f43731q1;
        if (videoSink != null) {
            videoSink.setPlaybackSpeed(f3);
        }
    }

    /* JADX INFO: renamed from: f2 */
    protected void m37002f2(MediaCodecAdapter mediaCodecAdapter, Surface surface) {
        mediaCodecAdapter.mo35405h(surface);
    }

    /* JADX INFO: renamed from: g2 */
    protected boolean m37003g2(long j3, long j4, boolean z2) {
        return m36969L1(j3) && !z2;
    }

    @Override // androidx.media3.exoplayer.Renderer, androidx.media3.exoplayer.RendererCapabilities
    public String getName() {
        return "MediaCodecVideoRenderer";
    }

    @Override // androidx.media3.exoplayer.video.VideoSink.RenderControl
    /* JADX INFO: renamed from: h */
    public long mo37004h(long j3, long j4, long j5, float f3) {
        long jM36992w1 = m36992w1(j4, j5, j3, getState() == 2, f3, m33454r());
        if (m36968K1(jM36992w1)) {
            return -2L;
        }
        if (m36985i2(j4, jM36992w1)) {
            return -1L;
        }
        if (getState() != 2 || j4 == this.f43712X0 || jM36992w1 > 50000) {
            return -3L;
        }
        return this.f43698J0.m37039b(m33454r().nanoTime() + (jM36992w1 * 1000));
    }

    /* JADX INFO: renamed from: h2 */
    protected boolean m37005h2(long j3, long j4, boolean z2) {
        return m36968K1(j3) && !z2;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.PlayerMessage.Target
    public void handleMessage(int i3, Object obj) throws ExoPlaybackException {
        Surface surface;
        if (i3 == 1) {
            m36984e2(obj);
            return;
        }
        if (i3 == 7) {
            VideoFrameMetadataListener videoFrameMetadataListener = (VideoFrameMetadataListener) Assertions.m32644e(obj);
            this.f43730p1 = videoFrameMetadataListener;
            this.f43699K0.mo36881a(videoFrameMetadataListener);
            return;
        }
        if (i3 == 10) {
            int iIntValue = ((Integer) Assertions.m32644e(obj)).intValue();
            if (this.f43728n1 != iIntValue) {
                this.f43728n1 = iIntValue;
                if (this.f43727m1) {
                    m35543X0();
                    return;
                }
                return;
            }
            return;
        }
        if (i3 == 4) {
            this.f43710V0 = ((Integer) Assertions.m32644e(obj)).intValue();
            MediaCodecAdapter mediaCodecAdapterM35552k0 = m35552k0();
            if (mediaCodecAdapterM35552k0 != null) {
                mediaCodecAdapterM35552k0.setVideoScalingMode(this.f43710V0);
                return;
            }
            return;
        }
        if (i3 == 5) {
            this.f43698J0.m37047o(((Integer) Assertions.m32644e(obj)).intValue());
            return;
        }
        if (i3 == 13) {
            this.f43699K0.mo36885e((List) Assertions.m32644e(obj));
            this.f43725k1 = true;
        } else {
            if (i3 != 14) {
                super.handleMessage(i3, obj);
                return;
            }
            Size size = (Size) Assertions.m32644e(obj);
            if (!this.f43699K0.isInitialized() || size.m32883b() == 0 || size.m32882a() == 0 || (surface = this.f43707S0) == null) {
                return;
            }
            this.f43699K0.mo36883c(surface, size);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public boolean isEnded() {
        VideoSink videoSink;
        return super.isEnded() && ((videoSink = this.f43731q1) == null || videoSink.isEnded());
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        VideoSink videoSink;
        PlaceholderSurface placeholderSurface;
        if (super.isReady() && (((videoSink = this.f43731q1) == null || videoSink.isReady()) && (this.f43711W0 == 3 || (((placeholderSurface = this.f43708T0) != null && this.f43707S0 == placeholderSurface) || m35552k0() == null || this.f43727m1)))) {
            this.f43713Y0 = C16907C.TIME_UNSET;
            return true;
        }
        if (this.f43713Y0 == C16907C.TIME_UNSET) {
            return false;
        }
        if (m33454r().elapsedRealtime() < this.f43713Y0) {
            return true;
        }
        this.f43713Y0 = C16907C.TIME_UNSET;
        return false;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: j */
    public void mo33449j() {
        if (this.f43711W0 == 0) {
            this.f43711W0 = 1;
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: j1 */
    protected boolean mo35551j1(MediaCodecInfo mediaCodecInfo) {
        return this.f43707S0 != null || m36986l2(mediaCodecInfo);
    }

    /* JADX INFO: renamed from: j2 */
    protected boolean m37006j2(long j3, long j4) {
        return m36968K1(j3) && j4 > 100000;
    }

    /* JADX INFO: renamed from: k2 */
    protected boolean m37007k2() {
        return true;
    }

    @Override // androidx.media3.exoplayer.video.VideoSink.RenderControl
    /* JADX INFO: renamed from: m */
    public void mo37008m() {
        this.f43719e1 = Util.m32936G0(m33454r().elapsedRealtime());
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: m0 */
    protected boolean mo35555m0() {
        return this.f43727m1 && Util.f39943a < 23;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: m1 */
    protected int mo34786m1(MediaCodecSelector mediaCodecSelector, Format format) {
        boolean z2;
        int i3 = 0;
        if (!androidx.media3.common.MimeTypes.m32130r(format.f38947n)) {
            return AbstractC2909r1.m35802c(0);
        }
        boolean z3 = format.f38950q != null;
        List listM36965G1 = m36965G1(this.f43697I0, mediaCodecSelector, format, z3, false);
        if (z3 && listM36965G1.isEmpty()) {
            listM36965G1 = m36965G1(this.f43697I0, mediaCodecSelector, format, false, false);
        }
        if (listM36965G1.isEmpty()) {
            return AbstractC2909r1.m35802c(1);
        }
        if (!MediaCodecRenderer.m35529n1(format)) {
            return AbstractC2909r1.m35802c(2);
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) listM36965G1.get(0);
        boolean zM35488n = mediaCodecInfo.m35488n(format);
        if (!zM35488n) {
            int i4 = 1;
            while (true) {
                if (i4 >= listM36965G1.size()) {
                    z2 = true;
                    break;
                }
                MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) listM36965G1.get(i4);
                if (mediaCodecInfo2.m35488n(format)) {
                    mediaCodecInfo = mediaCodecInfo2;
                    z2 = false;
                    zM35488n = true;
                    break;
                }
                i4++;
            }
        } else {
            z2 = true;
            break;
        }
        int i5 = zM35488n ? 4 : 3;
        int i6 = mediaCodecInfo.m35490q(format) ? 16 : 8;
        int i7 = mediaCodecInfo.f42179h ? 64 : 0;
        int i8 = z2 ? 128 : 0;
        if (Util.f39943a >= 26 && "video/dolby-vision".equals(format.f38947n) && !Api26.m37017a(this.f43697I0)) {
            i8 = 256;
        }
        if (zM35488n) {
            List listM36965G2 = m36965G1(this.f43697I0, mediaCodecSelector, format, z3, true);
            if (!listM36965G2.isEmpty()) {
                MediaCodecInfo mediaCodecInfo3 = (MediaCodecInfo) MediaCodecUtil.m35609w(listM36965G2, format).get(0);
                if (mediaCodecInfo3.m35488n(format) && mediaCodecInfo3.m35490q(format)) {
                    i3 = 32;
                }
            }
        }
        return AbstractC2909r1.m35805f(i5, i6, i3, i7, i8);
    }

    /* JADX INFO: renamed from: m2 */
    protected void m37009m2(MediaCodecAdapter mediaCodecAdapter, int i3, long j3) {
        TraceUtil.m32914a("skipVideoBuffer");
        mediaCodecAdapter.mo35402e(i3, false);
        TraceUtil.m32916c();
        this.f42191D0.f40402f++;
    }

    @Override // androidx.media3.exoplayer.video.VideoSink.RenderControl
    /* JADX INFO: renamed from: n */
    public void mo37010n() {
        m37011n2(0, 1);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: n0 */
    protected float mo34787n0(float f3, Format format, Format[] formatArr) {
        float fMax = -1.0f;
        for (Format format2 : formatArr) {
            float f4 = format2.f38954u;
            if (f4 != -1.0f) {
                fMax = Math.max(fMax, f4);
            }
        }
        if (fMax == -1.0f) {
            return -1.0f;
        }
        return fMax * f3;
    }

    /* JADX INFO: renamed from: n2 */
    protected void m37011n2(int i3, int i4) {
        DecoderCounters decoderCounters = this.f42191D0;
        decoderCounters.f40404h += i3;
        int i5 = i3 + i4;
        decoderCounters.f40403g += i5;
        this.f43715a1 += i5;
        int i6 = this.f43716b1 + i5;
        this.f43716b1 = i6;
        decoderCounters.f40405i = Math.max(i6, decoderCounters.f40405i);
        int i7 = this.f43702N0;
        if (i7 <= 0 || this.f43715a1 < i7) {
            return;
        }
        m36971O1();
    }

    @Override // androidx.media3.exoplayer.video.VideoSink.RenderControl
    /* JADX INFO: renamed from: o */
    public void mo37012o(long j3) {
        this.f43698J0.m37041h(j3);
    }

    /* JADX INFO: renamed from: o2 */
    protected void m37013o2(long j3) {
        this.f42191D0.m33464a(j3);
        this.f43720f1 += j3;
        this.f43721g1++;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: p0 */
    protected List mo34788p0(MediaCodecSelector mediaCodecSelector, Format format, boolean z2) {
        return MediaCodecUtil.m35609w(m36965G1(this.f43697I0, mediaCodecSelector, format, z2, this.f43727m1), format);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: q0 */
    protected MediaCodecAdapter.Configuration mo34789q0(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f3) {
        PlaceholderSurface placeholderSurface = this.f43708T0;
        if (placeholderSurface != null && placeholderSurface.f43741b != mediaCodecInfo.f42178g) {
            m36980Y1();
        }
        String str = mediaCodecInfo.f42174c;
        CodecMaxValues codecMaxValuesM36996F1 = m36996F1(mediaCodecInfo, format, m33460x());
        this.f43704P0 = codecMaxValuesM36996F1;
        MediaFormat mediaFormatM36997J1 = m36997J1(format, str, codecMaxValuesM36996F1, f3, this.f43703O0, this.f43727m1 ? this.f43728n1 : 0);
        if (this.f43707S0 == null) {
            if (!m36986l2(mediaCodecInfo)) {
                throw new IllegalStateException();
            }
            if (this.f43708T0 == null) {
                this.f43708T0 = PlaceholderSurface.m37023c(this.f43697I0, mediaCodecInfo.f42178g);
            }
            this.f43707S0 = this.f43708T0;
        }
        m36977U1(mediaFormatM36997J1);
        VideoSink videoSink = this.f43731q1;
        return MediaCodecAdapter.Configuration.m35459b(mediaCodecInfo, mediaFormatM36997J1, format, videoSink != null ? videoSink.mo36896a() : this.f43707S0, mediaCrypto);
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.Renderer
    public void render(long j3, long j4) throws ExoPlaybackException {
        super.render(j3, j4);
        VideoSink videoSink = this.f43731q1;
        if (videoSink != null) {
            videoSink.render(j3, j4);
        }
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer
    /* JADX INFO: renamed from: u0 */
    protected void mo34790u0(DecoderInputBuffer decoderInputBuffer) {
        if (this.f43706R0) {
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.m32644e(decoderInputBuffer.f40328i);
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
                        m36982c2((MediaCodecAdapter) Assertions.m32644e(m35552k0()), bArr);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: y1 */
    protected boolean m37014y1(String str) {
        if (str.startsWith("OMX.google")) {
            return false;
        }
        synchronized (MediaCodecVideoRenderer.class) {
            try {
                if (!f43695s1) {
                    f43696t1 = m36962C1();
                    f43695s1 = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f43696t1;
    }

    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecRenderer, androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: z */
    protected void mo33462z() {
        this.f43724j1 = null;
        m36970M1(0);
        this.f43709U0 = false;
        this.f43729o1 = null;
        try {
            super.mo33462z();
        } finally {
            this.f43700L0.m37088m(this.f42191D0);
            this.f43700L0.m37085D(VideoSize.f39645g);
        }
    }
}
