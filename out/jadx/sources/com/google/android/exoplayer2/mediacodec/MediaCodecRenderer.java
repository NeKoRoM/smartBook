package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaCryptoException;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.C9702C;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.audio.OggOpusAudioPacketizer;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.drm.AbstractC9844i;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.FrameworkCryptoConfig;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.TimedValueQueue;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.gms.games.GamesStatusCodes;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes11.dex */
@Deprecated
public abstract class MediaCodecRenderer extends BaseRenderer {

    /* JADX INFO: renamed from: H0 */
    private static final byte[] f76445H0 = {0, 0, 1, 103, 66, -64, Ascii.f52493VT, -38, 37, -112, 0, 0, 1, 104, -50, Ascii.f52489SI, 19, 32, 0, 0, 1, 101, -120, -124, Ascii.f52480CR, -50, 113, Ascii.CAN, -96, 0, 47, -65, Ascii.f52483FS, 49, -61, 39, 93, 120};

    /* JADX INFO: renamed from: A */
    private final MediaCodec.BufferInfo f76446A;

    /* JADX INFO: renamed from: A0 */
    private boolean f76447A0;

    /* JADX INFO: renamed from: B */
    private final ArrayDeque f76448B;

    /* JADX INFO: renamed from: B0 */
    private boolean f76449B0;

    /* JADX INFO: renamed from: C */
    private final OggOpusAudioPacketizer f76450C;

    /* JADX INFO: renamed from: C0 */
    private ExoPlaybackException f76451C0;

    /* JADX INFO: renamed from: D */
    private Format f76452D;

    /* JADX INFO: renamed from: D0 */
    protected DecoderCounters f76453D0;

    /* JADX INFO: renamed from: E */
    private Format f76454E;

    /* JADX INFO: renamed from: E0 */
    private OutputStreamInfo f76455E0;

    /* JADX INFO: renamed from: F */
    private DrmSession f76456F;

    /* JADX INFO: renamed from: F0 */
    private long f76457F0;

    /* JADX INFO: renamed from: G */
    private DrmSession f76458G;

    /* JADX INFO: renamed from: G0 */
    private boolean f76459G0;

    /* JADX INFO: renamed from: H */
    private MediaCrypto f76460H;

    /* JADX INFO: renamed from: I */
    private boolean f76461I;

    /* JADX INFO: renamed from: J */
    private long f76462J;

    /* JADX INFO: renamed from: K */
    private float f76463K;

    /* JADX INFO: renamed from: L */
    private float f76464L;

    /* JADX INFO: renamed from: M */
    private MediaCodecAdapter f76465M;

    /* JADX INFO: renamed from: N */
    private Format f76466N;

    /* JADX INFO: renamed from: O */
    private MediaFormat f76467O;

    /* JADX INFO: renamed from: P */
    private boolean f76468P;

    /* JADX INFO: renamed from: Q */
    private float f76469Q;

    /* JADX INFO: renamed from: R */
    private ArrayDeque f76470R;

    /* JADX INFO: renamed from: S */
    private DecoderInitializationException f76471S;

    /* JADX INFO: renamed from: T */
    private MediaCodecInfo f76472T;

    /* JADX INFO: renamed from: U */
    private int f76473U;

    /* JADX INFO: renamed from: V */
    private boolean f76474V;

    /* JADX INFO: renamed from: W */
    private boolean f76475W;

    /* JADX INFO: renamed from: X */
    private boolean f76476X;

    /* JADX INFO: renamed from: Y */
    private boolean f76477Y;

    /* JADX INFO: renamed from: Z */
    private boolean f76478Z;

    /* JADX INFO: renamed from: a0 */
    private boolean f76479a0;

    /* JADX INFO: renamed from: b0 */
    private boolean f76480b0;

    /* JADX INFO: renamed from: c0 */
    private boolean f76481c0;

    /* JADX INFO: renamed from: d0 */
    private boolean f76482d0;

    /* JADX INFO: renamed from: e0 */
    private boolean f76483e0;

    /* JADX INFO: renamed from: f0 */
    private C2Mp3TimestampTracker f76484f0;

    /* JADX INFO: renamed from: g0 */
    private long f76485g0;

    /* JADX INFO: renamed from: h0 */
    private int f76486h0;

    /* JADX INFO: renamed from: i0 */
    private int f76487i0;

    /* JADX INFO: renamed from: j0 */
    private ByteBuffer f76488j0;

    /* JADX INFO: renamed from: k0 */
    private boolean f76489k0;

    /* JADX INFO: renamed from: l0 */
    private boolean f76490l0;

    /* JADX INFO: renamed from: m0 */
    private boolean f76491m0;

    /* JADX INFO: renamed from: n0 */
    private boolean f76492n0;

    /* JADX INFO: renamed from: o0 */
    private boolean f76493o0;

    /* JADX INFO: renamed from: p0 */
    private boolean f76494p0;

    /* JADX INFO: renamed from: q0 */
    private int f76495q0;

    /* JADX INFO: renamed from: r */
    private final MediaCodecAdapter.Factory f76496r;

    /* JADX INFO: renamed from: r0 */
    private int f76497r0;

    /* JADX INFO: renamed from: s */
    private final MediaCodecSelector f76498s;

    /* JADX INFO: renamed from: s0 */
    private int f76499s0;

    /* JADX INFO: renamed from: t */
    private final boolean f76500t;

    /* JADX INFO: renamed from: t0 */
    private boolean f76501t0;

    /* JADX INFO: renamed from: u */
    private final float f76502u;

    /* JADX INFO: renamed from: u0 */
    private boolean f76503u0;

    /* JADX INFO: renamed from: v */
    private final DecoderInputBuffer f76504v;

    /* JADX INFO: renamed from: v0 */
    private boolean f76505v0;

    /* JADX INFO: renamed from: w */
    private final DecoderInputBuffer f76506w;

    /* JADX INFO: renamed from: w0 */
    private long f76507w0;

    /* JADX INFO: renamed from: x */
    private final DecoderInputBuffer f76508x;

    /* JADX INFO: renamed from: x0 */
    private long f76509x0;

    /* JADX INFO: renamed from: y */
    private final BatchBuffer f76510y;

    /* JADX INFO: renamed from: y0 */
    private boolean f76511y0;

    /* JADX INFO: renamed from: z */
    private final ArrayList f76512z;

