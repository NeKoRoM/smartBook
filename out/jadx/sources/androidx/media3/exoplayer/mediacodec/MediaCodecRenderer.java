package androidx.media3.exoplayer.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.common.C2433C;
import androidx.media3.common.Format;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.TimedValueQueue;
import androidx.media3.common.util.TraceUtil;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.container.NalUnitUtil;
import androidx.media3.decoder.CryptoConfig;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.BaseRenderer;
import androidx.media3.exoplayer.DecoderCounters;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.FormatHolder;
import androidx.media3.exoplayer.analytics.PlayerId;
import androidx.media3.exoplayer.audio.OggOpusAudioPacketizer;
import androidx.media3.exoplayer.drm.AbstractC2784i;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.FrameworkCryptoConfig;
import androidx.media3.exoplayer.source.MediaSource;
import androidx.media3.extractor.OpusUtil;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.gms.games.GamesStatusCodes;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public abstract class MediaCodecRenderer extends BaseRenderer {

    /* JADX INFO: renamed from: H0 */
    private static final byte[] f42183H0 = {0, 0, 1, 103, 66, -64, Ascii.f52493VT, -38, 37, -112, 0, 0, 1, 104, -50, Ascii.f52489SI, 19, 32, 0, 0, 1, 101, -120, -124, Ascii.f52480CR, -50, 113, Ascii.CAN, -96, 0, 47, -65, Ascii.f52483FS, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A */
    private final BatchBuffer f42184A;

    /* JADX INFO: renamed from: A0 */
    private boolean f42185A0;

    /* JADX INFO: renamed from: B */
    private final MediaCodec.BufferInfo f42186B;

    /* JADX INFO: renamed from: B0 */
    private boolean f42187B0;

    /* JADX INFO: renamed from: C */
    private final ArrayDeque f42188C;

    /* JADX INFO: renamed from: C0 */
    private ExoPlaybackException f42189C0;

    /* JADX INFO: renamed from: D */
    private final OggOpusAudioPacketizer f42190D;

    /* JADX INFO: renamed from: D0 */
    protected DecoderCounters f42191D0;

    /* JADX INFO: renamed from: E */
    private Format f42192E;

    /* JADX INFO: renamed from: E0 */
    private OutputStreamInfo f42193E0;

    /* JADX INFO: renamed from: F */
    private Format f42194F;

    /* JADX INFO: renamed from: F0 */
    private long f42195F0;

    /* JADX INFO: renamed from: G */
    private DrmSession f42196G;

    /* JADX INFO: renamed from: G0 */
    private boolean f42197G0;

    /* JADX INFO: renamed from: H */
    private DrmSession f42198H;

    /* JADX INFO: renamed from: I */
    private MediaCrypto f42199I;

    /* JADX INFO: renamed from: J */
    private boolean f42200J;

    /* JADX INFO: renamed from: K */
    private long f42201K;

    /* JADX INFO: renamed from: L */
    private float f42202L;

    /* JADX INFO: renamed from: M */
    private float f42203M;

    /* JADX INFO: renamed from: N */
    private MediaCodecAdapter f42204N;

    /* JADX INFO: renamed from: O */
    private Format f42205O;

    /* JADX INFO: renamed from: P */
    private MediaFormat f42206P;

    /* JADX INFO: renamed from: Q */
    private boolean f42207Q;

    /* JADX INFO: renamed from: R */
    private float f42208R;

    /* JADX INFO: renamed from: S */
    private ArrayDeque f42209S;

    /* JADX INFO: renamed from: T */
    private DecoderInitializationException f42210T;

    /* JADX INFO: renamed from: U */
    private MediaCodecInfo f42211U;

    /* JADX INFO: renamed from: V */
    private int f42212V;

    /* JADX INFO: renamed from: W */
    private boolean f42213W;

    /* JADX INFO: renamed from: X */
    private boolean f42214X;

    /* JADX INFO: renamed from: Y */
    private boolean f42215Y;

    /* JADX INFO: renamed from: Z */
    private boolean f42216Z;

    /* JADX INFO: renamed from: a0 */
    private boolean f42217a0;

    /* JADX INFO: renamed from: b0 */
    private boolean f42218b0;

    /* JADX INFO: renamed from: c0 */
    private boolean f42219c0;

    /* JADX INFO: renamed from: d0 */
    private boolean f42220d0;

    /* JADX INFO: renamed from: e0 */
    private boolean f42221e0;

    /* JADX INFO: renamed from: f0 */
    private boolean f42222f0;

    /* JADX INFO: renamed from: g0 */
    private long f42223g0;

    /* JADX INFO: renamed from: h0 */
    private int f42224h0;

    /* JADX INFO: renamed from: i0 */
    private int f42225i0;

    /* JADX INFO: renamed from: j0 */
    private ByteBuffer f42226j0;

    /* JADX INFO: renamed from: k0 */
    private boolean f42227k0;

    /* JADX INFO: renamed from: l0 */
    private boolean f42228l0;

    /* JADX INFO: renamed from: m0 */
    private boolean f42229m0;

    /* JADX INFO: renamed from: n0 */
    private boolean f42230n0;

    /* JADX INFO: renamed from: o0 */
    private boolean f42231o0;

    /* JADX INFO: renamed from: p0 */
    private boolean f42232p0;

    /* JADX INFO: renamed from: q0 */
    private int f42233q0;

    /* JADX INFO: renamed from: r0 */
    private int f42234r0;

    /* JADX INFO: renamed from: s0 */
    private int f42235s0;

    /* JADX INFO: renamed from: t */
    private final MediaCodecAdapter.Factory f42236t;

    /* JADX INFO: renamed from: t0 */
    private boolean f42237t0;

    /* JADX INFO: renamed from: u */
    private final MediaCodecSelector f42238u;

    /* JADX INFO: renamed from: u0 */
    private boolean f42239u0;

    /* JADX INFO: renamed from: v */
    private final boolean f42240v;

    /* JADX INFO: renamed from: v0 */
    private boolean f42241v0;

    /* JADX INFO: renamed from: w */
    private final float f42242w;

    /* JADX INFO: renamed from: w0 */
    private long f42243w0;

    /* JADX INFO: renamed from: x */
    private final DecoderInputBuffer f42244x;

    /* JADX INFO: renamed from: x0 */
    private long f42245x0;

    /* JADX INFO: renamed from: y */
    private final DecoderInputBuffer f42246y;

    /* JADX INFO: renamed from: y0 */
    private boolean f42247y0;

    /* JADX INFO: renamed from: z */
    private final DecoderInputBuffer f42248z;

    /* JADX INFO: renamed from: z0 */
    private boolean f42249z0;

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static final class Api31 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m35561a(MediaCodecAdapter.Configuration configuration, PlayerId playerId) {
            LogSessionId logSessionIdM34397a = playerId.m34397a();
            if (logSessionIdM34397a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            configuration.f42165b.setString("log-session-id", logSessionIdM34397a.getStringId());
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static class DecoderInitializationException extends Exception {

        /* JADX INFO: renamed from: b */
        public final String f42250b;

        /* JADX INFO: renamed from: c */
        public final boolean f42251c;

        /* JADX INFO: renamed from: d */
        public final MediaCodecInfo f42252d;

        /* JADX INFO: renamed from: f */
        public final String f42253f;

        /* JADX INFO: renamed from: g */
        public final DecoderInitializationException f42254g;

        public DecoderInitializationException(Format format, Throwable th, boolean z2, int i3) {
            this("Decoder init failed: [" + i3 + "], " + format, th, format.f38947n, z2, null, m35563b(i3), null);
        }

        public DecoderInitializationException(Format format, Throwable th, boolean z2, MediaCodecInfo mediaCodecInfo) {
            this("Decoder init failed: " + mediaCodecInfo.f42172a + ", " + format, th, format.f38947n, z2, mediaCodecInfo, Util.f39943a >= 21 ? m35565d(th) : null, null);
        }

        private DecoderInitializationException(String str, Throwable th, String str2, boolean z2, MediaCodecInfo mediaCodecInfo, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.f42250b = str2;
            this.f42251c = z2;
            this.f42252d = mediaCodecInfo;
            this.f42253f = str3;
            this.f42254g = decoderInitializationException;
        }

        /* JADX INFO: renamed from: b */
        private static String m35563b(int i3) {
            return "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_" + (i3 < 0 ? "neg_" : "") + Math.abs(i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public DecoderInitializationException m35564c(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.f42250b, this.f42251c, this.f42252d, this.f42253f, decoderInitializationException);
        }

        /* JADX INFO: renamed from: d */
        private static String m35565d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class OutputStreamInfo {

        /* JADX INFO: renamed from: e */
        public static final OutputStreamInfo f42255e = new OutputStreamInfo(C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET);

        /* JADX INFO: renamed from: a */
        public final long f42256a;

        /* JADX INFO: renamed from: b */
        public final long f42257b;

        /* JADX INFO: renamed from: c */
        public final long f42258c;

        /* JADX INFO: renamed from: d */
        public final TimedValueQueue f42259d = new TimedValueQueue();

        public OutputStreamInfo(long j3, long j4, long j5) {
            this.f42256a = j3;
            this.f42257b = j4;
            this.f42258c = j5;
        }
    }

    public MediaCodecRenderer(int i3, MediaCodecAdapter.Factory factory, MediaCodecSelector mediaCodecSelector, boolean z2, float f3) {
        super(i3);
        this.f42236t = factory;
        this.f42238u = (MediaCodecSelector) Assertions.m32644e(mediaCodecSelector);
        this.f42240v = z2;
        this.f42242w = f3;
        this.f42244x = DecoderInputBuffer.m33367r();
        this.f42246y = new DecoderInputBuffer(0);
        this.f42248z = new DecoderInputBuffer(2);
        BatchBuffer batchBuffer = new BatchBuffer();
        this.f42184A = batchBuffer;
        this.f42186B = new MediaCodec.BufferInfo();
        this.f42202L = 1.0f;
        this.f42203M = 1.0f;
        this.f42201K = C16907C.TIME_UNSET;
        this.f42188C = new ArrayDeque();
        this.f42193E0 = OutputStreamInfo.f42255e;
        batchBuffer.m33368n(0);
        batchBuffer.f40325f.order(ByteOrder.nativeOrder());
        this.f42190D = new OggOpusAudioPacketizer();
        this.f42208R = -1.0f;
        this.f42212V = 0;
        this.f42233q0 = 0;
        this.f42224h0 = -1;
        this.f42225i0 = -1;
        this.f42223g0 = C16907C.TIME_UNSET;
        this.f42243w0 = C16907C.TIME_UNSET;
        this.f42245x0 = C16907C.TIME_UNSET;
        this.f42195F0 = C16907C.TIME_UNSET;
        this.f42234r0 = 0;
        this.f42235s0 = 0;
        this.f42191D0 = new DecoderCounters();
    }

    /* JADX INFO: renamed from: C0 */
    private boolean m35494C0(long j3, long j4) {
        Format format;
        return j4 < j3 && !((format = this.f42194F) != null && Objects.equals(format.f38947n, MimeTypes.AUDIO_OPUS) && OpusUtil.m37317g(j3, j4));
    }

    /* JADX INFO: renamed from: D0 */
    private static boolean m35495D0(IllegalStateException illegalStateException) {
        if (Util.f39943a >= 21 && m35496E0(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* JADX INFO: renamed from: E0 */
    private static boolean m35496E0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* JADX INFO: renamed from: F0 */
    private static boolean m35497F0(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x0056 A[SYNTHETIC] */
    /* JADX INFO: renamed from: H0 */
    private void m35498H0(MediaCrypto mediaCrypto, boolean z2) throws DecoderInitializationException {
        DecoderInitializationException decoderInitializationException;
        DecoderInitializationException decoderInitializationException2;
        Format format = (Format) Assertions.m32644e(this.f42192E);
        if (this.f42209S == null) {
            try {
                List listM35528j0 = m35528j0(z2);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.f42209S = arrayDeque;
                if (this.f42240v) {
                    arrayDeque.addAll(listM35528j0);
                } else if (!listM35528j0.isEmpty()) {
                    this.f42209S.add((MediaCodecInfo) listM35528j0.get(0));
                }
                this.f42210T = null;
            } catch (MediaCodecUtil.DecoderQueryException e3) {
                throw new DecoderInitializationException(format, e3, z2, -49998);
            }
        }
        if (this.f42209S.isEmpty()) {
            throw new DecoderInitializationException(format, (Throwable) null, z2, -49999);
        }
        ArrayDeque arrayDeque2 = (ArrayDeque) Assertions.m32644e(this.f42209S);
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) arrayDeque2.peekFirst();
        while (this.f42204N == null) {
            MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) Assertions.m32644e((MediaCodecInfo) arrayDeque2.peekFirst());
            if (!mo35551j1(mediaCodecInfo2)) {
                return;
            }
            try {
                m35535y0(mediaCodecInfo2, mediaCrypto);
            } catch (Exception e4) {
                if (mediaCodecInfo2 != mediaCodecInfo) {
                    throw e4;
                }
                try {
                    Log.m32767i("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                    Thread.sleep(50L);
                    m35535y0(mediaCodecInfo2, mediaCrypto);
                } catch (Exception e5) {
                    Log.m32768j("MediaCodecRenderer", "Failed to initialize decoder: " + mediaCodecInfo2, e5);
                    arrayDeque2.removeFirst();
                    decoderInitializationException = new DecoderInitializationException(format, e5, z2, mediaCodecInfo2);
                    mo34775I0(decoderInitializationException);
                    decoderInitializationException2 = this.f42210T;
                    if (decoderInitializationException2 == null) {
                        this.f42210T = decoderInitializationException;
                    } else {
                        this.f42210T = decoderInitializationException2.m35564c(decoderInitializationException);
                    }
                    if (!arrayDeque2.isEmpty()) {
                        throw this.f42210T;
                    }
                }
                Log.m32768j("MediaCodecRenderer", "Failed to initialize decoder: " + mediaCodecInfo2, e5);
                arrayDeque2.removeFirst();
                decoderInitializationException = new DecoderInitializationException(format, e5, z2, mediaCodecInfo2);
                mo34775I0(decoderInitializationException);
                decoderInitializationException2 = this.f42210T;
                if (decoderInitializationException2 == null) {
                    this.f42210T = decoderInitializationException;
                } else {
                    this.f42210T = decoderInitializationException2.m35564c(decoderInitializationException);
                }
                if (!arrayDeque2.isEmpty()) {
                    throw this.f42210T;
                }
            }
        }
        this.f42209S = null;
    }

    /* JADX INFO: renamed from: M */
    private void m35499M() throws ExoPlaybackException {
        Assertions.m32646g(!this.f42247y0);
        FormatHolder formatHolderM33456t = m33456t();
        this.f42248z.mo33350b();
        do {
            this.f42248z.mo33350b();
            int iM33441J = m33441J(formatHolderM33456t, this.f42248z, 0);
            if (iM33441J == -5) {
                mo34778L0(formatHolderM33456t);
                return;
            }
            if (iM33441J == -4) {
                if (!this.f42248z.m33355h()) {
                    if (this.f42185A0) {
                        Format format = (Format) Assertions.m32644e(this.f42192E);
                        this.f42194F = format;
                        if (Objects.equals(format.f38947n, MimeTypes.AUDIO_OPUS) && !this.f42194F.f38949p.isEmpty()) {
                            this.f42194F = ((Format) Assertions.m32644e(this.f42194F)).m31843b().m31892R(OpusUtil.m37316f((byte[]) this.f42194F.f38949p.get(0))).m31882H();
                        }
                        mo34779M0(this.f42194F, null);
                        this.f42185A0 = false;
                    }
                    this.f42248z.m33369p();
                    Format format2 = this.f42194F;
                    if (format2 != null && Objects.equals(format2.f38947n, MimeTypes.AUDIO_OPUS)) {
                        if (this.f42248z.m33353e()) {
                            DecoderInputBuffer decoderInputBuffer = this.f42248z;
                            decoderInputBuffer.f40323c = this.f42194F;
                            mo34790u0(decoderInputBuffer);
                        }
                        if (OpusUtil.m37317g(m33458v(), this.f42248z.f40327h)) {
                            this.f42190D.m34797a(this.f42248z, ((Format) Assertions.m32644e(this.f42194F)).f38949p);
                        }
                    }
                    if (!m35533w0()) {
                        break;
                    }
                } else {
                    this.f42247y0 = true;
                    return;
                }
            } else {
                if (iM33441J != -3) {
                    throw new IllegalStateException();
                }
                return;
            }
        } while (this.f42184A.m35453t(this.f42248z));
        this.f42230n0 = true;
    }

    /* JADX INFO: renamed from: N */
    private boolean m35500N(long j3, long j4) throws ExoPlaybackException {
        Assertions.m32646g(!this.f42249z0);
        if (this.f42184A.m35457y()) {
            BatchBuffer batchBuffer = this.f42184A;
            if (!mo34783T0(j3, j4, null, batchBuffer.f40325f, this.f42225i0, 0, batchBuffer.m35456x(), this.f42184A.m35454v(), m35494C0(m33458v(), this.f42184A.m35455w()), this.f42184A.m33355h(), (Format) Assertions.m32644e(this.f42194F))) {
                return false;
            }
            mo35540O0(this.f42184A.m35455w());
            this.f42184A.mo33350b();
        }
        if (this.f42247y0) {
            this.f42249z0 = true;
            return false;
        }
        if (this.f42230n0) {
            Assertions.m32646g(this.f42184A.m35453t(this.f42248z));
            this.f42230n0 = false;
        }
        if (this.f42231o0) {
            if (this.f42184A.m35457y()) {
                return true;
            }
            m35514Z();
            this.f42231o0 = false;
            m35539G0();
            if (!this.f42229m0) {
                return false;
            }
        }
        m35499M();
        if (this.f42184A.m35457y()) {
            this.f42184A.m33369p();
        }
        return this.f42184A.m35457y() || this.f42247y0 || this.f42231o0;
    }

    /* JADX INFO: renamed from: P */
    private int m35501P(String str) {
        int i3 = Util.f39943a;
        if (i3 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = Util.f39946d;
            if (str2.startsWith("SM-T585") || str2.startsWith("SM-A510") || str2.startsWith("SM-A520") || str2.startsWith("SM-J700")) {
                return 2;
            }
        }
        if (i3 >= 24) {
            return 0;
        }
        if (!"OMX.Nvidia.h264.decode".equals(str) && !"OMX.Nvidia.h264.decode.secure".equals(str)) {
            return 0;
        }
        String str3 = Util.f39944b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    /* JADX INFO: renamed from: Q */
    private static boolean m35502Q(String str, Format format) {
        return Util.f39943a < 21 && format.f38949p.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* JADX INFO: renamed from: R */
    private static boolean m35503R(String str) {
        if (Util.f39943a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(Util.f39945c)) {
            String str2 = Util.f39944b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: S */
    private static boolean m35504S(String str) {
        int i3 = Util.f39943a;
        if (i3 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i3 <= 19) {
                String str2 = Util.f39944b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: S0 */
    private void m35505S0() throws ExoPlaybackException {
        int i3 = this.f42235s0;
        if (i3 == 1) {
            m35525g0();
            return;
        }
        if (i3 == 2) {
            m35525g0();
            m35531p1();
        } else if (i3 == 3) {
            m35512W0();
        } else {
            this.f42249z0 = true;
            mo34784Y0();
        }
    }

    /* JADX INFO: renamed from: T */
    private static boolean m35506T(String str) {
        return Util.f39943a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: U */
    private static boolean m35507U(MediaCodecInfo mediaCodecInfo) {
        String str = mediaCodecInfo.f42172a;
        int i3 = Util.f39943a;
        return (i3 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i3 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i3 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) || ("Amazon".equals(Util.f39945c) && "AFTS".equals(Util.f39946d) && mediaCodecInfo.f42178g));
    }

    /* JADX INFO: renamed from: U0 */
    private void m35508U0() {
        this.f42241v0 = true;
        MediaFormat mediaFormatMo35403f = ((MediaCodecAdapter) Assertions.m32644e(this.f42204N)).mo35403f();
        if (this.f42212V != 0 && mediaFormatMo35403f.getInteger("width") == 32 && mediaFormatMo35403f.getInteger("height") == 32) {
            this.f42221e0 = true;
            return;
        }
        if (this.f42219c0) {
            mediaFormatMo35403f.setInteger("channel-count", 1);
        }
        this.f42206P = mediaFormatMo35403f;
        this.f42207Q = true;
    }

    /* JADX INFO: renamed from: V */
    private static boolean m35509V(String str) {
        int i3 = Util.f39943a;
        return i3 < 18 || (i3 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i3 == 19 && Util.f39946d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* JADX INFO: renamed from: V0 */
    private boolean m35510V0(int i3) throws ExoPlaybackException {
        FormatHolder formatHolderM33456t = m33456t();
        this.f42244x.mo33350b();
        int iM33441J = m33441J(formatHolderM33456t, this.f42244x, i3 | 4);
        if (iM33441J == -5) {
            mo34778L0(formatHolderM33456t);
            return true;
        }
        if (iM33441J != -4 || !this.f42244x.m33355h()) {
            return false;
        }
        this.f42247y0 = true;
        m35505S0();
        return false;
    }

    /* JADX INFO: renamed from: W */
    private static boolean m35511W(String str, Format format) {
        return Util.f39943a <= 18 && format.f38925A == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    /* JADX INFO: renamed from: W0 */
    private void m35512W0() throws ExoPlaybackException {
        m35543X0();
        m35539G0();
    }

    /* JADX INFO: renamed from: X */
    private static boolean m35513X(String str) {
        return Util.f39943a == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: Z */
    private void m35514Z() {
        this.f42231o0 = false;
        this.f42184A.mo33350b();
        this.f42248z.mo33350b();
        this.f42230n0 = false;
        this.f42229m0 = false;
        this.f42190D.m34798d();
    }

    /* JADX INFO: renamed from: a0 */
    private boolean m35515a0() {
        if (this.f42237t0) {
            this.f42234r0 = 1;
            if (this.f42214X || this.f42216Z) {
                this.f42235s0 = 3;
                return false;
            }
            this.f42235s0 = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: b0 */
    private void m35516b0() throws ExoPlaybackException {
        if (!this.f42237t0) {
            m35512W0();
        } else {
            this.f42234r0 = 1;
            this.f42235s0 = 3;
        }
    }

    /* JADX INFO: renamed from: b1 */
    private void m35517b1() {
        this.f42224h0 = -1;
        this.f42246y.f40325f = null;
    }

    /* JADX INFO: renamed from: c0 */
    private boolean m35518c0() throws ExoPlaybackException {
        if (this.f42237t0) {
            this.f42234r0 = 1;
            if (this.f42214X || this.f42216Z) {
                this.f42235s0 = 3;
                return false;
            }
            this.f42235s0 = 2;
        } else {
            m35531p1();
        }
        return true;
    }

    /* JADX INFO: renamed from: c1 */
    private void m35519c1() {
        this.f42225i0 = -1;
        this.f42226j0 = null;
    }

    /* JADX INFO: renamed from: d0 */
    private boolean m35520d0(long j3, long j4) throws ExoPlaybackException {
        boolean z2;
        boolean zMo34783T0;
        int iMo35401d;
        MediaCodecAdapter mediaCodecAdapter = (MediaCodecAdapter) Assertions.m32644e(this.f42204N);
        if (!m35532v0()) {
            if (this.f42217a0 && this.f42239u0) {
                try {
                    iMo35401d = mediaCodecAdapter.mo35401d(this.f42186B);
                } catch (IllegalStateException unused) {
                    m35505S0();
                    if (this.f42249z0) {
                        m35543X0();
                    }
                    return false;
                }
            } else {
                iMo35401d = mediaCodecAdapter.mo35401d(this.f42186B);
            }
            if (iMo35401d < 0) {
                if (iMo35401d == -2) {
                    m35508U0();
                    return true;
                }
                if (this.f42222f0 && (this.f42247y0 || this.f42234r0 == 2)) {
                    m35505S0();
                }
                return false;
            }
            if (this.f42221e0) {
                this.f42221e0 = false;
                mediaCodecAdapter.mo35402e(iMo35401d, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f42186B;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m35505S0();
                return false;
            }
            this.f42225i0 = iMo35401d;
            ByteBuffer byteBufferMo35408k = mediaCodecAdapter.mo35408k(iMo35401d);
            this.f42226j0 = byteBufferMo35408k;
            if (byteBufferMo35408k != null) {
                byteBufferMo35408k.position(this.f42186B.offset);
                ByteBuffer byteBuffer = this.f42226j0;
                MediaCodec.BufferInfo bufferInfo2 = this.f42186B;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f42218b0) {
                MediaCodec.BufferInfo bufferInfo3 = this.f42186B;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0 && this.f42243w0 != C16907C.TIME_UNSET) {
                    bufferInfo3.presentationTimeUs = this.f42245x0;
                }
            }
            this.f42227k0 = this.f42186B.presentationTimeUs < m33458v();
            long j5 = this.f42245x0;
            this.f42228l0 = j5 != C16907C.TIME_UNSET && j5 <= this.f42186B.presentationTimeUs;
            m35557q1(this.f42186B.presentationTimeUs);
        }
        if (this.f42217a0 && this.f42239u0) {
            try {
                ByteBuffer byteBuffer2 = this.f42226j0;
                int i3 = this.f42225i0;
                MediaCodec.BufferInfo bufferInfo4 = this.f42186B;
                z2 = false;
                try {
                    zMo34783T0 = mo34783T0(j3, j4, mediaCodecAdapter, byteBuffer2, i3, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f42227k0, this.f42228l0, (Format) Assertions.m32644e(this.f42194F));
                } catch (IllegalStateException unused2) {
                    m35505S0();
                    if (this.f42249z0) {
                        m35543X0();
                    }
                    return z2;
                }
            } catch (IllegalStateException unused3) {
                z2 = false;
            }
        } else {
            z2 = false;
            ByteBuffer byteBuffer3 = this.f42226j0;
            int i4 = this.f42225i0;
            MediaCodec.BufferInfo bufferInfo5 = this.f42186B;
            zMo34783T0 = mo34783T0(j3, j4, mediaCodecAdapter, byteBuffer3, i4, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f42227k0, this.f42228l0, (Format) Assertions.m32644e(this.f42194F));
        }
        if (zMo34783T0) {
            mo35540O0(this.f42186B.presentationTimeUs);
            boolean z3 = (this.f42186B.flags & 4) != 0;
            m35519c1();
            if (!z3) {
                return true;
            }
            m35505S0();
        }
        return z2;
    }

    /* JADX INFO: renamed from: d1 */
    private void m35521d1(DrmSession drmSession) {
        AbstractC2784i.m35034a(this.f42196G, drmSession);
        this.f42196G = drmSession;
    }

    /* JADX INFO: renamed from: e0 */
    private boolean m35522e0(MediaCodecInfo mediaCodecInfo, Format format, DrmSession drmSession, DrmSession drmSession2) {
        CryptoConfig cryptoConfig;
        CryptoConfig cryptoConfig2;
        if (drmSession == drmSession2) {
            return false;
        }
        if (drmSession2 != null && drmSession != null && (cryptoConfig = drmSession2.getCryptoConfig()) != null && (cryptoConfig2 = drmSession.getCryptoConfig()) != null && cryptoConfig.getClass().equals(cryptoConfig2.getClass())) {
            if (!(cryptoConfig instanceof FrameworkCryptoConfig)) {
                return false;
            }
            FrameworkCryptoConfig frameworkCryptoConfig = (FrameworkCryptoConfig) cryptoConfig;
            if (!drmSession2.getSchemeUuid().equals(drmSession.getSchemeUuid()) || Util.f39943a < 23) {
                return true;
            }
            UUID uuid = C2433C.f38841e;
            if (!uuid.equals(drmSession.getSchemeUuid()) && !uuid.equals(drmSession2.getSchemeUuid())) {
                return !mediaCodecInfo.f42178g && (frameworkCryptoConfig.f41626c ? false : drmSession2.requiresSecureDecoder((String) Assertions.m32644e(format.f38947n)));
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e1 */
    private void m35523e1(OutputStreamInfo outputStreamInfo) {
        this.f42193E0 = outputStreamInfo;
        long j3 = outputStreamInfo.f42258c;
        if (j3 != C16907C.TIME_UNSET) {
            this.f42197G0 = true;
            mo34780N0(j3);
        }
    }

    /* JADX INFO: renamed from: f0 */
    private boolean m35524f0() throws ExoPlaybackException {
        int i3;
        if (this.f42204N == null || (i3 = this.f42234r0) == 2 || this.f42247y0) {
            return false;
        }
        if (i3 == 0 && m35553k1()) {
            m35516b0();
        }
        MediaCodecAdapter mediaCodecAdapter = (MediaCodecAdapter) Assertions.m32644e(this.f42204N);
        if (this.f42224h0 < 0) {
            int iMo35407j = mediaCodecAdapter.mo35407j();
            this.f42224h0 = iMo35407j;
            if (iMo35407j < 0) {
                return false;
            }
            this.f42246y.f40325f = mediaCodecAdapter.mo35404g(iMo35407j);
            this.f42246y.mo33350b();
        }
        if (this.f42234r0 == 1) {
            if (!this.f42222f0) {
                this.f42239u0 = true;
                mediaCodecAdapter.mo35406i(this.f42224h0, 0, 0, 0L, 4);
                m35517b1();
            }
            this.f42234r0 = 2;
            return false;
        }
        if (this.f42220d0) {
            this.f42220d0 = false;
            ByteBuffer byteBuffer = (ByteBuffer) Assertions.m32644e(this.f42246y.f40325f);
            byte[] bArr = f42183H0;
            byteBuffer.put(bArr);
            mediaCodecAdapter.mo35406i(this.f42224h0, 0, bArr.length, 0L, 0);
            m35517b1();
            this.f42237t0 = true;
            return true;
        }
        if (this.f42233q0 == 1) {
            for (int i4 = 0; i4 < ((Format) Assertions.m32644e(this.f42205O)).f38949p.size(); i4++) {
                ((ByteBuffer) Assertions.m32644e(this.f42246y.f40325f)).put((byte[]) this.f42205O.f38949p.get(i4));
            }
            this.f42233q0 = 2;
        }
        int iPosition = ((ByteBuffer) Assertions.m32644e(this.f42246y.f40325f)).position();
        FormatHolder formatHolderM33456t = m33456t();
        try {
            int iM33441J = m33441J(formatHolderM33456t, this.f42246y, 0);
            if (iM33441J == -3) {
                if (hasReadStreamToEnd()) {
                    this.f42245x0 = this.f42243w0;
                }
                return false;
            }
            if (iM33441J == -5) {
                if (this.f42233q0 == 2) {
                    this.f42246y.mo33350b();
                    this.f42233q0 = 1;
                }
                mo34778L0(formatHolderM33456t);
                return true;
            }
            if (this.f42246y.m33355h()) {
                this.f42245x0 = this.f42243w0;
                if (this.f42233q0 == 2) {
                    this.f42246y.mo33350b();
                    this.f42233q0 = 1;
                }
                this.f42247y0 = true;
                if (!this.f42237t0) {
                    m35505S0();
                    return false;
                }
                try {
                    if (!this.f42222f0) {
                        this.f42239u0 = true;
                        mediaCodecAdapter.mo35406i(this.f42224h0, 0, 0, 0L, 4);
                        m35517b1();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e3) {
                    throw m33452p(e3, this.f42192E, Util.m32965V(e3.getErrorCode()));
                }
            }
            if (!this.f42237t0 && !this.f42246y.m33357j()) {
                this.f42246y.mo33350b();
                if (this.f42233q0 == 2) {
                    this.f42233q0 = 1;
                }
                return true;
            }
            boolean zM33370q = this.f42246y.m33370q();
            if (zM33370q) {
                this.f42246y.f40324d.m33361b(iPosition);
            }
            if (this.f42213W && !zM33370q) {
                NalUnitUtil.m33070b((ByteBuffer) Assertions.m32644e(this.f42246y.f40325f));
                if (((ByteBuffer) Assertions.m32644e(this.f42246y.f40325f)).position() == 0) {
                    return true;
                }
                this.f42213W = false;
            }
            long j3 = this.f42246y.f40327h;
            if (this.f42185A0) {
                if (this.f42188C.isEmpty()) {
                    this.f42193E0.f42259d.m32896a(j3, (Format) Assertions.m32644e(this.f42192E));
                } else {
                    ((OutputStreamInfo) this.f42188C.peekLast()).f42259d.m32896a(j3, (Format) Assertions.m32644e(this.f42192E));
                }
                this.f42185A0 = false;
            }
            this.f42243w0 = Math.max(this.f42243w0, j3);
            if (hasReadStreamToEnd() || this.f42246y.m33358k()) {
                this.f42245x0 = this.f42243w0;
            }
            this.f42246y.m33369p();
            if (this.f42246y.m33353e()) {
                mo34790u0(this.f42246y);
            }
            mo35541Q0(this.f42246y);
            try {
                if (zM33370q) {
                    ((MediaCodecAdapter) Assertions.m32644e(mediaCodecAdapter)).mo35410m(this.f42224h0, 0, this.f42246y.f40324d, j3, 0);
                } else {
                    ((MediaCodecAdapter) Assertions.m32644e(mediaCodecAdapter)).mo35406i(this.f42224h0, 0, ((ByteBuffer) Assertions.m32644e(this.f42246y.f40325f)).limit(), j3, 0);
                }
                m35517b1();
                this.f42237t0 = true;
                this.f42233q0 = 0;
                this.f42191D0.f40399c++;
                return true;
            } catch (MediaCodec.CryptoException e4) {
                throw m33452p(e4, this.f42192E, Util.m32965V(e4.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e5) {
            mo34775I0(e5);
            m35510V0(0);
            m35525g0();
            return true;
        }
    }

    /* JADX INFO: renamed from: g0 */
    private void m35525g0() {
        try {
            ((MediaCodecAdapter) Assertions.m32648i(this.f42204N)).flush();
        } finally {
            mo35545Z0();
        }
    }

    /* JADX INFO: renamed from: h1 */
    private void m35526h1(DrmSession drmSession) {
        AbstractC2784i.m35034a(this.f42198H, drmSession);
        this.f42198H = drmSession;
    }

    /* JADX INFO: renamed from: i1 */
    private boolean m35527i1(long j3) {
        return this.f42201K == C16907C.TIME_UNSET || m33454r().elapsedRealtime() - j3 < this.f42201K;
    }

    /* JADX INFO: renamed from: j0 */
    private List m35528j0(boolean z2) {
        Format format = (Format) Assertions.m32644e(this.f42192E);
        List listMo34788p0 = mo34788p0(this.f42238u, format, z2);
        if (listMo34788p0.isEmpty() && z2) {
            listMo34788p0 = mo34788p0(this.f42238u, format, false);
            if (!listMo34788p0.isEmpty()) {
                Log.m32767i("MediaCodecRenderer", "Drm session requires secure decoder for " + format.f38947n + ", but no secure decoder available. Trying to proceed with " + listMo34788p0 + ".");
            }
        }
        return listMo34788p0;
    }

    /* JADX INFO: renamed from: n1 */
    protected static boolean m35529n1(Format format) {
        int i3 = format.f38934J;
        return i3 == 0 || i3 == 2;
    }

    /* JADX INFO: renamed from: o1 */
    private boolean m35530o1(Format format) throws ExoPlaybackException {
        if (Util.f39943a >= 23 && this.f42204N != null && this.f42235s0 != 3 && getState() != 0) {
            float fMo34787n0 = mo34787n0(this.f42203M, (Format) Assertions.m32644e(format), m33460x());
            float f3 = this.f42208R;
            if (f3 == fMo34787n0) {
                return true;
            }
            if (fMo34787n0 == -1.0f) {
                m35516b0();
                return false;
            }
            if (f3 == -1.0f && fMo34787n0 <= this.f42242w) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fMo34787n0);
            ((MediaCodecAdapter) Assertions.m32644e(this.f42204N)).mo35399b(bundle);
            this.f42208R = fMo34787n0;
        }
        return true;
    }

    /* JADX INFO: renamed from: p1 */
    private void m35531p1() throws ExoPlaybackException {
        CryptoConfig cryptoConfig = ((DrmSession) Assertions.m32644e(this.f42198H)).getCryptoConfig();
        if (cryptoConfig instanceof FrameworkCryptoConfig) {
            try {
                ((MediaCrypto) Assertions.m32644e(this.f42199I)).setMediaDrmSession(((FrameworkCryptoConfig) cryptoConfig).f41625b);
            } catch (MediaCryptoException e3) {
                throw m33452p(e3, this.f42192E, 6006);
            }
        }
        m35521d1(this.f42198H);
        this.f42234r0 = 0;
        this.f42235s0 = 0;
    }

    /* JADX INFO: renamed from: v0 */
    private boolean m35532v0() {
        return this.f42225i0 >= 0;
    }

    /* JADX INFO: renamed from: w0 */
    private boolean m35533w0() {
        if (!this.f42184A.m35457y()) {
            return true;
        }
        long jM33458v = m33458v();
        return m35494C0(jM33458v, this.f42184A.m35455w()) == m35494C0(jM33458v, this.f42248z.f40327h);
    }

    /* JADX INFO: renamed from: x0 */
    private void m35534x0(Format format) {
        m35514Z();
        String str = format.f38947n;
        if (MimeTypes.AUDIO_AAC.equals(str) || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
            this.f42184A.m35452A(32);
        } else {
            this.f42184A.m35452A(1);
        }
        this.f42229m0 = true;
    }

    /* JADX INFO: renamed from: y0 */
    private void m35535y0(MediaCodecInfo mediaCodecInfo, MediaCrypto mediaCrypto) {
        Format format = (Format) Assertions.m32644e(this.f42192E);
        String str = mediaCodecInfo.f42172a;
        int i3 = Util.f39943a;
        float fMo34787n0 = i3 < 23 ? -1.0f : mo34787n0(this.f42203M, format, m33460x());
        float f3 = fMo34787n0 > this.f42242w ? fMo34787n0 : -1.0f;
        mo35542R0(format);
        long jElapsedRealtime = m33454r().elapsedRealtime();
        MediaCodecAdapter.Configuration configurationMo34789q0 = mo34789q0(mediaCodecInfo, format, mediaCrypto, f3);
        if (i3 >= 31) {
            Api31.m35561a(configurationMo34789q0, m33459w());
        }
        try {
            TraceUtil.m32914a("createCodec:" + str);
            this.f42204N = this.f42236t.mo35415a(configurationMo34789q0);
            TraceUtil.m32916c();
            long jElapsedRealtime2 = m33454r().elapsedRealtime();
            if (!mediaCodecInfo.m35488n(format)) {
                Log.m32767i("MediaCodecRenderer", Util.m32927C("Format exceeds selected codec's capabilities [%s, %s]", Format.m31842j(format), str));
            }
            this.f42211U = mediaCodecInfo;
            this.f42208R = f3;
            this.f42205O = format;
            this.f42212V = m35501P(str);
            this.f42213W = m35502Q(str, (Format) Assertions.m32644e(this.f42205O));
            this.f42214X = m35509V(str);
            this.f42215Y = m35513X(str);
            this.f42216Z = m35504S(str);
            this.f42217a0 = m35506T(str);
            this.f42218b0 = m35503R(str);
            this.f42219c0 = m35511W(str, (Format) Assertions.m32644e(this.f42205O));
            this.f42222f0 = m35507U(mediaCodecInfo) || mo35555m0();
            if (((MediaCodecAdapter) Assertions.m32644e(this.f42204N)).mo35398a()) {
                this.f42232p0 = true;
                this.f42233q0 = 1;
                this.f42220d0 = this.f42212V != 0;
            }
            if (getState() == 2) {
                this.f42223g0 = m33454r().elapsedRealtime() + 1000;
            }
            this.f42191D0.f40397a++;
            mo34776J0(str, configurationMo34789q0, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th) {
            TraceUtil.m32916c();
            throw th;
        }
    }

    /* JADX INFO: renamed from: z0 */
    private boolean m35536z0() throws ExoPlaybackException {
        boolean z2 = false;
        Assertions.m32646g(this.f42199I == null);
        DrmSession drmSession = this.f42196G;
        String str = ((Format) Assertions.m32644e(this.f42192E)).f38947n;
        CryptoConfig cryptoConfig = drmSession.getCryptoConfig();
        if (FrameworkCryptoConfig.f41623d && (cryptoConfig instanceof FrameworkCryptoConfig)) {
            int state = drmSession.getState();
            if (state == 1) {
                DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) Assertions.m32644e(drmSession.getError());
                throw m33452p(drmSessionException, this.f42192E, drmSessionException.f41607b);
            }
            if (state != 4) {
                return false;
            }
        }
        if (cryptoConfig == null) {
            return drmSession.getError() != null;
        }
        if (cryptoConfig instanceof FrameworkCryptoConfig) {
            FrameworkCryptoConfig frameworkCryptoConfig = (FrameworkCryptoConfig) cryptoConfig;
            try {
                MediaCrypto mediaCrypto = new MediaCrypto(frameworkCryptoConfig.f41624a, frameworkCryptoConfig.f41625b);
                this.f42199I = mediaCrypto;
                if (!frameworkCryptoConfig.f41626c && mediaCrypto.requiresSecureDecoderComponent((String) Assertions.m32648i(str))) {
                    z2 = true;
                }
                this.f42200J = z2;
            } catch (MediaCryptoException e3) {
                throw m33452p(e3, this.f42192E, 6006);
            }
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: A */
    protected void mo33432A(boolean z2, boolean z3) {
        this.f42191D0 = new DecoderCounters();
    }

    /* JADX INFO: renamed from: A0 */
    protected final boolean m35537A0() {
        return this.f42229m0;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: B */
    protected void mo33433B(long j3, boolean z2) throws ExoPlaybackException {
        this.f42247y0 = false;
        this.f42249z0 = false;
        this.f42187B0 = false;
        if (this.f42229m0) {
            this.f42184A.mo33350b();
            this.f42248z.mo33350b();
            this.f42230n0 = false;
            this.f42190D.m34798d();
        } else {
            m35549h0();
        }
        if (this.f42193E0.f42259d.m32901l() > 0) {
            this.f42185A0 = true;
        }
        this.f42193E0.f42259d.m32897c();
        this.f42188C.clear();
    }

    /* JADX INFO: renamed from: B0 */
    protected final boolean m35538B0(Format format) {
        return this.f42198H == null && mo34785l1(format);
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: E */
    protected void mo33436E() {
        try {
            m35514Z();
            m35543X0();
        } finally {
            m35526h1(null);
        }
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: F */
    protected void mo33437F() {
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: G */
    protected void mo33438G() {
    }

    /* JADX INFO: renamed from: G0 */
    protected final void m35539G0() throws ExoPlaybackException {
        Format format;
        if (this.f42204N != null || this.f42229m0 || (format = this.f42192E) == null) {
            return;
        }
        if (m35538B0(format)) {
            m35534x0(this.f42192E);
            return;
        }
        m35521d1(this.f42198H);
        if (this.f42196G == null || m35536z0()) {
            try {
                m35498H0(this.f42199I, this.f42200J);
            } catch (DecoderInitializationException e3) {
                throw m33452p(e3, this.f42192E, 4001);
            }
        }
        MediaCrypto mediaCrypto = this.f42199I;
        if (mediaCrypto == null || this.f42204N != null) {
            return;
        }
        mediaCrypto.release();
        this.f42199I = null;
        this.f42200J = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0037, code lost:
    
        if (r5 >= r1) goto L13;
     */
    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void mo33439H(Format[] formatArr, long j3, long j4, MediaSource.MediaPeriodId mediaPeriodId) {
        if (this.f42193E0.f42258c == C16907C.TIME_UNSET) {
            m35523e1(new OutputStreamInfo(C16907C.TIME_UNSET, j3, j4));
            return;
        }
        if (this.f42188C.isEmpty()) {
            long j5 = this.f42243w0;
            if (j5 != C16907C.TIME_UNSET) {
                long j6 = this.f42195F0;
                if (j6 != C16907C.TIME_UNSET) {
                }
            }
            m35523e1(new OutputStreamInfo(C16907C.TIME_UNSET, j3, j4));
            if (this.f42193E0.f42258c != C16907C.TIME_UNSET) {
                mo34782P0();
                return;
            }
            return;
        }
        this.f42188C.add(new OutputStreamInfo(this.f42243w0, j3, j4));
    }

    /* JADX INFO: renamed from: I0 */
    protected void mo34775I0(Exception exc) {
    }

    /* JADX INFO: renamed from: J0 */
    protected void mo34776J0(String str, MediaCodecAdapter.Configuration configuration, long j3, long j4) {
    }

    /* JADX INFO: renamed from: K0 */
    protected void mo34777K0(String str) {
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0084  */
    /* JADX WARN: Code duplicated, block: B:39:0x0091  */
    /* JADX INFO: renamed from: L0 */
    protected DecoderReuseEvaluation mo34778L0(FormatHolder formatHolder) throws ExoPlaybackException {
        int i3;
        boolean z2 = true;
        this.f42185A0 = true;
        Format format = (Format) Assertions.m32644e(formatHolder.f40669b);
        if (format.f38947n == null) {
            throw m33452p(new IllegalArgumentException(), format, 4005);
        }
        m35526h1(formatHolder.f40668a);
        this.f42192E = format;
        if (this.f42229m0) {
            this.f42231o0 = true;
            return null;
        }
        MediaCodecAdapter mediaCodecAdapter = this.f42204N;
        if (mediaCodecAdapter == null) {
            this.f42209S = null;
            m35539G0();
            return null;
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) Assertions.m32644e(this.f42211U);
        Format format2 = (Format) Assertions.m32644e(this.f42205O);
        if (m35522e0(mediaCodecInfo, format, this.f42196G, this.f42198H)) {
            m35516b0();
            return new DecoderReuseEvaluation(mediaCodecInfo.f42172a, format2, format, 0, 128);
        }
        boolean z3 = this.f42198H != this.f42196G;
        Assertions.m32646g(!z3 || Util.f39943a >= 23);
        DecoderReuseEvaluation decoderReuseEvaluationMo34781O = mo34781O(mediaCodecInfo, format2, format);
        int i4 = decoderReuseEvaluationMo34781O.f40412d;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        throw new IllegalStateException();
                    }
                    if (m35530o1(format)) {
                        this.f42205O = format;
                        if (z3 && !m35518c0()) {
                            i3 = 2;
                        }
                    } else {
                        i3 = 16;
                    }
                } else if (m35530o1(format)) {
                    this.f42232p0 = true;
                    this.f42233q0 = 1;
                    int i5 = this.f42212V;
                    if (i5 != 2 && (i5 != 1 || format.f38952s != format2.f38952s || format.f38953t != format2.f38953t)) {
                        z2 = false;
                    }
                    this.f42220d0 = z2;
                    this.f42205O = format;
                    if (z3 && !m35518c0()) {
                        i3 = 2;
                    }
                } else {
                    i3 = 16;
                }
            } else if (m35530o1(format)) {
                this.f42205O = format;
                if (!z3 ? !m35515a0() : !m35518c0()) {
                    i3 = 2;
                }
            } else {
                i3 = 16;
            }
            return (decoderReuseEvaluationMo34781O.f40412d != 0 || (this.f42204N == mediaCodecAdapter && this.f42235s0 != 3)) ? decoderReuseEvaluationMo34781O : new DecoderReuseEvaluation(mediaCodecInfo.f42172a, format2, format, 0, i3);
        }
        m35516b0();
        i3 = 0;
        if (decoderReuseEvaluationMo34781O.f40412d != 0) {
        }
    }

    /* JADX INFO: renamed from: M0 */
    protected void mo34779M0(Format format, MediaFormat mediaFormat) {
    }

    /* JADX INFO: renamed from: N0 */
    protected void mo34780N0(long j3) {
    }

    /* JADX INFO: renamed from: O */
    protected DecoderReuseEvaluation mo34781O(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        return new DecoderReuseEvaluation(mediaCodecInfo.f42172a, format, format2, 0, 1);
    }

    /* JADX INFO: renamed from: O0 */
    protected void mo35540O0(long j3) {
        this.f42195F0 = j3;
        while (!this.f42188C.isEmpty() && j3 >= ((OutputStreamInfo) this.f42188C.peek()).f42256a) {
            m35523e1((OutputStreamInfo) Assertions.m32644e((OutputStreamInfo) this.f42188C.poll()));
            mo34782P0();
        }
    }

    /* JADX INFO: renamed from: P0 */
    protected void mo34782P0() {
    }

    /* JADX INFO: renamed from: Q0 */
    protected void mo35541Q0(DecoderInputBuffer decoderInputBuffer) {
    }

    /* JADX INFO: renamed from: R0 */
    protected void mo35542R0(Format format) {
    }

    /* JADX INFO: renamed from: T0 */
    protected abstract boolean mo34783T0(long j3, long j4, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, Format format);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: X0 */
    protected void m35543X0() {
        try {
            MediaCodecAdapter mediaCodecAdapter = this.f42204N;
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.release();
                this.f42191D0.f40398b++;
                mo34777K0(((MediaCodecInfo) Assertions.m32644e(this.f42211U)).f42172a);
            }
            this.f42204N = null;
            try {
                MediaCrypto mediaCrypto = this.f42199I;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f42199I = null;
                m35521d1(null);
                m35546a1();
            }
        } catch (Throwable th) {
            this.f42204N = null;
            try {
                MediaCrypto mediaCrypto2 = this.f42199I;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f42199I = null;
                m35521d1(null);
                m35546a1();
            }
        }
    }

    /* JADX INFO: renamed from: Y */
    protected MediaCodecDecoderException mo35544Y(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecDecoderException(th, mediaCodecInfo);
    }

    /* JADX INFO: renamed from: Y0 */
    protected void mo34784Y0() {
    }

    /* JADX INFO: renamed from: Z0 */
    protected void mo35545Z0() {
        m35517b1();
        m35519c1();
        this.f42223g0 = C16907C.TIME_UNSET;
        this.f42239u0 = false;
        this.f42237t0 = false;
        this.f42220d0 = false;
        this.f42221e0 = false;
        this.f42227k0 = false;
        this.f42228l0 = false;
        this.f42243w0 = C16907C.TIME_UNSET;
        this.f42245x0 = C16907C.TIME_UNSET;
        this.f42195F0 = C16907C.TIME_UNSET;
        this.f42234r0 = 0;
        this.f42235s0 = 0;
        this.f42233q0 = this.f42232p0 ? 1 : 0;
    }

    @Override // androidx.media3.exoplayer.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public final int mo33987a(Format format) throws ExoPlaybackException {
        try {
            return mo34786m1(this.f42238u, format);
        } catch (MediaCodecUtil.DecoderQueryException e3) {
            throw m33452p(e3, format, 4002);
        }
    }

    /* JADX INFO: renamed from: a1 */
    protected void m35546a1() {
        mo35545Z0();
        this.f42189C0 = null;
        this.f42209S = null;
        this.f42211U = null;
        this.f42205O = null;
        this.f42206P = null;
        this.f42207Q = false;
        this.f42241v0 = false;
        this.f42208R = -1.0f;
        this.f42212V = 0;
        this.f42213W = false;
        this.f42214X = false;
        this.f42215Y = false;
        this.f42216Z = false;
        this.f42217a0 = false;
        this.f42218b0 = false;
        this.f42219c0 = false;
        this.f42222f0 = false;
        this.f42232p0 = false;
        this.f42233q0 = 0;
        this.f42200J = false;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.Renderer
    /* JADX INFO: renamed from: e */
    public void mo33445e(float f3, float f4) throws ExoPlaybackException {
        this.f42202L = f3;
        this.f42203M = f4;
        m35530o1(this.f42205O);
    }

    /* JADX INFO: renamed from: f1 */
    protected final void m35547f1() {
        this.f42187B0 = true;
    }

    /* JADX INFO: renamed from: g1 */
    protected final void m35548g1(ExoPlaybackException exoPlaybackException) {
        this.f42189C0 = exoPlaybackException;
    }

    /* JADX INFO: renamed from: h0 */
    protected final boolean m35549h0() throws ExoPlaybackException {
        boolean zM35550i0 = m35550i0();
        if (zM35550i0) {
            m35539G0();
        }
        return zM35550i0;
    }

    /* JADX INFO: renamed from: i0 */
    protected boolean m35550i0() {
        if (this.f42204N == null) {
            return false;
        }
        int i3 = this.f42235s0;
        if (i3 == 3 || this.f42214X || ((this.f42215Y && !this.f42241v0) || (this.f42216Z && this.f42239u0))) {
            m35543X0();
            return true;
        }
        if (i3 == 2) {
            int i4 = Util.f39943a;
            Assertions.m32646g(i4 >= 23);
            if (i4 >= 23) {
                try {
                    m35531p1();
                } catch (ExoPlaybackException e3) {
                    Log.m32768j("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e3);
                    m35543X0();
                    return true;
                }
            }
        }
        m35525g0();
        return false;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isEnded() {
        return this.f42249z0;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public boolean isReady() {
        return this.f42192E != null && (m33461y() || m35532v0() || (this.f42223g0 != C16907C.TIME_UNSET && m33454r().elapsedRealtime() < this.f42223g0));
    }

    /* JADX INFO: renamed from: j1 */
    protected boolean mo35551j1(MediaCodecInfo mediaCodecInfo) {
        return true;
    }

    /* JADX INFO: renamed from: k0 */
    protected final MediaCodecAdapter m35552k0() {
        return this.f42204N;
    }

    /* JADX INFO: renamed from: k1 */
    protected boolean m35553k1() {
        return false;
    }

    /* JADX INFO: renamed from: l0 */
    protected final MediaCodecInfo m35554l0() {
        return this.f42211U;
    }

    /* JADX INFO: renamed from: l1 */
    protected boolean mo34785l1(Format format) {
        return false;
    }

    /* JADX INFO: renamed from: m0 */
    protected boolean mo35555m0() {
        return false;
    }

    /* JADX INFO: renamed from: m1 */
    protected abstract int mo34786m1(MediaCodecSelector mediaCodecSelector, Format format);

    /* JADX INFO: renamed from: n0 */
    protected float mo34787n0(float f3, Format format, Format[] formatArr) {
        return -1.0f;
    }

    /* JADX INFO: renamed from: o0 */
    protected final MediaFormat m35556o0() {
        return this.f42206P;
    }

    /* JADX INFO: renamed from: p0 */
    protected abstract List mo34788p0(MediaCodecSelector mediaCodecSelector, Format format, boolean z2);

    /* JADX INFO: renamed from: q0 */
    protected abstract MediaCodecAdapter.Configuration mo34789q0(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f3);

    /* JADX INFO: renamed from: q1 */
    protected final void m35557q1(long j3) {
        Format format = (Format) this.f42193E0.f42259d.m32900j(j3);
        if (format == null && this.f42197G0 && this.f42206P != null) {
            format = (Format) this.f42193E0.f42259d.m32899i();
        }
        if (format != null) {
            this.f42194F = format;
        } else if (!this.f42207Q || this.f42194F == null) {
            return;
        }
        mo34779M0((Format) Assertions.m32644e(this.f42194F), this.f42206P);
        this.f42207Q = false;
        this.f42197G0 = false;
    }

    /* JADX INFO: renamed from: r0 */
    protected final long m35558r0() {
        return this.f42193E0.f42258c;
    }

    @Override // androidx.media3.exoplayer.Renderer
    public void render(long j3, long j4) throws ExoPlaybackException {
        boolean z2 = false;
        if (this.f42187B0) {
            this.f42187B0 = false;
            m35505S0();
        }
        ExoPlaybackException exoPlaybackException = this.f42189C0;
        if (exoPlaybackException != null) {
            this.f42189C0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.f42249z0) {
                mo34784Y0();
                return;
            }
            if (this.f42192E != null || m35510V0(2)) {
                m35539G0();
                if (this.f42229m0) {
                    TraceUtil.m32914a("bypassRender");
                    while (m35500N(j3, j4)) {
                    }
                    TraceUtil.m32916c();
                } else if (this.f42204N != null) {
                    long jElapsedRealtime = m33454r().elapsedRealtime();
                    TraceUtil.m32914a("drainAndFeed");
                    while (m35520d0(j3, j4) && m35527i1(jElapsedRealtime)) {
                    }
                    while (m35524f0() && m35527i1(jElapsedRealtime)) {
                    }
                    TraceUtil.m32916c();
                } else {
                    this.f42191D0.f40400d += m33442L(j3);
                    m35510V0(1);
                }
                this.f42191D0.m33465c();
            }
        } catch (IllegalStateException e3) {
            if (!m35495D0(e3)) {
                throw e3;
            }
            mo34775I0(e3);
            if (Util.f39943a >= 21 && m35497F0(e3)) {
                z2 = true;
            }
            if (z2) {
                m35543X0();
            }
            throw m33453q(mo35544Y(e3, m35554l0()), this.f42192E, z2, GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED);
        }
    }

    /* JADX INFO: renamed from: s0 */
    protected final long m35559s0() {
        return this.f42193E0.f42257b;
    }

    @Override // androidx.media3.exoplayer.BaseRenderer, androidx.media3.exoplayer.RendererCapabilities
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    /* JADX INFO: renamed from: t0 */
    protected float m35560t0() {
        return this.f42202L;
    }

    /* JADX INFO: renamed from: u0 */
    protected void mo34790u0(DecoderInputBuffer decoderInputBuffer) {
    }

    @Override // androidx.media3.exoplayer.BaseRenderer
    /* JADX INFO: renamed from: z */
    protected void mo33462z() {
        this.f42192E = null;
        m35523e1(OutputStreamInfo.f42255e);
        this.f42188C.clear();
        m35550i0();
    }
}
