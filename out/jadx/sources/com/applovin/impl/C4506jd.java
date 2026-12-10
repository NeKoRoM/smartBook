package com.applovin.impl;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: renamed from: com.applovin.impl.jd */
/* JADX INFO: loaded from: classes10.dex */
public final class C4506jd {

    /* JADX INFO: renamed from: a */
    public final String f55459a;

    /* JADX INFO: renamed from: b */
    public final String f55460b;

    /* JADX INFO: renamed from: c */
    public final String f55461c;

    /* JADX INFO: renamed from: d */
    public final MediaCodecInfo.CodecCapabilities f55462d;

    /* JADX INFO: renamed from: e */
    public final boolean f55463e;

    /* JADX INFO: renamed from: f */
    public final boolean f55464f;

    /* JADX INFO: renamed from: g */
    public final boolean f55465g;

    /* JADX INFO: renamed from: h */
    public final boolean f55466h;

    /* JADX INFO: renamed from: i */
    public final boolean f55467i;

    /* JADX INFO: renamed from: j */
    public final boolean f55468j;

    /* JADX INFO: renamed from: k */
    private final boolean f55469k;

    C4506jd(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.f55459a = (String) AbstractC4198b1.m46363a((Object) str);
        this.f55460b = str2;
        this.f55461c = str3;
        this.f55462d = codecCapabilities;
        this.f55466h = z2;
        this.f55467i = z3;
        this.f55468j = z4;
        this.f55463e = z5;
        this.f55464f = z6;
        this.f55465g = z7;
        this.f55469k = AbstractC4435hf.m48543i(str2);
    }

    /* JADX INFO: renamed from: a */
    private static int m48984a(String str, String str2, int i3) {
        int i4;
        if (i3 > 1 || ((AbstractC5288xp.f60487a >= 26 && i3 > 0) || MimeTypes.AUDIO_MPEG.equals(str2) || MimeTypes.AUDIO_AMR_NB.equals(str2) || MimeTypes.AUDIO_AMR_WB.equals(str2) || MimeTypes.AUDIO_AAC.equals(str2) || MimeTypes.AUDIO_VORBIS.equals(str2) || MimeTypes.AUDIO_OPUS.equals(str2) || MimeTypes.AUDIO_RAW.equals(str2) || MimeTypes.AUDIO_FLAC.equals(str2) || MimeTypes.AUDIO_ALAW.equals(str2) || MimeTypes.AUDIO_MLAW.equals(str2) || MimeTypes.AUDIO_MSGSM.equals(str2))) {
            return i3;
        }
        if (MimeTypes.AUDIO_AC3.equals(str2)) {
            i4 = 6;
        } else {
            i4 = MimeTypes.AUDIO_E_AC3.equals(str2) ? 16 : 30;
        }
        AbstractC4791oc.m50452d(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str + ", [" + i3 + " to " + i4 + C14170v8.i.f104248e);
        return i4;
    }