    /* JADX INFO: renamed from: z0 */
    private boolean f76513z0;

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static final class Api31 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static void m70209a(MediaCodecAdapter.Configuration configuration, PlayerId playerId) {
            LogSessionId logSessionIdM68574a = playerId.m68574a();
            if (logSessionIdM68574a.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
                return;
            }
            configuration.f76427b.setString("log-session-id", logSessionIdM68574a.getStringId());
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class DecoderInitializationException extends Exception {

        /* JADX INFO: renamed from: b */
        public final String f76514b;

        /* JADX INFO: renamed from: c */
        public final boolean f76515c;

        /* JADX INFO: renamed from: d */
        public final MediaCodecInfo f76516d;

        /* JADX INFO: renamed from: f */
        public final String f76517f;

        /* JADX INFO: renamed from: g */
        public final DecoderInitializationException f76518g;

        public DecoderInitializationException(Format format, Throwable th, boolean z2, int i3) {
            this("Decoder init failed: [" + i3 + "], " + format, th, format.f73597n, z2, null, m70211b(i3), null);
        }

        public DecoderInitializationException(Format format, Throwable th, boolean z2, MediaCodecInfo mediaCodecInfo) {
            this("Decoder init failed: " + mediaCodecInfo.f76434a + ", " + format, th, format.f73597n, z2, mediaCodecInfo, Util.f80617a >= 21 ? m70213d(th) : null, null);
        }

        private DecoderInitializationException(String str, Throwable th, String str2, boolean z2, MediaCodecInfo mediaCodecInfo, String str3, DecoderInitializationException decoderInitializationException) {
            super(str, th);
            this.f76514b = str2;
            this.f76515c = z2;
            this.f76516d = mediaCodecInfo;
            this.f76517f = str3;
            this.f76518g = decoderInitializationException;
        }

        /* JADX INFO: renamed from: b */
        private static String m70211b(int i3) {
            return "com.google.android.exoplayer2.mediacodec.MediaCodecRenderer_" + (i3 < 0 ? "neg_" : "") + Math.abs(i3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public DecoderInitializationException m70212c(DecoderInitializationException decoderInitializationException) {
            return new DecoderInitializationException(getMessage(), getCause(), this.f76514b, this.f76515c, this.f76516d, this.f76517f, decoderInitializationException);
        }

        /* JADX INFO: renamed from: d */
        private static String m70213d(Throwable th) {
            if (th instanceof MediaCodec.CodecException) {
                return ((MediaCodec.CodecException) th).getDiagnosticInfo();
            }
            return null;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class OutputStreamInfo {

        /* JADX INFO: renamed from: e */
        public static final OutputStreamInfo f76519e = new OutputStreamInfo(C16907C.TIME_UNSET, C16907C.TIME_UNSET, C16907C.TIME_UNSET);

        /* JADX INFO: renamed from: a */
        public final long f76520a;

        /* JADX INFO: renamed from: b */
        public final long f76521b;

        /* JADX INFO: renamed from: c */
        public final long f76522c;

        /* JADX INFO: renamed from: d */
        public final TimedValueQueue f76523d = new TimedValueQueue();

        public OutputStreamInfo(long j3, long j4, long j5) {
            this.f76520a = j3;
            this.f76521b = j4;
            this.f76522c = j5;
        }
    }

    /* JADX INFO: renamed from: B */
    private void m70146B() throws ExoPlaybackException {
        String str;
        Assertions.m73588g(!this.f76511y0);
        FormatHolder formatHolderM67214k = m67214k();
        this.f76508x.mo69043b();
        do {
            this.f76508x.mo69043b();
            int iM67228y = m67228y(formatHolderM67214k, this.f76508x, 0);
            if (iM67228y == -5) {
                mo68927w0(formatHolderM67214k);
                return;
            }
            if (iM67228y != -4) {
                if (iM67228y != -3) {
                    throw new IllegalStateException();
                }
                return;
            }
            if (this.f76508x.m69048h()) {
                this.f76511y0 = true;
                return;
            }
            if (this.f76447A0) {
                Format format = (Format) Assertions.m73586e(this.f76452D);
                this.f76454E = format;
                mo68928x0(format, null);
                this.f76447A0 = false;
            }
            this.f76508x.m69063p();
            Format format2 = this.f76452D;
            if (format2 != null && (str = format2.f73597n) != null && str.equals(MimeTypes.AUDIO_OPUS)) {
                this.f76450C.m68949a(this.f76508x, this.f76452D.f73599p);
            }
        } while (this.f76510y.m70094s(this.f76508x));
        this.f76492n0 = true;
    }

    /* JADX INFO: renamed from: C */
    private boolean m70147C(long j3, long j4) throws ExoPlaybackException {
        Assertions.m73588g(!this.f76513z0);
        if (this.f76510y.m70098x()) {
            BatchBuffer batchBuffer = this.f76510y;
            if (!mo68914E0(j3, j4, null, batchBuffer.f75032f, this.f76487i0, 0, batchBuffer.m70097w(), this.f76510y.m70095u(), this.f76510y.m69047g(), this.f76510y.m69048h(), this.f76454E)) {
                return false;
            }
            mo70208z0(this.f76510y.m70096v());
            this.f76510y.mo69043b();
        }
        if (this.f76511y0) {
            this.f76513z0 = true;
            return false;
        }
        if (this.f76492n0) {
            Assertions.m73588g(this.f76510y.m70094s(this.f76508x));
            this.f76492n0 = false;
        }
        if (this.f76493o0) {
            if (this.f76510y.m70098x()) {
                return true;
            }
            m70163O();
            this.f76493o0 = false;
            m70207r0();
            if (!this.f76491m0) {
                return false;
            }
        }
        m70146B();
        if (this.f76510y.m70098x()) {
            this.f76510y.m69063p();
        }
        return this.f76510y.m70098x() || this.f76511y0 || this.f76493o0;
    }

    /* JADX INFO: renamed from: D0 */
    private void m70148D0() throws ExoPlaybackException {
        int i3 = this.f76499s0;
        if (i3 == 1) {
            m70174V();
            return;
        }
        if (i3 == 2) {
            m70174V();
            m70178a1();
        } else if (i3 == 3) {
            m70155H0();
        } else {
            this.f76513z0 = true;
            mo68915J0();
        }
    }

    /* JADX INFO: renamed from: E */
    private int m70149E(String str) {
        int i3 = Util.f80617a;
        if (i3 <= 25 && "OMX.Exynos.avc.dec.secure".equals(str)) {
            String str2 = Util.f80620d;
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
        String str3 = Util.f80618b;
        return ("flounder".equals(str3) || "flounder_lte".equals(str3) || "grouper".equals(str3) || "tilapia".equals(str3)) ? 1 : 0;
    }

    /* JADX INFO: renamed from: F */
    private static boolean m70150F(String str, Format format) {
        return Util.f80617a < 21 && format.f73599p.isEmpty() && "OMX.MTK.VIDEO.DECODER.AVC".equals(str);
    }

    /* JADX INFO: renamed from: F0 */
    private void m70151F0() {
        this.f76505v0 = true;
        MediaFormat mediaFormatMo70045f = this.f76465M.mo70045f();
        if (this.f76473U != 0 && mediaFormatMo70045f.getInteger("width") == 32 && mediaFormatMo70045f.getInteger("height") == 32) {
            this.f76482d0 = true;
            return;
        }
        if (this.f76480b0) {
            mediaFormatMo70045f.setInteger("channel-count", 1);
        }
        this.f76467O = mediaFormatMo70045f;
        this.f76468P = true;
    }

    /* JADX INFO: renamed from: G */
    private static boolean m70152G(String str) {
        if (Util.f80617a < 21 && "OMX.SEC.mp3.dec".equals(str) && "samsung".equals(Util.f80619c)) {
            String str2 = Util.f80618b;
            if (str2.startsWith("baffin") || str2.startsWith("grand") || str2.startsWith("fortuna") || str2.startsWith("gprimelte") || str2.startsWith("j2y18lte") || str2.startsWith("ms01")) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: G0 */
    private boolean m70153G0(int i3) throws ExoPlaybackException {
        FormatHolder formatHolderM67214k = m67214k();
        this.f76504v.mo69043b();
        int iM67228y = m67228y(formatHolderM67214k, this.f76504v, i3 | 4);
        if (iM67228y == -5) {
            mo68927w0(formatHolderM67214k);
            return true;
        }
        if (iM67228y != -4 || !this.f76504v.m69048h()) {
            return false;
        }
        this.f76511y0 = true;
        m70148D0();
        return false;
    }

    /* JADX INFO: renamed from: H */
    private static boolean m70154H(String str) {
        int i3 = Util.f80617a;
        if (i3 > 23 || !"OMX.google.vorbis.decoder".equals(str)) {
            if (i3 <= 19) {
                String str2 = Util.f80618b;
                if (("hb2000".equals(str2) || "stvm8".equals(str2)) && ("OMX.amlogic.avc.decoder.awesome".equals(str) || "OMX.amlogic.avc.decoder.awesome.secure".equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: H0 */
    private void m70155H0() throws ExoPlaybackException {
        m70188I0();
        m70207r0();
    }

    /* JADX INFO: renamed from: I */
    private static boolean m70156I(String str) {
        return Util.f80617a == 21 && "OMX.google.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: J */
    private static boolean m70157J(MediaCodecInfo mediaCodecInfo) {
        String str = mediaCodecInfo.f76434a;
        int i3 = Util.f80617a;
        return (i3 <= 25 && "OMX.rk.video_decoder.avc".equals(str)) || (i3 <= 17 && "OMX.allwinner.video.decoder.avc".equals(str)) || ((i3 <= 29 && ("OMX.broadcom.video_decoder.tunnel".equals(str) || "OMX.broadcom.video_decoder.tunnel.secure".equals(str) || "OMX.bcm.vdec.avc.tunnel".equals(str) || "OMX.bcm.vdec.avc.tunnel.secure".equals(str) || "OMX.bcm.vdec.hevc.tunnel".equals(str) || "OMX.bcm.vdec.hevc.tunnel.secure".equals(str))) || ("Amazon".equals(Util.f80619c) && "AFTS".equals(Util.f80620d) && mediaCodecInfo.f76440g));
    }

    /* JADX INFO: renamed from: K */
    private static boolean m70158K(String str) {
        int i3 = Util.f80617a;
        return i3 < 18 || (i3 == 18 && ("OMX.SEC.avc.dec".equals(str) || "OMX.SEC.avc.dec.secure".equals(str))) || (i3 == 19 && Util.f80620d.startsWith("SM-G800") && ("OMX.Exynos.avc.dec".equals(str) || "OMX.Exynos.avc.dec.secure".equals(str)));
    }

    /* JADX INFO: renamed from: L */
    private static boolean m70159L(String str, Format format) {
        return Util.f80617a <= 18 && format.f73576A == 1 && "OMX.MTK.AUDIO.DECODER.MP3".equals(str);
    }

    /* JADX INFO: renamed from: M */
    private static boolean m70160M(String str) {
        return Util.f80617a == 29 && "c2.android.aac.decoder".equals(str);
    }

    /* JADX INFO: renamed from: M0 */
    private void m70161M0() {
        this.f76486h0 = -1;
        this.f76506w.f75032f = null;
    }

    /* JADX INFO: renamed from: N0 */
    private void m70162N0() {
        this.f76487i0 = -1;
        this.f76488j0 = null;
    }

    /* JADX INFO: renamed from: O */
    private void m70163O() {
        this.f76493o0 = false;
        this.f76510y.mo69043b();
        this.f76508x.mo69043b();
        this.f76492n0 = false;
        this.f76491m0 = false;
        this.f76450C.m68950d();
    }

    /* JADX INFO: renamed from: O0 */
    private void m70164O0(DrmSession drmSession) {
        AbstractC9844i.m69254a(this.f76456F, drmSession);
        this.f76456F = drmSession;
    }

    /* JADX INFO: renamed from: P */
    private boolean m70165P() {
        if (this.f76501t0) {
            this.f76497r0 = 1;
            if (this.f76475W || this.f76477Y) {
                this.f76499s0 = 3;
                return false;
            }
            this.f76499s0 = 1;
        }
        return true;
    }

    /* JADX INFO: renamed from: P0 */
    private void m70166P0(OutputStreamInfo outputStreamInfo) {
        this.f76455E0 = outputStreamInfo;
        long j3 = outputStreamInfo.f76522c;
        if (j3 != C16907C.TIME_UNSET) {
            this.f76459G0 = true;
            mo68929y0(j3);
        }
    }

    /* JADX INFO: renamed from: Q */
    private void m70167Q() throws ExoPlaybackException {
        if (!this.f76501t0) {
            m70155H0();
        } else {
            this.f76497r0 = 1;
            this.f76499s0 = 3;
        }
    }

    /* JADX INFO: renamed from: R */
    private boolean m70168R() throws ExoPlaybackException {
        if (this.f76501t0) {
            this.f76497r0 = 1;
            if (this.f76475W || this.f76477Y) {
                this.f76499s0 = 3;
                return false;
            }
            this.f76499s0 = 2;
        } else {
            m70178a1();
        }
        return true;
    }

    /* JADX INFO: renamed from: S */
    private boolean m70169S(long j3, long j4) throws ExoPlaybackException {
        boolean z2;
        boolean zMo68914E0;
        int iMo70043d;
        if (!m70179j0()) {
            if (this.f76478Z && this.f76503u0) {
                try {
                    iMo70043d = this.f76465M.mo70043d(this.f76446A);
                } catch (IllegalStateException unused) {
                    m70148D0();
                    if (this.f76513z0) {
                        m70188I0();
                    }
                    return false;
                }
            } else {
                iMo70043d = this.f76465M.mo70043d(this.f76446A);
            }
            if (iMo70043d < 0) {
                if (iMo70043d == -2) {
                    m70151F0();
                    return true;
                }
                if (this.f76483e0 && (this.f76511y0 || this.f76497r0 == 2)) {
                    m70148D0();
                }
                return false;
            }
            if (this.f76482d0) {
                this.f76482d0 = false;
                this.f76465M.mo70044e(iMo70043d, false);
                return true;
            }
            MediaCodec.BufferInfo bufferInfo = this.f76446A;
            if (bufferInfo.size == 0 && (bufferInfo.flags & 4) != 0) {
                m70148D0();
                return false;
            }
            this.f76487i0 = iMo70043d;
            ByteBuffer byteBufferMo70050k = this.f76465M.mo70050k(iMo70043d);
            this.f76488j0 = byteBufferMo70050k;
            if (byteBufferMo70050k != null) {
                byteBufferMo70050k.position(this.f76446A.offset);
                ByteBuffer byteBuffer = this.f76488j0;
                MediaCodec.BufferInfo bufferInfo2 = this.f76446A;
                byteBuffer.limit(bufferInfo2.offset + bufferInfo2.size);
            }
            if (this.f76479a0) {
                MediaCodec.BufferInfo bufferInfo3 = this.f76446A;
                if (bufferInfo3.presentationTimeUs == 0 && (bufferInfo3.flags & 4) != 0) {
                    long j5 = this.f76507w0;
                    if (j5 != C16907C.TIME_UNSET) {
                        bufferInfo3.presentationTimeUs = j5;
                    }
                }
            }
            this.f76489k0 = m70182n0(this.f76446A.presentationTimeUs);
            long j6 = this.f76509x0;
            long j7 = this.f76446A.presentationTimeUs;
            this.f76490l0 = j6 == j7;
            m70201b1(j7);
        }
        if (this.f76478Z && this.f76503u0) {
            try {
                MediaCodecAdapter mediaCodecAdapter = this.f76465M;
                ByteBuffer byteBuffer2 = this.f76488j0;
                int i3 = this.f76487i0;
                MediaCodec.BufferInfo bufferInfo4 = this.f76446A;
                z2 = false;
                try {
                    zMo68914E0 = mo68914E0(j3, j4, mediaCodecAdapter, byteBuffer2, i3, bufferInfo4.flags, 1, bufferInfo4.presentationTimeUs, this.f76489k0, this.f76490l0, this.f76454E);
                } catch (IllegalStateException unused2) {
                    m70148D0();
                    if (this.f76513z0) {
                        m70188I0();
                    }
                    return z2;
                }
            } catch (IllegalStateException unused3) {
                z2 = false;
            }
        } else {
            z2 = false;
            MediaCodecAdapter mediaCodecAdapter2 = this.f76465M;
            ByteBuffer byteBuffer3 = this.f76488j0;
            int i4 = this.f76487i0;
            MediaCodec.BufferInfo bufferInfo5 = this.f76446A;
            zMo68914E0 = mo68914E0(j3, j4, mediaCodecAdapter2, byteBuffer3, i4, bufferInfo5.flags, 1, bufferInfo5.presentationTimeUs, this.f76489k0, this.f76490l0, this.f76454E);
        }
        if (zMo68914E0) {
            mo70208z0(this.f76446A.presentationTimeUs);
            boolean z3 = (this.f76446A.flags & 4) != 0;
            m70162N0();
            if (!z3) {
                return true;
            }
            m70148D0();
        }
        return z2;
    }

    /* JADX INFO: renamed from: S0 */
    private void m70170S0(DrmSession drmSession) {
        AbstractC9844i.m69254a(this.f76458G, drmSession);
        this.f76458G = drmSession;
    }

    /* JADX INFO: renamed from: T */
    private boolean m70171T(MediaCodecInfo mediaCodecInfo, Format format, DrmSession drmSession, DrmSession drmSession2) {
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
            if (!drmSession2.getSchemeUuid().equals(drmSession.getSchemeUuid()) || Util.f80617a < 23) {
                return true;
            }
            UUID uuid = C9702C.f73346e;
            if (!uuid.equals(drmSession.getSchemeUuid()) && !uuid.equals(drmSession2.getSchemeUuid())) {
                return !mediaCodecInfo.f76440g && (frameworkCryptoConfig.f75178c ? false : drmSession2.requiresSecureDecoder(format.f73597n));
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: T0 */
    private boolean m70172T0(long j3) {
        return this.f76462J == C16907C.TIME_UNSET || SystemClock.elapsedRealtime() - j3 < this.f76462J;
    }

    /* JADX INFO: renamed from: U */
    private boolean m70173U() throws ExoPlaybackException {
        int i3;
        if (this.f76465M == null || (i3 = this.f76497r0) == 2 || this.f76511y0) {
            return false;
        }
        if (i3 == 0 && m70195V0()) {
            m70167Q();
        }
        if (this.f76486h0 < 0) {
            int iMo70049j = this.f76465M.mo70049j();
            this.f76486h0 = iMo70049j;
            if (iMo70049j < 0) {
                return false;
            }
            this.f76506w.f75032f = this.f76465M.mo70046g(iMo70049j);
            this.f76506w.mo69043b();
        }
        if (this.f76497r0 == 1) {
            if (!this.f76483e0) {
                this.f76503u0 = true;
                this.f76465M.mo70048i(this.f76486h0, 0, 0, 0L, 4);
                m70161M0();
            }
            this.f76497r0 = 2;
            return false;
        }
        if (this.f76481c0) {
            this.f76481c0 = false;
            ByteBuffer byteBuffer = this.f76506w.f75032f;
            byte[] bArr = f76445H0;
            byteBuffer.put(bArr);
            this.f76465M.mo70048i(this.f76486h0, 0, bArr.length, 0L, 0);
            m70161M0();
            this.f76501t0 = true;
            return true;
        }
        if (this.f76495q0 == 1) {
            for (int i4 = 0; i4 < this.f76466N.f73599p.size(); i4++) {
                this.f76506w.f75032f.put((byte[]) this.f76466N.f73599p.get(i4));
            }
            this.f76495q0 = 2;
        }
        int iPosition = this.f76506w.f75032f.position();
        FormatHolder formatHolderM67214k = m67214k();
        try {
            int iM67228y = m67228y(formatHolderM67214k, this.f76506w, 0);
            if (hasReadStreamToEnd() || this.f76506w.m69051k()) {
                this.f76509x0 = this.f76507w0;
            }
            if (iM67228y == -3) {
                return false;
            }
            if (iM67228y == -5) {
                if (this.f76495q0 == 2) {
                    this.f76506w.mo69043b();
                    this.f76495q0 = 1;
                }
                mo68927w0(formatHolderM67214k);
                return true;
            }
            if (this.f76506w.m69048h()) {
                if (this.f76495q0 == 2) {
                    this.f76506w.mo69043b();
                    this.f76495q0 = 1;
                }
                this.f76511y0 = true;
                if (!this.f76501t0) {
                    m70148D0();
                    return false;
                }
                try {
                    if (!this.f76483e0) {
                        this.f76503u0 = true;
                        this.f76465M.mo70048i(this.f76486h0, 0, 0, 0L, 4);
                        m70161M0();
                    }
                    return false;
                } catch (MediaCodec.CryptoException e3) {
                    throw m67211h(e3, this.f76452D, Util.m73989Q(e3.getErrorCode()));
                }
            }
            if (!this.f76501t0 && !this.f76506w.m69050j()) {
                this.f76506w.mo69043b();
                if (this.f76495q0 == 2) {
                    this.f76495q0 = 1;
                }
                return true;
            }
            boolean zM69064q = this.f76506w.m69064q();
            if (zM69064q) {
                this.f76506w.f75031d.m69054b(iPosition);
            }
            if (this.f76474V && !zM69064q) {
                NalUnitUtil.m73786b(this.f76506w.f75032f);
                if (this.f76506w.f75032f.position() == 0) {
                    return true;
                }
                this.f76474V = false;
            }
            DecoderInputBuffer decoderInputBuffer = this.f76506w;
            long jM70103d = decoderInputBuffer.f75034h;
            C2Mp3TimestampTracker c2Mp3TimestampTracker = this.f76484f0;
            if (c2Mp3TimestampTracker != null) {
                jM70103d = c2Mp3TimestampTracker.m70103d(this.f76452D, decoderInputBuffer);
                this.f76507w0 = Math.max(this.f76507w0, this.f76484f0.m70101b(this.f76452D));
            }
            long j3 = jM70103d;
            if (this.f76506w.m69047g()) {
                this.f76512z.add(Long.valueOf(j3));
            }
            if (this.f76447A0) {
                if (this.f76448B.isEmpty()) {
                    this.f76455E0.f76523d.m73931a(j3, this.f76452D);
                } else {
                    ((OutputStreamInfo) this.f76448B.peekLast()).f76523d.m73931a(j3, this.f76452D);
                }
                this.f76447A0 = false;
            }
            this.f76507w0 = Math.max(this.f76507w0, j3);
            this.f76506w.m69063p();
            if (this.f76506w.m69046e()) {
                mo70205i0(this.f76506w);
            }
            mo68912B0(this.f76506w);
            try {
                if (zM69064q) {
                    this.f76465M.mo70051l(this.f76486h0, 0, this.f76506w.f75031d, j3, 0);
                } else {
                    this.f76465M.mo70048i(this.f76486h0, 0, this.f76506w.f75032f.limit(), j3, 0);
                }
                m70161M0();
                this.f76501t0 = true;
                this.f76495q0 = 0;
                this.f76453D0.f75020c++;
                return true;
            } catch (MediaCodec.CryptoException e4) {
                throw m67211h(e4, this.f76452D, Util.m73989Q(e4.getErrorCode()));
            }
        } catch (DecoderInputBuffer.InsufficientCapacityException e5) {
            mo68924t0(e5);
            m70153G0(0);
            m70174V();
            return true;
        }
    }

    /* JADX INFO: renamed from: V */
    private void m70174V() {
        try {
            this.f76465M.flush();
        } finally {
            mo70189K0();
        }
    }

    /* JADX INFO: renamed from: Y */
    private List m70175Y(boolean z2) {
        List listMo68919e0 = mo68919e0(this.f76498s, this.f76452D, z2);
        if (listMo68919e0.isEmpty() && z2) {
            listMo68919e0 = mo68919e0(this.f76498s, this.f76452D, false);
            if (!listMo68919e0.isEmpty()) {
                Log.m73742i("MediaCodecRenderer", "Drm session requires secure decoder for " + this.f76452D.f73597n + ", but no secure decoder available. Trying to proceed with " + listMo68919e0 + ".");
            }
        }
        return listMo68919e0;
    }

    /* JADX INFO: renamed from: Y0 */
    protected static boolean m70176Y0(Format format) {
        int i3 = format.f73584I;
        return i3 == 0 || i3 == 2;
    }

    /* JADX INFO: renamed from: Z0 */
    private boolean m70177Z0(Format format) throws ExoPlaybackException {
        if (Util.f80617a >= 23 && this.f76465M != null && this.f76499s0 != 3 && getState() != 0) {
            float fMo68918c0 = mo68918c0(this.f76464L, format, m67217n());
            float f3 = this.f76469Q;
            if (f3 == fMo68918c0) {
                return true;
            }
            if (fMo68918c0 == -1.0f) {
                m70167Q();
                return false;
            }
            if (f3 == -1.0f && fMo68918c0 <= this.f76502u) {
                return true;
            }
            Bundle bundle = new Bundle();
            bundle.putFloat("operating-rate", fMo68918c0);
            this.f76465M.mo70041b(bundle);
            this.f76469Q = fMo68918c0;
        }
        return true;
    }

    /* JADX INFO: renamed from: a1 */
    private void m70178a1() throws ExoPlaybackException {
        CryptoConfig cryptoConfig = this.f76458G.getCryptoConfig();
        if (cryptoConfig instanceof FrameworkCryptoConfig) {
            try {
                this.f76460H.setMediaDrmSession(((FrameworkCryptoConfig) cryptoConfig).f75177b);
            } catch (MediaCryptoException e3) {
                throw m67211h(e3, this.f76452D, 6006);
            }
        }
        m70164O0(this.f76458G);
        this.f76497r0 = 0;
        this.f76499s0 = 0;
    }

    /* JADX INFO: renamed from: j0 */
    private boolean m70179j0() {
        return this.f76487i0 >= 0;
    }

    /* JADX INFO: renamed from: k0 */
    private void m70180k0(Format format) {
        m70163O();
        String str = format.f73597n;
        if (MimeTypes.AUDIO_AAC.equals(str) || MimeTypes.AUDIO_MPEG.equals(str) || MimeTypes.AUDIO_OPUS.equals(str)) {
            this.f76510y.m70099y(32);
        } else {
            this.f76510y.m70099y(1);
        }
        this.f76491m0 = true;
    }

    /* JADX INFO: renamed from: l0 */
    private void m70181l0(MediaCodecInfo mediaCodecInfo, MediaCrypto mediaCrypto) {
        String str = mediaCodecInfo.f76434a;
        int i3 = Util.f80617a;
        float fMo68918c0 = i3 < 23 ? -1.0f : mo68918c0(this.f76464L, this.f76452D, m67217n());
        float f3 = fMo68918c0 > this.f76502u ? fMo68918c0 : -1.0f;
        mo70187C0(this.f76452D);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        MediaCodecAdapter.Configuration configurationMo68920f0 = mo68920f0(mediaCodecInfo, this.f76452D, mediaCrypto, f3);
        if (i3 >= 31) {
            Api31.m70209a(configurationMo68920f0, m67216m());
        }
        try {
            TraceUtil.m73948a("createCodec:" + str);
            this.f76465M = this.f76496r.mo70057a(configurationMo68920f0);
            TraceUtil.m73950c();
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            if (!mediaCodecInfo.m70141o(this.f76452D)) {
                Log.m73742i("MediaCodecRenderer", Util.m73963D("Format exceeds selected codec's capabilities [%s, %s]", Format.m67569j(this.f76452D), str));
            }
            this.f76472T = mediaCodecInfo;
            this.f76469Q = f3;
            this.f76466N = this.f76452D;
            this.f76473U = m70149E(str);
            this.f76474V = m70150F(str, this.f76466N);
            this.f76475W = m70158K(str);
            this.f76476X = m70160M(str);
            this.f76477Y = m70154H(str);
            this.f76478Z = m70156I(str);
            this.f76479a0 = m70152G(str);
            this.f76480b0 = m70159L(str, this.f76466N);
            this.f76483e0 = m70157J(mediaCodecInfo) || mo70200b0();
            if (this.f76465M.mo70040a()) {
                this.f76494p0 = true;
                this.f76495q0 = 1;
                this.f76481c0 = this.f76473U != 0;
            }
            if ("c2.android.mp3.decoder".equals(mediaCodecInfo.f76434a)) {
                this.f76484f0 = new C2Mp3TimestampTracker();
            }
            if (getState() == 2) {
                this.f76485g0 = SystemClock.elapsedRealtime() + 1000;
            }
            this.f76453D0.f75018a++;
            mo68925u0(str, configurationMo68920f0, jElapsedRealtime2, jElapsedRealtime2 - jElapsedRealtime);
        } catch (Throwable th) {
            TraceUtil.m73950c();
            throw th;
        }
    }

    /* JADX INFO: renamed from: n0 */
    private boolean m70182n0(long j3) {
        int size = this.f76512z.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (((Long) this.f76512z.get(i3)).longValue() == j3) {
                this.f76512z.remove(i3);
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o0 */
    private static boolean m70183o0(IllegalStateException illegalStateException) {
        if (Util.f80617a >= 21 && m70184p0(illegalStateException)) {
            return true;
        }
        StackTraceElement[] stackTrace = illegalStateException.getStackTrace();
        return stackTrace.length > 0 && stackTrace[0].getClassName().equals("android.media.MediaCodec");
    }

    /* JADX INFO: renamed from: p0 */
    private static boolean m70184p0(IllegalStateException illegalStateException) {
        return illegalStateException instanceof MediaCodec.CodecException;
    }

    /* JADX INFO: renamed from: q0 */
    private static boolean m70185q0(IllegalStateException illegalStateException) {
        if (illegalStateException instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) illegalStateException).isRecoverable();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x009e  */
    /* JADX WARN: Code duplicated, block: B:36:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:60:0x004a A[SYNTHETIC] */
    /* JADX INFO: renamed from: s0 */
    private void m70186s0(MediaCrypto mediaCrypto, boolean z2) throws DecoderInitializationException {
        DecoderInitializationException decoderInitializationException;
        DecoderInitializationException decoderInitializationException2;
        if (this.f76470R == null) {
            try {
                List listM70175Y = m70175Y(z2);
                ArrayDeque arrayDeque = new ArrayDeque();
                this.f76470R = arrayDeque;
                if (this.f76500t) {
                    arrayDeque.addAll(listM70175Y);
                } else if (!listM70175Y.isEmpty()) {
                    this.f76470R.add((MediaCodecInfo) listM70175Y.get(0));
                }
                this.f76471S = null;
            } catch (MediaCodecUtil.DecoderQueryException e3) {
                throw new DecoderInitializationException(this.f76452D, e3, z2, -49998);
            }
        }
        if (this.f76470R.isEmpty()) {
            throw new DecoderInitializationException(this.f76452D, (Throwable) null, z2, -49999);
        }
        MediaCodecInfo mediaCodecInfo = (MediaCodecInfo) this.f76470R.peekFirst();
        while (this.f76465M == null) {
            MediaCodecInfo mediaCodecInfo2 = (MediaCodecInfo) this.f76470R.peekFirst();
            if (!mo70194U0(mediaCodecInfo2)) {
                return;
            }
            try {
                m70181l0(mediaCodecInfo2, mediaCrypto);
            } catch (Exception e4) {
                if (mediaCodecInfo2 != mediaCodecInfo) {
                    throw e4;
                }
                try {
                    Log.m73742i("MediaCodecRenderer", "Preferred decoder instantiation failed. Sleeping for 50ms then retrying.");
                    Thread.sleep(50L);
                    m70181l0(mediaCodecInfo2, mediaCrypto);
                } catch (Exception e5) {
                    Log.m73743j("MediaCodecRenderer", "Failed to initialize decoder: " + mediaCodecInfo2, e5);
                    this.f76470R.removeFirst();
                    decoderInitializationException = new DecoderInitializationException(this.f76452D, e5, z2, mediaCodecInfo2);
                    mo68924t0(decoderInitializationException);
                    decoderInitializationException2 = this.f76471S;
                    if (decoderInitializationException2 == null) {
                        this.f76471S = decoderInitializationException;
                    } else {
                        this.f76471S = decoderInitializationException2.m70212c(decoderInitializationException);
                    }
                    if (!this.f76470R.isEmpty()) {
                        throw this.f76471S;
                    }
                }
                Log.m73743j("MediaCodecRenderer", "Failed to initialize decoder: " + mediaCodecInfo2, e5);
                this.f76470R.removeFirst();
                decoderInitializationException = new DecoderInitializationException(this.f76452D, e5, z2, mediaCodecInfo2);
                mo68924t0(decoderInitializationException);
                decoderInitializationException2 = this.f76471S;
                if (decoderInitializationException2 == null) {
                    this.f76471S = decoderInitializationException;
                } else {
                    this.f76471S = decoderInitializationException2.m70212c(decoderInitializationException);
                }
                if (!this.f76470R.isEmpty()) {
                    throw this.f76471S;
                }
            }
        }
        this.f76470R = null;
    }

    /* JADX INFO: renamed from: A0 */
    protected void mo68911A0() {
    }

    /* JADX INFO: renamed from: B0 */
    protected void mo68912B0(DecoderInputBuffer decoderInputBuffer) {
    }

    /* JADX INFO: renamed from: C0 */
    protected void mo70187C0(Format format) {
    }

    /* JADX INFO: renamed from: D */
    protected DecoderReuseEvaluation mo68913D(MediaCodecInfo mediaCodecInfo, Format format, Format format2) {
        return new DecoderReuseEvaluation(mediaCodecInfo.f76434a, format, format2, 0, 1);
    }

    /* JADX INFO: renamed from: E0 */
    protected abstract boolean mo68914E0(long j3, long j4, MediaCodecAdapter mediaCodecAdapter, ByteBuffer byteBuffer, int i3, int i4, int i5, long j5, boolean z2, boolean z3, Format format);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: I0 */
    protected void m70188I0() {
        try {
            MediaCodecAdapter mediaCodecAdapter = this.f76465M;
            if (mediaCodecAdapter != null) {
                mediaCodecAdapter.release();
                this.f76453D0.f75019b++;
                mo68926v0(this.f76472T.f76434a);
            }
            this.f76465M = null;
            try {
                MediaCrypto mediaCrypto = this.f76460H;
                if (mediaCrypto != null) {
                    mediaCrypto.release();
                }
            } finally {
                this.f76460H = null;
                m70164O0(null);
                m70190L0();
            }
        } catch (Throwable th) {
            this.f76465M = null;
            try {
                MediaCrypto mediaCrypto2 = this.f76460H;
                if (mediaCrypto2 != null) {
                    mediaCrypto2.release();
                }
                throw th;
            } finally {
                this.f76460H = null;
                m70164O0(null);
                m70190L0();
            }
        }
    }

    /* JADX INFO: renamed from: J0 */
    protected void mo68915J0() {
    }

    /* JADX INFO: renamed from: K0 */
    protected void mo70189K0() {
        m70161M0();
        m70162N0();
        this.f76485g0 = C16907C.TIME_UNSET;
        this.f76503u0 = false;
        this.f76501t0 = false;
        this.f76481c0 = false;
        this.f76482d0 = false;
        this.f76489k0 = false;
        this.f76490l0 = false;
        this.f76512z.clear();
        this.f76507w0 = C16907C.TIME_UNSET;
        this.f76509x0 = C16907C.TIME_UNSET;
        this.f76457F0 = C16907C.TIME_UNSET;
        C2Mp3TimestampTracker c2Mp3TimestampTracker = this.f76484f0;
        if (c2Mp3TimestampTracker != null) {
            c2Mp3TimestampTracker.m70102c();
        }
        this.f76497r0 = 0;
        this.f76499s0 = 0;
        this.f76495q0 = this.f76494p0 ? 1 : 0;
    }

    /* JADX INFO: renamed from: L0 */
    protected void m70190L0() {
        mo70189K0();
        this.f76451C0 = null;
        this.f76484f0 = null;
        this.f76470R = null;
        this.f76472T = null;
        this.f76466N = null;
        this.f76467O = null;
        this.f76468P = false;
        this.f76505v0 = false;
        this.f76469Q = -1.0f;
        this.f76473U = 0;
        this.f76474V = false;
        this.f76475W = false;
        this.f76476X = false;
        this.f76477Y = false;
        this.f76478Z = false;
        this.f76479a0 = false;
        this.f76480b0 = false;
        this.f76483e0 = false;
        this.f76494p0 = false;
        this.f76495q0 = 0;
        this.f76461I = false;
    }

    /* JADX INFO: renamed from: N */
    protected MediaCodecDecoderException mo70191N(Throwable th, MediaCodecInfo mediaCodecInfo) {
        return new MediaCodecDecoderException(th, mediaCodecInfo);
    }

    /* JADX INFO: renamed from: Q0 */
    protected final void m70192Q0() {
        this.f76449B0 = true;
    }

    /* JADX INFO: renamed from: R0 */
    protected final void m70193R0(ExoPlaybackException exoPlaybackException) {
        this.f76451C0 = exoPlaybackException;
    }

    /* JADX INFO: renamed from: U0 */
    protected boolean mo70194U0(MediaCodecInfo mediaCodecInfo) {
        return true;
    }

    /* JADX INFO: renamed from: V0 */
    protected boolean m70195V0() {
        return false;
    }

    /* JADX INFO: renamed from: W */
    protected final boolean m70196W() throws ExoPlaybackException {
        boolean zM70197X = m70197X();
        if (zM70197X) {
            m70207r0();
        }
        return zM70197X;
    }

    /* JADX INFO: renamed from: W0 */
    protected boolean mo68916W0(Format format) {
        return false;
    }

    /* JADX INFO: renamed from: X */
    protected boolean m70197X() {
        if (this.f76465M == null) {
            return false;
        }
        int i3 = this.f76499s0;
        if (i3 == 3 || this.f76475W || ((this.f76476X && !this.f76505v0) || (this.f76477Y && this.f76503u0))) {
            m70188I0();
            return true;
        }
        if (i3 == 2) {
            int i4 = Util.f80617a;
            Assertions.m73588g(i4 >= 23);
            if (i4 >= 23) {
                try {
                    m70178a1();
                } catch (ExoPlaybackException e3) {
                    Log.m73743j("MediaCodecRenderer", "Failed to update the DRM session, releasing the codec instead.", e3);
                    m70188I0();
                    return true;
                }
            }
        }
        m70174V();
        return false;
    }

    /* JADX INFO: renamed from: X0 */
    protected abstract int mo68917X0(MediaCodecSelector mediaCodecSelector, Format format);

    /* JADX INFO: renamed from: Z */
    protected final MediaCodecAdapter m70198Z() {
        return this.f76465M;
    }

    @Override // com.google.android.exoplayer2.RendererCapabilities
    /* JADX INFO: renamed from: a */
    public final int mo67966a(Format format) throws ExoPlaybackException {
        try {
            return mo68917X0(this.f76498s, format);
        } catch (MediaCodecUtil.DecoderQueryException e3) {
            throw m67211h(e3, format, 4002);
        }
    }

    /* JADX INFO: renamed from: a0 */
    protected final MediaCodecInfo m70199a0() {
        return this.f76472T;
    }

    /* JADX INFO: renamed from: b0 */
    protected boolean mo70200b0() {
        return false;
    }

    /* JADX INFO: renamed from: b1 */
    protected final void m70201b1(long j3) {
        Format format = (Format) this.f76455E0.f76523d.m73935j(j3);
        if (format == null && this.f76459G0 && this.f76467O != null) {
            format = (Format) this.f76455E0.f76523d.m73934i();
        }
        if (format != null) {
            this.f76454E = format;
        } else if (!this.f76468P || this.f76454E == null) {
            return;
        }
        mo68928x0(this.f76454E, this.f76467O);
        this.f76468P = false;
        this.f76459G0 = false;
    }

    /* JADX INFO: renamed from: c0 */
    protected float mo68918c0(float f3, Format format, Format[] formatArr) {
        return -1.0f;
    }

    /* JADX INFO: renamed from: d0 */
    protected final MediaFormat m70202d0() {
        return this.f76467O;
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.Renderer
    /* JADX INFO: renamed from: e */
    public void mo67208e(float f3, float f4) throws ExoPlaybackException {
        this.f76463K = f3;
        this.f76464L = f4;
        m70177Z0(this.f76466N);
    }

    /* JADX INFO: renamed from: e0 */
    protected abstract List mo68919e0(MediaCodecSelector mediaCodecSelector, Format format, boolean z2);

    /* JADX INFO: renamed from: f0 */
    protected abstract MediaCodecAdapter.Configuration mo68920f0(MediaCodecInfo mediaCodecInfo, Format format, MediaCrypto mediaCrypto, float f3);

    /* JADX INFO: renamed from: g0 */
    protected final long m70203g0() {
        return this.f76455E0.f76522c;
    }

    /* JADX INFO: renamed from: h0 */
    protected float m70204h0() {
        return this.f76463K;
    }

    /* JADX INFO: renamed from: i0 */
    protected void mo70205i0(DecoderInputBuffer decoderInputBuffer) {
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isEnded() {
        return this.f76513z0;
    }

    @Override // com.google.android.exoplayer2.Renderer
    public boolean isReady() {
        return this.f76452D != null && (m67218o() || m70179j0() || (this.f76485g0 != C16907C.TIME_UNSET && SystemClock.elapsedRealtime() < this.f76485g0));
    }

    /* JADX INFO: renamed from: m0 */
    protected final boolean m70206m0(Format format) {
        return this.f76458G == null && mo68916W0(format);
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: p */
    protected void mo67219p() {
        this.f76452D = null;
        m70166P0(OutputStreamInfo.f76519e);
        this.f76448B.clear();
        m70197X();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: q */
    protected void mo67220q(boolean z2, boolean z3) {
        this.f76453D0 = new DecoderCounters();
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: r */
    protected void mo67221r(long j3, boolean z2) throws ExoPlaybackException {
        this.f76511y0 = false;
        this.f76513z0 = false;
        this.f76449B0 = false;
        if (this.f76491m0) {
            this.f76510y.mo69043b();
            this.f76508x.mo69043b();
            this.f76492n0 = false;
            this.f76450C.m68950d();
        } else {
            m70196W();
        }
        if (this.f76455E0.f76523d.m73936l() > 0) {
            this.f76447A0 = true;
        }
        this.f76455E0.f76523d.m73932c();
        this.f76448B.clear();
    }

    /* JADX INFO: renamed from: r0 */
    protected final void m70207r0() throws ExoPlaybackException {
        Format format;
        if (this.f76465M != null || this.f76491m0 || (format = this.f76452D) == null) {
            return;
        }
        if (m70206m0(format)) {
            m70180k0(this.f76452D);
            return;
        }
        m70164O0(this.f76458G);
        String str = this.f76452D.f73597n;
        DrmSession drmSession = this.f76456F;
        if (drmSession != null) {
            CryptoConfig cryptoConfig = drmSession.getCryptoConfig();
            if (this.f76460H == null) {
                if (cryptoConfig == null) {
                    if (this.f76456F.getError() == null) {
                        return;
                    }
                } else if (cryptoConfig instanceof FrameworkCryptoConfig) {
                    FrameworkCryptoConfig frameworkCryptoConfig = (FrameworkCryptoConfig) cryptoConfig;
                    try {
                        MediaCrypto mediaCrypto = new MediaCrypto(frameworkCryptoConfig.f75176a, frameworkCryptoConfig.f75177b);
                        this.f76460H = mediaCrypto;
                        this.f76461I = !frameworkCryptoConfig.f75178c && mediaCrypto.requiresSecureDecoderComponent(str);
                    } catch (MediaCryptoException e3) {
                        throw m67211h(e3, this.f76452D, 6006);
                    }
                }
            }
            if (FrameworkCryptoConfig.f75175d && (cryptoConfig instanceof FrameworkCryptoConfig)) {
                int state = this.f76456F.getState();
                if (state == 1) {
                    DrmSession.DrmSessionException drmSessionException = (DrmSession.DrmSessionException) Assertions.m73586e(this.f76456F.getError());
                    throw m67211h(drmSessionException, this.f76452D, drmSessionException.f75159b);
                }
                if (state != 4) {
                    return;
                }
            }
        }
        try {
            m70186s0(this.f76460H, this.f76461I);
        } catch (DecoderInitializationException e4) {
            throw m67211h(e4, this.f76452D, 4001);
        }
    }

    @Override // com.google.android.exoplayer2.Renderer
    public void render(long j3, long j4) throws ExoPlaybackException {
        boolean z2 = false;
        if (this.f76449B0) {
            this.f76449B0 = false;
            m70148D0();
        }
        ExoPlaybackException exoPlaybackException = this.f76451C0;
        if (exoPlaybackException != null) {
            this.f76451C0 = null;
            throw exoPlaybackException;
        }
        try {
            if (this.f76513z0) {
                mo68915J0();
                return;
            }
            if (this.f76452D != null || m70153G0(2)) {
                m70207r0();
                if (this.f76491m0) {
                    TraceUtil.m73948a("bypassRender");
                    while (m70147C(j3, j4)) {
                    }
                    TraceUtil.m73950c();
                } else if (this.f76465M != null) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    TraceUtil.m73948a("drainAndFeed");
                    while (m70169S(j3, j4) && m70172T0(jElapsedRealtime)) {
                    }
                    while (m70173U() && m70172T0(jElapsedRealtime)) {
                    }
                    TraceUtil.m73950c();
                } else {
                    this.f76453D0.f75021d += m67205A(j3);
                    m70153G0(1);
                }
                this.f76453D0.m69060c();
            }
        } catch (IllegalStateException e3) {
            if (!m70183o0(e3)) {
                throw e3;
            }
            mo68924t0(e3);
            if (Util.f80617a >= 21 && m70185q0(e3)) {
                z2 = true;
            }
            if (z2) {
                m70188I0();
            }
            throw m67212i(mo70191N(e3, m70199a0()), this.f76452D, z2, GamesStatusCodes.STATUS_SNAPSHOT_COMMIT_FAILED);
        }
    }

    @Override // com.google.android.exoplayer2.BaseRenderer, com.google.android.exoplayer2.RendererCapabilities
    public final int supportsMixedMimeTypeAdaptation() {
        return 8;
    }

    /* JADX INFO: renamed from: t0 */
    protected void mo68924t0(Exception exc) {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: u */
    protected void mo67224u() {
        try {
            m70163O();
            m70188I0();
        } finally {
            m70170S0(null);
        }
    }

    /* JADX INFO: renamed from: u0 */
    protected void mo68925u0(String str, MediaCodecAdapter.Configuration configuration, long j3, long j4) {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: v */
    protected void mo67225v() {
    }

    /* JADX INFO: renamed from: v0 */
    protected void mo68926v0(String str) {
    }

    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: w */
    protected void mo67226w() {
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX INFO: renamed from: w0 */
    protected DecoderReuseEvaluation mo68927w0(FormatHolder formatHolder) throws ExoPlaybackException {
        int i3;
        boolean z2 = true;
        this.f76447A0 = true;
        Format format = (Format) Assertions.m73586e(formatHolder.f73643b);
        if (format.f73597n == null) {
            throw m67211h(new IllegalArgumentException(), format, 4005);
        }
        m70170S0(formatHolder.f73642a);
        this.f76452D = format;
        if (this.f76491m0) {
            this.f76493o0 = true;
            return null;
        }
        MediaCodecAdapter mediaCodecAdapter = this.f76465M;
        if (mediaCodecAdapter == null) {
            this.f76470R = null;
            m70207r0();
            return null;
        }
        MediaCodecInfo mediaCodecInfo = this.f76472T;
        Format format2 = this.f76466N;
        if (m70171T(mediaCodecInfo, format, this.f76456F, this.f76458G)) {
            m70167Q();
            return new DecoderReuseEvaluation(mediaCodecInfo.f76434a, format2, format, 0, 128);
        }
        boolean z3 = this.f76458G != this.f76456F;
        Assertions.m73588g(!z3 || Util.f80617a >= 23);
        DecoderReuseEvaluation decoderReuseEvaluationMo68913D = mo68913D(mediaCodecInfo, format2, format);
        int i4 = decoderReuseEvaluationMo68913D.f75045d;
        if (i4 != 0) {
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        throw new IllegalStateException();
                    }
                    if (m70177Z0(format)) {
                        this.f76466N = format;
                        if (z3 && !m70168R()) {
                            i3 = 2;
                        }
                    } else {
                        i3 = 16;
                    }
                } else if (m70177Z0(format)) {
                    this.f76494p0 = true;
                    this.f76495q0 = 1;
                    int i5 = this.f76473U;
                    if (i5 != 2 && (i5 != 1 || format.f73602s != format2.f73602s || format.f73603t != format2.f73603t)) {
                        z2 = false;
                    }
                    this.f76481c0 = z2;
                    this.f76466N = format;
                    if (z3 && !m70168R()) {
                        i3 = 2;
                    }
                } else {
                    i3 = 16;
                }
            } else if (m70177Z0(format)) {
                this.f76466N = format;
                if (!z3 ? !m70165P() : !m70168R()) {
                    i3 = 2;
                }
            } else {
                i3 = 16;
            }
            return (decoderReuseEvaluationMo68913D.f75045d != 0 || (this.f76465M == mediaCodecAdapter && this.f76499s0 != 3)) ? decoderReuseEvaluationMo68913D : new DecoderReuseEvaluation(mediaCodecInfo.f76434a, format2, format, 0, i3);
        }
        m70167Q();
        i3 = 0;
        if (decoderReuseEvaluationMo68913D.f75045d != 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0037, code lost:
    
        if (r5 >= r1) goto L13;
     */
    @Override // com.google.android.exoplayer2.BaseRenderer
    /* JADX INFO: renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void mo67227x(Format[] formatArr, long j3, long j4) {
        if (this.f76455E0.f76522c == C16907C.TIME_UNSET) {
            m70166P0(new OutputStreamInfo(C16907C.TIME_UNSET, j3, j4));
            return;
        }
        if (this.f76448B.isEmpty()) {
            long j5 = this.f76507w0;
            if (j5 != C16907C.TIME_UNSET) {
                long j6 = this.f76457F0;
                if (j6 != C16907C.TIME_UNSET) {
                }
            }
            m70166P0(new OutputStreamInfo(C16907C.TIME_UNSET, j3, j4));
            if (this.f76455E0.f76522c != C16907C.TIME_UNSET) {
                mo68911A0();
                return;
            }
            return;
        }
        this.f76448B.add(new OutputStreamInfo(this.f76507w0, j3, j4));
    }

    /* JADX INFO: renamed from: x0 */
    protected void mo68928x0(Format format, MediaFormat mediaFormat) {
    }

    /* JADX INFO: renamed from: y0 */
    protected void mo68929y0(long j3) {
    }

    /* JADX INFO: renamed from: z0 */
    protected void mo70208z0(long j3) {
        this.f76457F0 = j3;
        while (!this.f76448B.isEmpty() && j3 >= ((OutputStreamInfo) this.f76448B.peek()).f76520a) {
            m70166P0((OutputStreamInfo) this.f76448B.poll());
            mo68911A0();
        }
    }
}
