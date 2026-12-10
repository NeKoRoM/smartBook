package com.yandex.mobile.ads.impl;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes4.dex */
public final class tq0 {

    /* JADX INFO: renamed from: i */
    private static final uq0 f158900i = gg1.m136693e();

    /* JADX INFO: renamed from: a */
    public final String f158901a;

    /* JADX INFO: renamed from: b */
    public final String f158902b;

    /* JADX INFO: renamed from: c */
    public final String f158903c;

    /* JADX INFO: renamed from: d */
    @Nullable
    public final MediaCodecInfo.CodecCapabilities f158904d;

    /* JADX INFO: renamed from: e */
    public final boolean f158905e;

    /* JADX INFO: renamed from: f */
    public final boolean f158906f;

    /* JADX INFO: renamed from: g */
    public final boolean f158907g;

    /* JADX INFO: renamed from: h */
    private final boolean f158908h;

    @VisibleForTesting
    tq0(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3, boolean z4) {
        this.f158901a = (String) C21988le.m138527a(str);
        this.f158902b = str2;
        this.f158903c = str3;
        this.f158904d = codecCapabilities;
        this.f158907g = z2;
        this.f158905e = z3;
        this.f158906f = z4;
        this.f158908h = xv0.m142846f(str2);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0047  */
    /* JADX INFO: renamed from: a */
    public static tq0 m141162a(String str, String str2, String str3, @Nullable MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z2, boolean z3, boolean z4, boolean z5) {
        boolean z6;
        int i3;
        if (codecCapabilities != null && (i3 = u12.f159069a) >= 19 && codecCapabilities.isFeatureSupported("adaptive-playback")) {
            if (i3 <= 22) {
                uq0 uq0Var = f158900i;
                String strM141658d = uq0Var.m141658d();
                String str4 = u12.f159072d;
                z6 = ((strM141658d.equals(str4) || uq0Var.m141657c().equals(str4)) && (uq0Var.m141659e().equals(str) || uq0Var.m141660f().equals(str))) ? false : true;
            }
        }
        if (codecCapabilities != null && u12.f159069a >= 21) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        return new tq0(str, str2, str3, codecCapabilities, z2, z6, z5 || (codecCapabilities != null && u12.f159069a >= 21 && codecCapabilities.isFeatureSupported("secure-playback")));
    }

    /* JADX INFO: renamed from: a */
    private void m141163a(String str) {
        oo0.m139501a(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "NoSupport [" + str + "] [" + this.f158901a + ", " + this.f158902b + "] [" + u12.f159073e + C14170v8.i.f104248e);
    }

    @Nullable
    @RequiresApi
    /* JADX INFO: renamed from: a */
    public final Point m141164a(int i3, int i4) {
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f158904d;
        if (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) {
            return null;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i5 = u12.f159069a;
        return new Point((((i3 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i4 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
    }

    /* JADX INFO: renamed from: a */
    public final C21571ew m141165a(k80 k80Var, k80 k80Var2) {
        int i3 = !u12.m141302a(k80Var.f154455m, k80Var2.f154455m) ? 8 : 0;
        if (this.f158908h) {
            if (k80Var.f154463u != k80Var2.f154463u) {
                i3 |= 1024;
            }
            if (!this.f158905e && (k80Var.f154460r != k80Var2.f154460r || k80Var.f154461s != k80Var2.f154461s)) {
                i3 |= 512;
            }
            if (!u12.m141302a(k80Var.f154467y, k80Var2.f154467y)) {
                i3 |= C13781a.f101803n;
            }
            String str = this.f158901a;
            String str2 = u12.f159072d;
            uq0 uq0Var = f158900i;
            if (str2.startsWith(uq0Var.m141663i()) && uq0Var.m141661g().equals(str) && !k80Var.m137956a(k80Var2)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new C21571ew(this.f158901a, k80Var, k80Var2, k80Var.m137956a(k80Var2) ? 3 : 2, 0);
            }
        } else {
            if (k80Var.f154468z != k80Var2.f154468z) {
                i3 |= 4096;
            }
            if (k80Var.f154437A != k80Var2.f154437A) {
                i3 |= Segment.SIZE;
            }
            if (k80Var.f154438B != k80Var2.f154438B) {
                i3 |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
            if (i3 == 0 && MimeTypes.AUDIO_AAC.equals(this.f158902b)) {
                Pair<Integer, Integer> pairM134579b = br0.m134579b(k80Var);
                Pair<Integer, Integer> pairM134579b2 = br0.m134579b(k80Var2);
                if (pairM134579b != null && pairM134579b2 != null) {
                    int iIntValue = ((Integer) pairM134579b.first).intValue();
                    int iIntValue2 = ((Integer) pairM134579b2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new C21571ew(this.f158901a, k80Var, k80Var2, 3, 0);
                    }
                }
            }
            if (!k80Var.m137956a(k80Var2)) {
                i3 |= 32;
            }
            if (MimeTypes.AUDIO_OPUS.equals(this.f158902b)) {
                i3 |= 2;
            }
            if (i3 == 0) {
                return new C21571ew(this.f158901a, k80Var, k80Var2, 1, 0);
            }
        }
        return new C21571ew(this.f158901a, k80Var, k80Var2, 0, i3);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m141166a() {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        if (u12.f159069a >= 29 && MimeTypes.VIDEO_VP9.equals(this.f158902b)) {
            MediaCodecInfo.CodecCapabilities codecCapabilities = this.f158904d;
            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
            }
            for (MediaCodecInfo.CodecProfileLevel codecProfileLevel : codecProfileLevelArr) {
                if (codecProfileLevel.profile == 16384) {
                    return true;
                }
            }
        }
        return false;
    }

    @RequiresApi
    /* JADX INFO: renamed from: a */
    public final boolean m141167a(int i3, int i4, double d3) {
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.f158904d;
        if (codecCapabilities == null) {
            m141163a("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            m141163a("sizeAndRate.vCaps");
            return false;
        }
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        int i5 = u12.f159069a;
        Point point = new Point((((i3 + widthAlignment) - 1) / widthAlignment) * widthAlignment, (((i4 + heightAlignment) - 1) / heightAlignment) * heightAlignment);
        int i6 = point.x;
        int i7 = point.y;
        if (!((d3 == -1.0d || d3 < 1.0d) ? videoCapabilities.isSizeSupported(i6, i7) : videoCapabilities.areSizeAndRateSupported(i6, i7, Math.floor(d3)))) {
            if (i3 < i4) {
                String str = this.f158901a;
                uq0 uq0Var = f158900i;
                if (!uq0Var.m141662h().equals(str) || !uq0Var.m141656b().equals(u12.f159070b)) {
                    int widthAlignment2 = videoCapabilities.getWidthAlignment();
                    int heightAlignment2 = videoCapabilities.getHeightAlignment();
                    Point point2 = new Point((((i4 + widthAlignment2) - 1) / widthAlignment2) * widthAlignment2, (((i3 + heightAlignment2) - 1) / heightAlignment2) * heightAlignment2);
                    int i8 = point2.x;
                    int i9 = point2.y;
                    if ((d3 == -1.0d || d3 < 1.0d) ? videoCapabilities.isSizeSupported(i8, i9) : videoCapabilities.areSizeAndRateSupported(i8, i9, Math.floor(d3))) {
                        oo0.m139501a(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedSupport [" + ("sizeAndRate.rotated, " + i3 + "x" + i4 + "x" + d3) + "] [" + this.f158901a + ", " + this.f158902b + "] [" + u12.f159073e + C14170v8.i.f104248e);
                    }
                }
            }
            m141163a("sizeAndRate.support, " + i3 + "x" + i4 + "x" + d3);
            return false;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m141168a(k80 k80Var) throws br0.C21363b {
        int i3;
        Pair<Integer, Integer> pairM134579b;
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        if (!this.f158902b.equals(k80Var.f154455m) && !this.f158902b.equals(br0.m134569a(k80Var))) {
            return false;
        }
        int i4 = 16;
        if (k80Var.f154452j != null && (pairM134579b = br0.m134579b(k80Var)) != null) {
            int iIntValue = ((Integer) pairM134579b.first).intValue();
            int iIntValue2 = ((Integer) pairM134579b.second).intValue();
            int i5 = 8;
            if ("video/dolby-vision".equals(k80Var.f154455m)) {
                if ("video/avc".equals(this.f158902b)) {
                    iIntValue2 = 0;
                    iIntValue = 8;
                } else if ("video/hevc".equals(this.f158902b)) {
                    iIntValue2 = 0;
                    iIntValue = 2;
                }
            }
            if (this.f158908h || iIntValue == 42) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.f158904d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (u12.f159069a <= 23 && MimeTypes.VIDEO_VP9.equals(this.f158902b) && codecProfileLevelArr.length == 0) {
                    MediaCodecInfo.CodecCapabilities codecCapabilities2 = this.f158904d;
                    int iIntValue3 = (codecCapabilities2 == null || (videoCapabilities = codecCapabilities2.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
                    if (iIntValue3 >= 180000000) {
                        i5 = 1024;
                    } else if (iIntValue3 >= 120000000) {
                        i5 = 512;
                    } else if (iIntValue3 >= 60000000) {
                        i5 = 256;
                    } else if (iIntValue3 >= 30000000) {
                        i5 = 128;
                    } else if (iIntValue3 >= 18000000) {
                        i5 = 64;
                    } else if (iIntValue3 >= 12000000) {
                        i5 = 32;
                    } else if (iIntValue3 >= 7200000) {
                        i5 = 16;
                    } else if (iIntValue3 < 3600000) {
                        if (iIntValue3 >= 1800000) {
                            i5 = 4;
                        } else {
                            i5 = iIntValue3 >= 800000 ? 2 : 1;
                        }
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel.profile = 1;
                    codecProfileLevel.level = i5;
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
                }
                int length = codecProfileLevelArr.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        m141163a("codec.profileLevel, " + k80Var.f154452j + ", " + this.f158903c);
                        return false;
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel2 = codecProfileLevelArr[i6];
                    if (codecProfileLevel2.profile == iIntValue && codecProfileLevel2.level >= iIntValue2) {
                        if (!"video/hevc".equals(this.f158902b) || 2 != iIntValue) {
                            break;
                        }
                        uq0 uq0Var = f158900i;
                        String strM141664j = uq0Var.m141664j();
                        String str = u12.f159070b;
                        if (!strM141664j.equals(str) && !uq0Var.m141655a().equals(str)) {
                            break;
                        }
                    }
                    i6++;
                }
            }
        }
        if (this.f158908h) {
            int i7 = k80Var.f154460r;
            if (i7 <= 0 || (i3 = k80Var.f154461s) <= 0) {
                return true;
            }
            if (u12.f159069a >= 21) {
                return m141167a(i7, i3, k80Var.f154462t);
            }
            boolean z2 = i7 * i3 <= br0.m134564a();
            if (!z2) {
                m141163a("legacyFrameSize, " + k80Var.f154460r + "x" + k80Var.f154461s);
            }
            return z2;
        }
        int i8 = u12.f159069a;
        if (i8 >= 21) {
            int i9 = k80Var.f154437A;
            if (i9 != -1) {
                MediaCodecInfo.CodecCapabilities codecCapabilities3 = this.f158904d;
                if (codecCapabilities3 == null) {
                    m141163a("sampleRate.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities3.getAudioCapabilities();
                if (audioCapabilities == null) {
                    m141163a("sampleRate.aCaps");
                    return false;
                }
                if (!audioCapabilities.isSampleRateSupported(i9)) {
                    m141163a(C22550uc.m141386a("sampleRate.support, ", i9));
                    return false;
                }
            }
            int i10 = k80Var.f154468z;
            if (i10 != -1) {
                MediaCodecInfo.CodecCapabilities codecCapabilities4 = this.f158904d;
                if (codecCapabilities4 == null) {
                    m141163a("channelCount.caps");
                    return false;
                }
                MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities4.getAudioCapabilities();
                if (audioCapabilities2 == null) {
                    m141163a("channelCount.aCaps");
                    return false;
                }
                String str2 = this.f158901a;
                String str3 = this.f158902b;
                int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                if (maxInputChannelCount <= 1 && ((i8 < 26 || maxInputChannelCount <= 0) && !MimeTypes.AUDIO_MPEG.equals(str3) && !MimeTypes.AUDIO_AMR_NB.equals(str3) && !MimeTypes.AUDIO_AMR_WB.equals(str3) && !MimeTypes.AUDIO_AAC.equals(str3) && !MimeTypes.AUDIO_VORBIS.equals(str3) && !MimeTypes.AUDIO_OPUS.equals(str3) && !MimeTypes.AUDIO_RAW.equals(str3) && !MimeTypes.AUDIO_FLAC.equals(str3) && !MimeTypes.AUDIO_ALAW.equals(str3) && !MimeTypes.AUDIO_MLAW.equals(str3) && !MimeTypes.AUDIO_MSGSM.equals(str3))) {
                    if (MimeTypes.AUDIO_AC3.equals(str3)) {
                        i4 = 6;
                    } else if (!MimeTypes.AUDIO_E_AC3.equals(str3)) {
                        i4 = 30;
                    }
                    oo0.m139506d(com.mbridge.msdk.playercommon.exoplayer2.mediacodec.MediaCodecInfo.TAG, "AssumedMaxChannelAdjustment: " + str2 + ", [" + maxInputChannelCount + " to " + i4 + C14170v8.i.f104248e);
                    maxInputChannelCount = i4;
                }
                if (maxInputChannelCount < i10) {
                    m141163a(C22550uc.m141386a("channelCount.support, ", i10));
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m141169b(k80 k80Var) {
        if (this.f158908h) {
            return this.f158905e;
        }
        Pair<Integer, Integer> pairM134579b = br0.m134579b(k80Var);
        return pairM134579b != null && ((Integer) pairM134579b.first).intValue() == 42;
    }

    public final String toString() {
        return this.f158901a;
    }
}
