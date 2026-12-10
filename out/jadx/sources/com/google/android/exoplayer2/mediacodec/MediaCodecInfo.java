package com.google.android.exoplayer2.mediacodec;

import android.graphics.Point;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.exoplayer.mediacodec.AbstractC2865j;
import androidx.media3.exoplayer.mediacodec.AbstractC2866k;
import androidx.media3.exoplayer.mediacodec.AbstractC2867l;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import java.util.List;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class MediaCodecInfo {

    /* JADX INFO: renamed from: a */
    public final String f76434a;

    /* JADX INFO: renamed from: b */
    public final String f76435b;

    /* JADX INFO: renamed from: c */
    public final String f76436c;

    /* JADX INFO: renamed from: d */
    public final android.media.MediaCodecInfo.CodecCapabilities f76437d;

    /* JADX INFO: renamed from: e */
    public final boolean f76438e;

    /* JADX INFO: renamed from: f */
    public final boolean f76439f;

    /* JADX INFO: renamed from: g */
    public final boolean f76440g;

    /* JADX INFO: renamed from: h */
    public final boolean f76441h;

    /* JADX INFO: renamed from: i */
    public final boolean f76442i;

    /* JADX INFO: renamed from: j */
    public final boolean f76443j;

    /* JADX INFO: renamed from: k */
    private final boolean f76444k;

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static final class Api29 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static int m70145a(android.media.MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i4, double d3) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty() || MediaCodecInfo.m70115C()) {
                return 0;
            }
            AbstractC2866k.m35626a();
            android.media.MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointM35625a = AbstractC2865j.m35625a(i3, i4, (int) d3);
            for (int i5 = 0; i5 < supportedPerformancePoints.size(); i5++) {
                if (AbstractC2867l.m35627a(supportedPerformancePoints.get(i5)).covers(performancePointM35625a)) {
                    return 2;
                }
            }
            return 1;
        }
    }

    MediaCodecInfo(String str, String str2, String str3, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f76434a = (String) Assertions.m73586e(str);
        this.f76435b = str2;
        this.f76436c = str3;
        this.f76437d = codecCapabilities;
        this.f76441h = z2;
        this.f76442i = z3;
        this.f76443j = z4;
        this.f76438e = z5;
        this.f76439f = z6;
        this.f76440g = z7;
        this.f76444k = MimeTypes.m73782s(str2);
    }

    /* JADX INFO: renamed from: A */
    private static boolean m70113A(String str) {
        return Util.f80620d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* JADX INFO: renamed from: B */
    private static boolean m70114B(String str) {
        if (Util.f80617a <= 22) {
            String str2 = Util.f80620d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static boolean m70115C() {
        String str = Util.f80618b;
        if (!str.equals("sabrina") && !str.equals("boreal")) {
            String str2 = Util.f80620d;
            if (!str2.startsWith("Lenovo TB-X605") && !str2.startsWith("Lenovo TB-X606") && !str2.startsWith("Lenovo TB-X616")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: D */
    private static boolean m70116D(String str, int i3) {
        if ("video/hevc".equals(str) && 2 == i3) {
            String str2 = Util.f80618b;
            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: E */
    private static boolean m70117E(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Util.f80618b)) ? false : true;
    }

    /* JADX INFO: renamed from: F */
    public static MediaCodecInfo m70118F(String str, String str2, String str3, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return new MediaCodecInfo(str, str2, str3, codecCapabilities, z2, z3, z4, (z5 || codecCapabilities == null || !m70124i(codecCapabilities) || m70114B(str)) ? false : true, codecCapabilities != null && m70130u(codecCapabilities), z6 || (codecCapabilities != null && m70128s(codecCapabilities)));
    }

    /* JADX INFO: renamed from: b */
    private static int m70120b(String str, String str2, int i3) {
        int i4;
        if (i3 > 1 || ((Util.f80617a >= 26 && i3 > 0) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MPEG.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AMR_NB.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AMR_WB.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AAC.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_VORBIS.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_OPUS.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_FLAC.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_ALAW.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MLAW.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MSGSM.equals(str2))) {
            return i3;
        }
        if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AC3.equals(str2)) {
            i4 = 6;
        } else {
            i4 = com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
        }
        Log.m73742i(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + i3 + " to " + i4 + C14170v8.i.f104248e);
        return i4;
    }

    /* JADX INFO: renamed from: d */
    private static Point m70121d(android.media.MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i4) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(Util.m74040l(i3, widthAlignment) * widthAlignment, Util.m74040l(i4, heightAlignment) * heightAlignment);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m70122e(android.media.MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i4, double d3) {
        Point pointM70121d = m70121d(videoCapabilities, i3, i4);
        int i5 = pointM70121d.x;
        int i6 = pointM70121d.y;
        return (d3 == -1.0d || d3 < 1.0d) ? videoCapabilities.isSizeSupported(i5, i6) : videoCapabilities.areSizeAndRateSupported(i5, i6, Math.floor(d3));
    }

    /* JADX INFO: renamed from: g */
    private static android.media.MediaCodecInfo.CodecProfileLevel[] m70123g(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int i3;
        android.media.MediaCodecInfo.VideoCapabilities videoCapabilities;
        int iIntValue = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
        if (iIntValue >= 180000000) {
            i3 = 1024;
        } else if (iIntValue >= 120000000) {
            i3 = 512;
        } else if (iIntValue >= 60000000) {
            i3 = 256;
        } else if (iIntValue >= 30000000) {
            i3 = 128;
        } else if (iIntValue >= 18000000) {
            i3 = 64;
        } else if (iIntValue >= 12000000) {
            i3 = 32;
        } else if (iIntValue >= 7200000) {
            i3 = 16;
        } else if (iIntValue >= 3600000) {
            i3 = 8;
        } else if (iIntValue >= 1800000) {
            i3 = 4;
        } else {
            i3 = iIntValue >= 800000 ? 2 : 1;
        }
        android.media.MediaCodecInfo.CodecProfileLevel codecProfileLevel = new android.media.MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i3;
        return new android.media.MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    /* JADX INFO: renamed from: i */
    private static boolean m70124i(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f80617a >= 19 && m70125j(codecCapabilities);
    }

    /* JADX INFO: renamed from: j */
    private static boolean m70125j(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* JADX INFO: renamed from: m */
    private boolean m70126m(Format format, boolean z2) {
        Pair pairM70252r = MediaCodecUtil.m70252r(format);
        if (pairM70252r == null) {
            return true;
        }
        int iIntValue = ((Integer) pairM70252r.first).intValue();
        int iIntValue2 = ((Integer) pairM70252r.second).intValue();
        if ("video/dolby-vision".equals(format.f73597n)) {
            if (!"video/avc".equals(this.f76435b)) {
                iIntValue = "video/hevc".equals(this.f76435b) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.f76444k && iIntValue != 42) {
            return true;
        }
        android.media.MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM70137h = m70137h();
        if (Util.f80617a <= 23 && com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_VP9.equals(this.f76435b) && codecProfileLevelArrM70137h.length == 0) {
            codecProfileLevelArrM70137h = m70123g(this.f76437d);
        }
        for (android.media.MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrM70137h) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z2) && !m70116D(this.f76435b, iIntValue))) {
                return true;
            }
        }
        m70133y("codec.profileLevel, " + format.f73594k + ", " + this.f76436c);
        return false;
    }

    /* JADX INFO: renamed from: q */
    private boolean m70127q(Format format) {
        return this.f76435b.equals(format.f73597n) || this.f76435b.equals(MediaCodecUtil.m70247m(format));
    }

    /* JADX INFO: renamed from: s */
    private static boolean m70128s(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f80617a >= 21 && m70129t(codecCapabilities);
    }

    /* JADX INFO: renamed from: t */
    private static boolean m70129t(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* JADX INFO: renamed from: u */
    private static boolean m70130u(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f80617a >= 21 && m70131v(codecCapabilities);
    }

    /* JADX INFO: renamed from: v */
    private static boolean m70131v(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* JADX INFO: renamed from: x */
    private void m70132x(String str) {
        Log.m73735b(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedSupport [" + str + "] [" + this.f76434a + ", " + this.f76435b + "] [" + Util.f80621e + C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: y */
    private void m70133y(String str) {
        Log.m73735b(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "NoSupport [" + str + "] [" + this.f76434a + ", " + this.f76435b + "] [" + Util.f80621e + C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: z */
    private static boolean m70134z(String str) {
        return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_OPUS.equals(str);
    }

    /* JADX INFO: renamed from: c */
    public Point m70135c(int i3, int i4) {
        android.media.MediaCodecInfo.VideoCapabilities videoCapabilities;
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f76437d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m70121d(videoCapabilities, i3, i4);
    }

    /* JADX INFO: renamed from: f */
    public DecoderReuseEvaluation m70136f(Format format, Format format2) {
        int i3 = !Util.m74015c(format.f73597n, format2.f73597n) ? 8 : 0;
        if (this.f76444k) {
            if (format.f73605v != format2.f73605v) {
                i3 |= 1024;
            }
            if (!this.f76438e && (format.f73602s != format2.f73602s || format.f73603t != format2.f73603t)) {
                i3 |= 512;
            }
            if (!Util.m74015c(format.f73609z, format2.f73609z)) {
                i3 |= C13781a.f101803n;
            }
            if (m70113A(this.f76434a) && !format.m67573g(format2)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new DecoderReuseEvaluation(this.f76434a, format, format2, format.m67573g(format2) ? 3 : 2, 0);
            }
        } else {
            if (format.f73576A != format2.f73576A) {
                i3 |= 4096;
            }
            if (format.f73577B != format2.f73577B) {
                i3 |= Segment.SIZE;
            }
            if (format.f73578C != format2.f73578C) {
                i3 |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if (i3 == 0 && com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AAC.equals(this.f76435b)) {
                Pair pairM70252r = MediaCodecUtil.m70252r(format);
                Pair pairM70252r2 = MediaCodecUtil.m70252r(format2);
                if (pairM70252r != null && pairM70252r2 != null) {
                    int iIntValue = ((Integer) pairM70252r.first).intValue();
                    int iIntValue2 = ((Integer) pairM70252r2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new DecoderReuseEvaluation(this.f76434a, format, format2, 3, 0);
                    }
                }
            }
            if (!format.m67573g(format2)) {
                i3 |= 32;
            }
            if (m70134z(this.f76435b)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new DecoderReuseEvaluation(this.f76434a, format, format2, 1, 0);
            }
        }
        return new DecoderReuseEvaluation(this.f76434a, format, format2, 0, i3);
    }

    /* JADX INFO: renamed from: h */
    public android.media.MediaCodecInfo.CodecProfileLevel[] m70137h() {
        android.media.MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f76437d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new android.media.MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* JADX INFO: renamed from: k */
    public boolean m70138k(int i3) {
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f76437d;
        if (codecCapabilities == null) {
            m70133y("channelCount.caps");
            return false;
        }
        android.media.MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m70133y("channelCount.aCaps");
            return false;
        }
        if (m70120b(this.f76434a, this.f76435b, audioCapabilities.getMaxInputChannelCount()) >= i3) {
            return true;
        }
        m70133y("channelCount.support, " + i3);
        return false;
    }

    /* JADX INFO: renamed from: l */
    public boolean m70139l(int i3) {
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f76437d;
        if (codecCapabilities == null) {
            m70133y("sampleRate.caps");
            return false;
        }
        android.media.MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m70133y("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i3)) {
            return true;
        }
        m70133y("sampleRate.support, " + i3);
        return false;
    }

    /* JADX INFO: renamed from: n */
    public boolean m70140n(Format format) {
        return m70127q(format) && m70126m(format, false);
    }

    /* JADX INFO: renamed from: o */
    public boolean m70141o(Format format) {
        int i3;
        if (!m70127q(format) || !m70126m(format, true)) {
            return false;
        }
        if (!this.f76444k) {
            if (Util.f80617a >= 21) {
                int i4 = format.f73577B;
                if (i4 != -1 && !m70139l(i4)) {
                    return false;
                }
                int i5 = format.f73576A;
                if (i5 != -1 && !m70138k(i5)) {
                    return false;
                }
            }
            return true;
        }
        int i6 = format.f73602s;
        if (i6 <= 0 || (i3 = format.f73603t) <= 0) {
            return true;
        }
        if (Util.f80617a >= 21) {
            return m70144w(i6, i3, format.f73604u);
        }
        boolean z2 = i6 * i3 <= MediaCodecUtil.m70230P();
        if (!z2) {
            m70133y("legacyFrameSize, " + format.f73602s + "x" + format.f73603t);
        }
        return z2;
    }

    /* JADX INFO: renamed from: p */
    public boolean m70142p() {
        if (Util.f80617a >= 29 && com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_VP9.equals(this.f76435b)) {
            for (android.media.MediaCodecInfo.CodecProfileLevel codecProfileLevel : m70137h()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public boolean m70143r(Format format) {
        if (this.f76444k) {
            return this.f76438e;
        }
        Pair pairM70252r = MediaCodecUtil.m70252r(format);
        return pairM70252r != null && ((Integer) pairM70252r.first).intValue() == 42;
    }

    public String toString() {
        return this.f76434a;
    }

    /* JADX INFO: renamed from: w */
    public boolean m70144w(int i3, int i4, double d3) {
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f76437d;
        if (codecCapabilities == null) {
            m70133y("sizeAndRate.caps");
            return false;
        }
        android.media.MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m70133y("sizeAndRate.vCaps");
            return false;
        }
        if (Util.f80617a >= 29) {
            int iM70145a = Api29.m70145a(videoCapabilities, i3, i4, d3);
            if (iM70145a == 2) {
                return true;
            }
            if (iM70145a == 1) {
                m70133y("sizeAndRate.cover, " + i3 + "x" + i4 + "@" + d3);
                return false;
            }
        }
        if (!m70122e(videoCapabilities, i3, i4, d3)) {
            if (i3 >= i4 || !m70117E(this.f76434a) || !m70122e(videoCapabilities, i4, i3, d3)) {
                m70133y("sizeAndRate.support, " + i3 + "x" + i4 + "@" + d3);
                return false;
            }
            m70132x("sizeAndRate.rotated, " + i3 + "x" + i4 + "@" + d3);
        }
        return true;
    }
}
