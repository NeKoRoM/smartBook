package androidx.media3.exoplayer.mediacodec;

import android.graphics.Point;
import android.util.Pair;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.media3.common.Format;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import androidx.media3.exoplayer.DecoderReuseEvaluation;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import java.util.List;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
@UnstableApi
public final class MediaCodecInfo {

    /* JADX INFO: renamed from: a */
    public final String f42172a;

    /* JADX INFO: renamed from: b */
    public final String f42173b;

    /* JADX INFO: renamed from: c */
    public final String f42174c;

    /* JADX INFO: renamed from: d */
    public final android.media.MediaCodecInfo.CodecCapabilities f42175d;

    /* JADX INFO: renamed from: e */
    public final boolean f42176e;

    /* JADX INFO: renamed from: f */
    public final boolean f42177f;

    /* JADX INFO: renamed from: g */
    public final boolean f42178g;

    /* JADX INFO: renamed from: h */
    public final boolean f42179h;

    /* JADX INFO: renamed from: i */
    public final boolean f42180i;

    /* JADX INFO: renamed from: j */
    public final boolean f42181j;

    /* JADX INFO: renamed from: k */
    private final boolean f42182k;

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    private static final class Api29 {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        public static int m35492a(android.media.MediaCodecInfo.VideoCapabilities videoCapabilities, String str, int i3, int i4, double d3) {
            List supportedPerformancePoints = videoCapabilities.getSupportedPerformancePoints();
            if (supportedPerformancePoints == null || supportedPerformancePoints.isEmpty()) {
                return 0;
            }
            AbstractC2866k.m35626a();
            int iM35493b = m35493b(supportedPerformancePoints, AbstractC2865j.m35625a(i3, i4, (int) d3));
            if (iM35493b == 1 && str.equals("video/avc") && m35493b(supportedPerformancePoints, AbstractC2865j.m35625a(1280, 720, 60)) != 2) {
                return 0;
            }
            return iM35493b;
        }

        /* JADX INFO: renamed from: b */
        private static int m35493b(List list, android.media.MediaCodecInfo.VideoCapabilities.PerformancePoint performancePoint) {
            for (int i3 = 0; i3 < list.size(); i3++) {
                if (AbstractC2867l.m35627a(list.get(i3)).covers(performancePoint)) {
                    return 2;
                }
            }
            return 1;
        }
    }

    MediaCodecInfo(String str, String str2, String str3, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f42172a = (String) Assertions.m32644e(str);
        this.f42173b = str2;
        this.f42174c = str3;
        this.f42175d = codecCapabilities;
        this.f42179h = z2;
        this.f42180i = z3;
        this.f42181j = z4;
        this.f42176e = z5;
        this.f42177f = z6;
        this.f42178g = z7;
        this.f42182k = MimeTypes.m32130r(str2);
    }