    /* JADX INFO: renamed from: a */
    private static Point m48985a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i4) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        return new Point(AbstractC5288xp.m53912a(i3, widthAlignment) * widthAlignment, AbstractC5288xp.m53912a(i4, heightAlignment) * heightAlignment);
    }

    /* JADX INFO: renamed from: a */
    public static C4506jd m48986a(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        return new C4506jd(str, str2, str3, codecCapabilities, z2, z3, z4, (z5 || codecCapabilities == null || !m48991b(codecCapabilities) || m48997e(str)) ? false : true, codecCapabilities != null && m48998f(codecCapabilities), z6 || (codecCapabilities != null && m48994d(codecCapabilities)));
    }

    /* JADX INFO: renamed from: a */
    private void m48987a(String str) {
        AbstractC4791oc.m50445a(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedSupport [" + str + "] [" + this.f55459a + ", " + this.f55460b + "] [" + AbstractC5288xp.f60491e + C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m48988a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i3, int i4, double d3) {
        Point pointM48985a = m48985a(videoCapabilities, i3, i4);
        int i5 = pointM48985a.x;
        int i6 = pointM48985a.y;
        return (d3 == -1.0d || d3 < 1.0d) ? videoCapabilities.isSizeSupported(i5, i6) : videoCapabilities.areSizeAndRateSupported(i5, i6, Math.floor(d3));
    }

    /* JADX INFO: renamed from: a */
    private static MediaCodecInfo.CodecProfileLevel[] m48989a(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        int i3;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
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
        MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
        codecProfileLevel.profile = 1;
        codecProfileLevel.level = i3;
        return new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
    }

    /* JADX INFO: renamed from: b */
    private void m48990b(String str) {
        AbstractC4791oc.m50445a(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "NoSupport [" + str + "] [" + this.f55459a + ", " + this.f55460b + "] [" + AbstractC5288xp.f60491e + C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m48991b(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return AbstractC5288xp.f60487a >= 19 && m48992c(codecCapabilities);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m48992c(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("adaptive-playback");
    }

    /* JADX INFO: renamed from: c */
    private static boolean m48993c(String str) {
        return MimeTypes.AUDIO_OPUS.equals(str);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m48994d(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return AbstractC5288xp.f60487a >= 21 && m48996e(codecCapabilities);
    }

    /* JADX INFO: renamed from: d */
    private static boolean m48995d(String str) {
        return AbstractC5288xp.f60490d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(str);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m48996e(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("secure-playback");
    }

    /* JADX INFO: renamed from: e */
    private static boolean m48997e(String str) {
        if (AbstractC5288xp.f60487a <= 22) {
            String str2 = AbstractC5288xp.f60490d;
            if (("ODROID-XU3".equals(str2) || "Nexus 10".equals(str2)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private static boolean m48998f(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return AbstractC5288xp.f60487a >= 21 && m49000g(codecCapabilities);
    }

    /* JADX INFO: renamed from: f */
    private static final boolean m48999f(String str) {
        return ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) && "mcv5a".equals(AbstractC5288xp.f60488b)) ? false : true;
    }

    /* JADX INFO: renamed from: g */
    private static boolean m49000g(MediaCodecInfo.CodecCapabilities codecCapabilities) {
        return codecCapabilities.isFeatureSupported("tunneled-playback");
    }

    /* JADX INFO: renamed from: a */
    public Point m49001a(int i3, int i4) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f55462d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        return m48985a(videoCapabilities, i3, i4);
    }

    /* JADX INFO: renamed from: a */
    public C4821p5 m49002a(C4318e9 c4318e9, C4318e9 c4318e10) {
        int i3 = !AbstractC5288xp.m53949a((Object) c4318e9.f54146m, (Object) c4318e10.f54146m) ? 8 : 0;
        if (this.f55469k) {
            if (c4318e9.f54154u != c4318e10.f54154u) {
                i3 |= 1024;
            }
            if (!this.f55463e && (c4318e9.f54151r != c4318e10.f54151r || c4318e9.f54152s != c4318e10.f54152s)) {
                i3 |= 512;
            }
            if (!AbstractC5288xp.m53949a(c4318e9.f54158y, c4318e10.f54158y)) {
                i3 |= C13781a.f101803n;
            }
            if (m48995d(this.f55459a) && !c4318e9.m47508a(c4318e10)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new C4821p5(this.f55459a, c4318e9, c4318e10, c4318e9.m47508a(c4318e10) ? 3 : 2, 0);
            }
        } else {
            if (c4318e9.f54159z != c4318e10.f54159z) {
                i3 |= 4096;
            }
            if (c4318e9.f54128A != c4318e10.f54128A) {
                i3 |= Segment.SIZE;
            }
            if (c4318e9.f54129B != c4318e10.f54129B) {
                i3 |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if (i3 == 0 && MimeTypes.AUDIO_AAC.equals(this.f55460b)) {
                Pair pairM49692a = AbstractC4617md.m49692a(c4318e9);
                Pair pairM49692a2 = AbstractC4617md.m49692a(c4318e10);
                if (pairM49692a != null && pairM49692a2 != null) {
                    int iIntValue = ((Integer) pairM49692a.first).intValue();
                    int iIntValue2 = ((Integer) pairM49692a2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C4821p5(this.f55459a, c4318e9, c4318e10, 3, 0);
                    }
                }
            }
            if (!c4318e9.m47508a(c4318e10)) {
                i3 |= 32;
            }
            if (m48993c(this.f55460b)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new C4821p5(this.f55459a, c4318e9, c4318e10, 1, 0);
            }
        }
        return new C4821p5(this.f55459a, c4318e9, c4318e10, 0, i3);
    }

    /* JADX INFO: renamed from: a */
    public boolean m49003a(int i3) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f55462d;
        if (codecCapabilities == null) {
            m48990b("channelCount.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m48990b("channelCount.aCaps");
            return false;
        }
        if (m48984a(this.f55459a, this.f55460b, audioCapabilities.getMaxInputChannelCount()) >= i3) {
            return true;
        }
        m48990b("channelCount.support, " + i3);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m49004a(int i3, int i4, double d3) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f55462d;
        if (codecCapabilities == null) {
            m48990b("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m48990b("sizeAndRate.vCaps");
            return false;
        }
        if (m48988a(videoCapabilities, i3, i4, d3)) {
            return true;
        }
        if (i3 < i4 && m48999f(this.f55459a) && m48988a(videoCapabilities, i4, i3, d3)) {
            m48987a("sizeAndRate.rotated, " + i3 + "x" + i4 + "x" + d3);
            return true;
        }
        m48990b("sizeAndRate.support, " + i3 + "x" + i4 + "x" + d3);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public boolean m49005a(C4318e9 c4318e9) {
        String strM48536b;
        String str = c4318e9.f54143j;
        if (str == null || this.f55460b == null || (strM48536b = AbstractC4435hf.m48536b(str)) == null) {
            return true;
        }
        if (!this.f55460b.equals(strM48536b)) {
            m48990b("codec.mime " + c4318e9.f54143j + ", " + strM48536b);
            return false;
        }
        Pair pairM49692a = AbstractC4617md.m49692a(c4318e9);
        if (pairM49692a == null) {
            return true;
        }
        int iIntValue = ((Integer) pairM49692a.first).intValue();
        int iIntValue2 = ((Integer) pairM49692a.second).intValue();
        if (!this.f55469k && iIntValue != 42) {
            return true;
        }
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM49006a = m49006a();
        if (AbstractC5288xp.f60487a <= 23 && MimeTypes.VIDEO_VP9.equals(this.f55460b) && codecProfileLevelArrM49006a.length == 0) {
            codecProfileLevelArrM49006a = m48989a(this.f55462d);
        }
        for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArrM49006a) {
            if (codecProfileLevel.profile == iIntValue && codecProfileLevel.level >= iIntValue2) {
                return true;
            }
        }
        m48990b("codec.profileLevel, " + c4318e9.f54143j + ", " + strM48536b);
        return false;
    }

    /* JADX INFO: renamed from: a */
    public MediaCodecInfo.CodecProfileLevel[] m49006a() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f55462d;
        return (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) ? new MediaCodecInfo.CodecProfileLevel[0] : codecProfileLevelArr;
    }

    /* JADX INFO: renamed from: b */
    public boolean m49007b() {
        if (AbstractC5288xp.f60487a >= 29 && MimeTypes.VIDEO_VP9.equals(this.f55460b)) {
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : m49006a()) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m49008b(int i3) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f55462d;
        if (codecCapabilities == null) {
            m48990b("sampleRate.caps");
            return false;
        }
        MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
        if (audioCapabilities == null) {
            m48990b("sampleRate.aCaps");
            return false;
        }
        if (audioCapabilities.isSampleRateSupported(i3)) {
            return true;
        }
        m48990b("sampleRate.support, " + i3);
        return false;
    }

    /* JADX INFO: renamed from: b */
    public boolean m49009b(C4318e9 c4318e9) {
        int i3;
        if (!m49005a(c4318e9)) {
            return false;
        }
        if (!this.f55469k) {
            if (AbstractC5288xp.f60487a >= 21) {
                int i4 = c4318e9.f54128A;
                if (i4 != -1 && !m49008b(i4)) {
                    return false;
                }
                int i5 = c4318e9.f54159z;
                if (i5 != -1 && !m49003a(i5)) {
                    return false;
                }
            }
            return true;
        }
        int i6 = c4318e9.f54151r;
        if (i6 <= 0 || (i3 = c4318e9.f54152s) <= 0) {
            return true;
        }
        if (AbstractC5288xp.f60487a >= 21) {
            return m49004a(i6, i3, c4318e9.f54153t);
        }
        boolean z2 = i6 * i3 <= AbstractC4617md.m49705b();
        if (!z2) {
            m48990b("legacyFrameSize, " + c4318e9.f54151r + "x" + c4318e9.f54152s);
        }
        return z2;
    }

    /* JADX INFO: renamed from: c */
    public boolean m49010c(C4318e9 c4318e9) {
        if (this.f55469k) {
            return this.f55463e;
        }
        Pair pairM49692a = AbstractC4617md.m49692a(c4318e9);
        return pairM49692a != null && ((Integer) pairM49692a.first).intValue() == 42;
    }

    public String toString() {
        return this.f55459a;
    }
}