    /* JADX INFO: renamed from: A */
    private static boolean m35462A(String str) {
        if (Util.f39943a <= 22) {
            String str2 = Util.f39946d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: B */
    private static boolean m35463B(String str, int i3) {
        if ("video/hevc".equals(str) && 2 == i3) {
            String str2 = Util.f39944b;
            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: C */
    private static boolean m35464C(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(Util.f39944b)) ? false : true;
    }

    /* JADX INFO: renamed from: D */
    public static MediaCodecInfo m35465D(String str, String str2, String str3, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return new MediaCodecInfo(str, str2, str3, codecCapabilities, z2, z3, z4, (z5 || codecCapabilities == null || !m35470h(codecCapabilities) || m35462A(str)) ? false : true, codecCapabilities != null && m35476t(codecCapabilities), z6 || (codecCapabilities != null && m35474r(codecCapabilities)));
    }

    /* JADX INFO: renamed from: a */
    private static int m35466a(String str, String str2, int i3) {
        int i4;
        if (i3 > 1 || ((Util.f39943a >= 26 && i3 > 0) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MPEG.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AMR_NB.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AMR_WB.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AAC.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_VORBIS.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_OPUS.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_RAW.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_FLAC.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_ALAW.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MLAW.equals(str2) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MSGSM.equals(str2))) {
            return i3;
        }
        if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AC3.equals(str2)) {
            i4 = 6;
        } else {
            i4 = com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
        }
        Log.m32767i(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + i3 + " to " + i4 + C14170v8.i.f104248e);
        return i4;
    }

    /* JADX INFO: renamed from: c */
    private static Point m35467c(android.media.MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i4) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(Util.m33005k(i3, widthAlignment) * widthAlignment, Util.m33005k(i4, heightAlignment) * heightAlignment);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m35468d(android.media.MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i4, double d3) {
        Point pointM35467c = m35467c(videoCapabilities, i3, i4);
        int i5 = pointM35467c.x;
        int i6 = pointM35467c.y;
        return (d3 == -1.0d || d3 < 1.0d) ? videoCapabilities.isSizeSupported(i5, i6) : videoCapabilities.areSizeAndRateSupported(i5, i6, Math.floor(d3));
    }

    /* JADX INFO: renamed from: f */
    private static android.media.MediaCodecInfo.CodecProfileLevel[] m35469f(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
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

    /* JADX INFO: renamed from: h */
    private static boolean m35470h(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f39943a >= 19 && m35471i(codecCapabilities);
    }

    /* JADX INFO: renamed from: i */
    private static boolean m35471i(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* JADX INFO: renamed from: l */
    private boolean m35472l(Format format, boolean z2) {
        Pair pairM35604r = MediaCodecUtil.m35604r(format);
        if (pairM35604r == null) {
            return true;
        }
        int iIntValue = ((Integer) pairM35604r.first).intValue();
        int iIntValue2 = ((Integer) pairM35604r.second).intValue();
        if ("video/dolby-vision".equals(format.f38947n)) {
            if (!"video/avc".equals(this.f42173b)) {
                iIntValue = "video/hevc".equals(this.f42173b) ? 2 : 8;
            }
            iIntValue2 = 0;
        }
        if (!this.f42182k && iIntValue != 42) {
            return true;
        }
        android.media.MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM35484g = m35484g();
        if (Util.f39943a <= 23 && com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_VP9.equals(this.f42173b) && codecProfileLevelArrM35484g.length == 0) {
            codecProfileLevelArrM35484g = m35469f(this.f42175d);
        }
        for (android.media.MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrM35484g) {
            if (codecProfileLevel.profile == iIntValue && ((codecProfileLevel.level >= iIntValue2 || !z2) && !m35463B(this.f42173b, iIntValue))) {
                return true;
            }
        }
        m35479x("codec.profileLevel, " + format.f38944k + ", " + this.f42174c);
        return false;
    }

    /* JADX INFO: renamed from: p */
    private boolean m35473p(Format format) {
        return this.f42173b.equals(format.f38947n) || this.f42173b.equals(MediaCodecUtil.m35599m(format));
    }

    /* JADX INFO: renamed from: r */
    private static boolean m35474r(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f39943a >= 21 && m35475s(codecCapabilities);
    }

    /* JADX INFO: renamed from: s */
    private static boolean m35475s(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* JADX INFO: renamed from: t */
    private static boolean m35476t(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return Util.f39943a >= 21 && m35477u(codecCapabilities);
    }

    /* JADX INFO: renamed from: u */
    private static boolean m35477u(android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* JADX INFO: renamed from: w */
    private void m35478w(String str) {
        Log.m32760b(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedSupport [" + str + "] [" + this.f42172a + ", " + this.f42173b + "] [" + Util.f39947e + C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: x */
    private void m35479x(String str) {
        Log.m32760b(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "NoSupport [" + str + "] [" + this.f42172a + ", " + this.f42173b + "] [" + Util.f39947e + C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: y */
    private static boolean m35480y(String str) {
        return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_OPUS.equals(str);
    }

    /* JADX INFO: renamed from: z */
    private static boolean m35481z(String str) {
        return Util.f39946d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* JADX INFO: renamed from: b */
    public Point m35482b(int i3, int i4) {
        android.media.MediaCodecInfo.VideoCapabilities videoCapabilities;
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f42175d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m35467c(videoCapabilities, i3, i4);
    }

    /* JADX INFO: renamed from: e */
    public DecoderReuseEvaluation m35483e(Format format, Format format2) {
        int i3 = !Util.m32981c(format.f38947n, format2.f38947n) ? 8 : 0;
        if (this.f42182k) {
            if (format.f38955v != format2.f38955v) {
                i3 |= 1024;
            }
            if (!this.f42176e && (format.f38952s != format2.f38952s || format.f38953t != format2.f38953t)) {
                i3 |= 512;
            }
            if (!Util.m32981c(format.f38959z, format2.f38959z)) {
                i3 |= C13781a.f101803n;
            }
            if (m35481z(this.f42172a) && !format.m31846g(format2)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new DecoderReuseEvaluation(this.f42172a, format, format2, format.m31846g(format2) ? 3 : 2, 0);
            }
        } else {
            if (format.f38925A != format2.f38925A) {
                i3 |= 4096;
            }
            if (format.f38926B != format2.f38926B) {
                i3 |= Segment.SIZE;
            }
            if (format.f38927C != format2.f38927C) {
                i3 |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if (i3 == 0 && com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AAC.equals(this.f42173b)) {
                Pair pairM35604r = MediaCodecUtil.m35604r(format);
                Pair pairM35604r2 = MediaCodecUtil.m35604r(format2);
                if (pairM35604r != null && pairM35604r2 != null) {
                    int iIntValue = ((Integer) pairM35604r.first).intValue();
                    int iIntValue2 = ((Integer) pairM35604r2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new DecoderReuseEvaluation(this.f42172a, format, format2, 3, 0);
                    }
                }
            }
            if (!format.m31846g(format2)) {
                i3 |= 32;
            }
            if (m35480y(this.f42173b)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new DecoderReuseEvaluation(this.f42172a, format, format2, 1, 0);
            }
        }
        return new DecoderReuseEvaluation(this.f42172a, format, format2, 0, i3);
    }

    /* JADX INFO: renamed from: g */
    public android.media.MediaCodecInfo.CodecProfileLevel[] m35484g() {
        android.media.MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f42175d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new android.media.MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* JADX INFO: renamed from: j */
    public boolean m35485j(int i3) {
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f42175d;
        if (codecCapabilities == null) {
            m35479x("channelCount.caps");
            return false;
        }
        android.media.MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m35479x("channelCount.aCaps");
            return false;
        }
        if (m35466a(this.f42172a, this.f42173b, audioCapabilities.getMaxInputChannelCount()) >= i3) {
            return true;
        }
        m35479x("channelCount.support, " + i3);
        return false;
    }

    /* JADX INFO: renamed from: k */
    public boolean m35486k(int i3) {
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f42175d;
        if (codecCapabilities == null) {
            m35479x("sampleRate.caps");
            return false;
        }
        android.media.MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m35479x("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i3)) {
            return true;
        }
        m35479x("sampleRate.support, " + i3);
        return false;
    }

    /* JADX INFO: renamed from: m */
    public boolean m35487m(Format format) {
        return m35473p(format) && m35472l(format, false);
    }

    /* JADX INFO: renamed from: n */
    public boolean m35488n(Format format) {
        int i3;
        if (!m35473p(format) || !m35472l(format, true)) {
            return false;
        }
        if (!this.f42182k) {
            if (Util.f39943a >= 21) {
                int i4 = format.f38926B;
                if (i4 != -1 && !m35486k(i4)) {
                    return false;
                }
                int i5 = format.f38925A;
                if (i5 != -1 && !m35485j(i5)) {
                    return false;
                }
            }
            return true;
        }
        int i6 = format.f38952s;
        if (i6 <= 0 || (i3 = format.f38953t) <= 0) {
            return true;
        }
        if (Util.f39943a >= 21) {
            return m35491v(i6, i3, format.f38954u);
        }
        boolean z2 = i6 * i3 <= MediaCodecUtil.m35582P();
        if (!z2) {
            m35479x("legacyFrameSize, " + format.f38952s + "x" + format.f38953t);
        }
        return z2;
    }

    /* JADX INFO: renamed from: o */
    public boolean m35489o() {
        if (Util.f39943a >= 29 && com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_VP9.equals(this.f42173b)) {
            for (android.media.MediaCodecInfo.CodecProfileLevel codecProfileLevel : m35484g()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public boolean m35490q(Format format) {
        if (this.f42182k) {
            return this.f42176e;
        }
        Pair pairM35604r = MediaCodecUtil.m35604r(format);
        return pairM35604r != null && ((Integer) pairM35604r.first).intValue() == 42;
    }

    public String toString() {
        return this.f42172a;
    }

    /* JADX INFO: renamed from: v */
    public boolean m35491v(int i3, int i4, double d3) {
        android.media.MediaCodecInfo.CodecCapabilities codecCapabilities = this.f42175d;
        if (codecCapabilities == null) {
            m35479x("sizeAndRate.caps");
            return false;
        }
        android.media.MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m35479x("sizeAndRate.vCaps");
            return false;
        }
        if (Util.f39943a >= 29) {
            int iM35492a = Api29.m35492a(videoCapabilities, this.f42173b, i3, i4, d3);
            if (iM35492a == 2) {
                return true;
            }
            if (iM35492a == 1) {
                m35479x("sizeAndRate.cover, " + i3 + "x" + i4 + "@" + d3);
                return false;
            }
        }
        if (!m35468d(videoCapabilities, i3, i4, d3)) {
            if (i3 >= i4 || !m35464C(this.f42172a) || !m35468d(videoCapabilities, i4, i3, d3)) {
                m35479x("sizeAndRate.support, " + i3 + "x" + i4 + "@" + d3);
                return false;
            }
            m35478w("sizeAndRate.rotated, " + i3 + "x" + i4 + "@" + d3);
        }
        return true;
    }
}
