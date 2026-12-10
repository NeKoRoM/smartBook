package com.google.android.exoplayer2.mediacodec;

import android.annotation.SuppressLint;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.common.collect.ImmutableList;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.mediationsdk.metadata.C13781a;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.source.ExtractorMediaSource;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes13.dex */
@SuppressLint({"InlinedApi"})
@Deprecated
public final class MediaCodecUtil {

    /* JADX INFO: renamed from: a */
    private static final Pattern f76524a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b */
    private static final HashMap f76525b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static int f76526c = -1;

    /* JADX INFO: loaded from: classes10.dex */
    private static final class CodecKey {

        /* JADX INFO: renamed from: a */
        public final String f76527a;

        /* JADX INFO: renamed from: b */
        public final boolean f76528b;

        /* JADX INFO: renamed from: c */
        public final boolean f76529c;

        public CodecKey(String str, boolean z2, boolean z3) {
            this.f76527a = str;
            this.f76528b = z2;
            this.f76529c = z3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != CodecKey.class) {
                return false;
            }
            CodecKey codecKey = (CodecKey) obj;
            return TextUtils.equals(this.f76527a, codecKey.f76527a) && this.f76528b == codecKey.f76528b && this.f76529c == codecKey.f76529c;
        }

        public int hashCode() {
            return ((((this.f76527a.hashCode() + 31) * 31) + (this.f76528b ? 1231 : 1237)) * 31) + (this.f76529c ? 1231 : 1237);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    public static class DecoderQueryException extends Exception {
        private DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private interface MediaCodecListCompat {
        /* JADX INFO: renamed from: a */
        boolean mo70261a(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: b */
        boolean mo70262b(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities);

        int getCodecCount();

        android.media.MediaCodecInfo getCodecInfoAt(int i3);

        boolean secureDecodersExplicit();
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class MediaCodecListCompatV16 implements MediaCodecListCompat {
        private MediaCodecListCompatV16() {
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: a */
        public boolean mo70261a(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: b */
        public boolean mo70262b(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public int getCodecCount() {
            return MediaCodecList.getCodecCount();
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public android.media.MediaCodecInfo getCodecInfoAt(int i3) {
            return MediaCodecList.getCodecInfoAt(i3);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean secureDecodersExplicit() {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static final class MediaCodecListCompatV21 implements MediaCodecListCompat {

        /* JADX INFO: renamed from: a */
        private final int f76530a;

        /* JADX INFO: renamed from: b */
        private android.media.MediaCodecInfo[] f76531b;

        public MediaCodecListCompatV21(boolean z2, boolean z3) {
            this.f76530a = (z2 || z3) ? 1 : 0;
        }

        /* JADX INFO: renamed from: c */
        private void m70263c() {
            if (this.f76531b == null) {
                this.f76531b = new MediaCodecList(this.f76530a).getCodecInfos();
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: a */
        public boolean mo70261a(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: b */
        public boolean mo70262b(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public int getCodecCount() {
            m70263c();
            return this.f76531b.length;
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public android.media.MediaCodecInfo getCodecInfoAt(int i3) {
            m70263c();
            return this.f76531b[i3];
        }

        @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean secureDecodersExplicit() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    interface ScoreProvider<T> {
        /* JADX INFO: renamed from: a */
        int mo70264a(Object obj);
    }

    /* JADX INFO: renamed from: A */
    private static Pair m70215A(String str, String[] strArr) {
        if (strArr.length < 3) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i3 = Integer.parseInt(strArr[1]);
            int i4 = Integer.parseInt(strArr[2]);
            int iM70234T = m70234T(i3);
            if (iM70234T == -1) {
                Log.m73742i("MediaCodecUtil", "Unknown VP9 profile: " + i3);
                return null;
            }
            int iM70233S = m70233S(i4);
            if (iM70233S != -1) {
                return new Pair(Integer.valueOf(iM70234T), Integer.valueOf(iM70233S));
            }
            Log.m73742i("MediaCodecUtil", "Unknown VP9 level: " + i4);
            return null;
        } catch (NumberFormatException unused) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: B */
    private static Integer m70216B(String str) {
        if (str == null) {
            return null;
        }
        byte b3 = -1;
        switch (str.hashCode()) {
            case 70821:
                if (str.equals("H30")) {
                    b3 = 0;
                }
                break;
            case 70914:
                if (str.equals("H60")) {
                    b3 = 1;
                }
                break;
            case 70917:
                if (str.equals("H63")) {
                    b3 = 2;
                }
                break;
            case 71007:
                if (str.equals("H90")) {
                    b3 = 3;
                }
                break;
            case 71010:
                if (str.equals("H93")) {
                    b3 = 4;
                }
                break;
            case 74665:
                if (str.equals("L30")) {
                    b3 = 5;
                }
                break;
            case 74758:
                if (str.equals("L60")) {
                    b3 = 6;
                }
                break;
            case 74761:
                if (str.equals("L63")) {
                    b3 = 7;
                }
                break;
            case 74851:
                if (str.equals("L90")) {
                    b3 = 8;
                }
                break;
            case 74854:
                if (str.equals("L93")) {
                    b3 = 9;
                }
                break;
            case 2193639:
                if (str.equals("H120")) {
                    b3 = 10;
                }
                break;
            case 2193642:
                if (str.equals("H123")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 2193732:
                if (str.equals("H150")) {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 2193735:
                if (str.equals("H153")) {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 2193738:
                if (str.equals("H156")) {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 2193825:
                if (str.equals("H180")) {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 2193828:
                if (str.equals("H183")) {
                    b3 = Ascii.DLE;
                }
                break;
            case 2193831:
                if (str.equals("H186")) {
                    b3 = 17;
                }
                break;
            case 2312803:
                if (str.equals("L120")) {
                    b3 = Ascii.DC2;
                }
                break;
            case 2312806:
                if (str.equals("L123")) {
                    b3 = 19;
                }
                break;
            case 2312896:
                if (str.equals("L150")) {
                    b3 = Ascii.DC4;
                }
                break;
            case 2312899:
                if (str.equals("L153")) {
                    b3 = Ascii.NAK;
                }
                break;
            case 2312902:
                if (str.equals("L156")) {
                    b3 = Ascii.SYN;
                }
                break;
            case 2312989:
                if (str.equals("L180")) {
                    b3 = Ascii.ETB;
                }
                break;
            case 2312992:
                if (str.equals("L183")) {
                    b3 = Ascii.CAN;
                }
                break;
            case 2312995:
                if (str.equals("L186")) {
                    b3 = Ascii.f52481EM;
                }
                break;
        }
        switch (b3) {
            case 0:
                return 2;
            case 1:
                return 8;
            case 2:
                return 32;
            case 3:
                return 128;
            case 4:
                return 512;
            case 5:
                return 1;
            case 6:
                return 4;
            case 7:
                return 16;
            case 8:
                return 64;
            case 9:
                return 256;
            case 10:
                return Integer.valueOf(C13781a.f101803n);
            case 11:
                return Integer.valueOf(Segment.SIZE);
            case 12:
                return 32768;
            case 13:
                return 131072;
            case 14:
                return 524288;
            case 15:
                return 2097152;
            case 16:
                return 8388608;
            case 17:
                return 33554432;
            case 18:
                return 1024;
            case 19:
                return 4096;
            case 20:
                return Integer.valueOf(Http2.INITIAL_MAX_FRAME_SIZE);
            case 21:
                return 65536;
            case 22:
                return 262144;
            case 23:
                return Integer.valueOf(ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES);
            case 24:
                return 4194304;
            case 25:
                return 16777216;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: C */
    private static boolean m70217C(android.media.MediaCodecInfo mediaCodecInfo) {
        return Util.f80617a >= 29 && m70218D(mediaCodecInfo);
    }

    /* JADX INFO: renamed from: D */
    private static boolean m70218D(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* JADX INFO: renamed from: E */
    private static boolean m70219E(android.media.MediaCodecInfo mediaCodecInfo, String str, boolean z2, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z2 && str.endsWith(".secure"))) {
            return false;
        }
        int i3 = Util.f80617a;
        if (i3 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i3 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = Util.f80618b;
            if ("a70".equals(str3) || ("Xiaomi".equals(Util.f80619c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i3 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = Util.f80618b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i3 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = Util.f80618b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i3 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(Util.f80619c))) {
            String str6 = Util.f80618b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i3 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(Util.f80619c)) {
            String str7 = Util.f80618b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i3 <= 19 && Util.f80618b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i3 <= 23 && MimeTypes.AUDIO_E_AC3_JOC.equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    /* JADX INFO: renamed from: F */
    private static boolean m70220F(android.media.MediaCodecInfo mediaCodecInfo, String str) {
        return Util.f80617a >= 29 ? m70221G(mediaCodecInfo) : !m70222H(mediaCodecInfo, str);
    }

    /* JADX INFO: renamed from: G */
    private static boolean m70221G(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    /* JADX INFO: renamed from: H */
    private static boolean m70222H(android.media.MediaCodecInfo mediaCodecInfo, String str) {
        if (Util.f80617a >= 29) {
            return m70223I(mediaCodecInfo);
        }
        if (com.google.android.exoplayer2.util.MimeTypes.m73778o(str)) {
            return true;
        }
        String strM79169e = com.google.common.base.Ascii.m79169e(mediaCodecInfo.getName());
        if (strM79169e.startsWith("arc.")) {
            return false;
        }
        if (strM79169e.startsWith("omx.google.") || strM79169e.startsWith("omx.ffmpeg.")) {
            return true;
        }
        if ((strM79169e.startsWith("omx.sec.") && strM79169e.contains(".sw.")) || strM79169e.equals("omx.qcom.video.decoder.hevcswvdec") || strM79169e.startsWith("c2.android.") || strM79169e.startsWith("c2.google.")) {
            return true;
        }
        return (strM79169e.startsWith("omx.") || strM79169e.startsWith("c2.")) ? false : true;
    }

    /* JADX INFO: renamed from: I */
    private static boolean m70223I(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* JADX INFO: renamed from: J */
    private static boolean m70224J(android.media.MediaCodecInfo mediaCodecInfo) {
        if (Util.f80617a >= 29) {
            return m70225K(mediaCodecInfo);
        }
        String strM79169e = com.google.common.base.Ascii.m79169e(mediaCodecInfo.getName());
        return (strM79169e.startsWith("omx.google.") || strM79169e.startsWith("c2.android.") || strM79169e.startsWith("c2.google.")) ? false : true;
    }

    /* JADX INFO: renamed from: K */
    private static boolean m70225K(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static /* synthetic */ int m70226L(MediaCodecInfo mediaCodecInfo) {
        String str = mediaCodecInfo.f76434a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Util.f80617a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static /* synthetic */ int m70227M(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.f76434a.startsWith("OMX.google") ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static /* synthetic */ int m70228N(Format format, MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.m70140n(format) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static /* synthetic */ int m70229O(ScoreProvider scoreProvider, Object obj, Object obj2) {
        return scoreProvider.mo70264a(obj2) - scoreProvider.mo70264a(obj);
    }

    /* JADX INFO: renamed from: P */
    public static int m70230P() {
        if (f76526c == -1) {
            int iMax = 0;
            MediaCodecInfo mediaCodecInfoM70253s = m70253s("video/avc", false, false);
            if (mediaCodecInfoM70253s != null) {
                android.media.MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM70137h = mediaCodecInfoM70253s.m70137h();
                int length = codecProfileLevelArrM70137h.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(m70242h(codecProfileLevelArrM70137h[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, Util.f80617a >= 21 ? 345600 : 172800);
            }
            f76526c = iMax;
        }
        return f76526c;
    }

    /* JADX INFO: renamed from: Q */
    private static int m70231Q(int i3) {
        int i4 = 17;
        if (i3 != 17) {
            i4 = 20;
            if (i3 != 20) {
                i4 = 23;
                if (i3 != 23) {
                    i4 = 29;
                    if (i3 != 29) {
                        i4 = 39;
                        if (i3 != 39) {
                            i4 = 42;
                            if (i3 != 42) {
                                switch (i3) {
                                    case 1:
                                        return 1;
                                    case 2:
                                        return 2;
                                    case 3:
                                        return 3;
                                    case 4:
                                        return 4;
                                    case 5:
                                        return 5;
                                    case 6:
                                        return 6;
                                    default:
                                        return -1;
                                }
                            }
                        }
                    }
                }
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: R */
    private static void m70232R(List list, final ScoreProvider scoreProvider) {
        Collections.sort(list, new Comparator() { // from class: com.google.android.exoplayer2.mediacodec.h
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MediaCodecUtil.m70229O(scoreProvider, obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: S */
    private static int m70233S(int i3) {
        if (i3 == 10) {
            return 1;
        }
        if (i3 == 11) {
            return 2;
        }
        if (i3 == 20) {
            return 4;
        }
        if (i3 == 21) {
            return 8;
        }
        if (i3 == 30) {
            return 16;
        }
        if (i3 == 31) {
            return 32;
        }
        if (i3 == 40) {
            return 64;
        }
        if (i3 == 41) {
            return 128;
        }
        if (i3 == 50) {
            return 256;
        }
        if (i3 == 51) {
            return 512;
        }
        switch (i3) {
            case C13864o6.f102389f /* 60 */:
                return C13781a.f101803n;
            case 61:
                return 4096;
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                return Segment.SIZE;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: T */
    private static int m70234T(int i3) {
        if (i3 == 0) {
            return 1;
        }
        if (i3 == 1) {
            return 2;
        }
        if (i3 != 2) {
            return i3 != 3 ? -1 : 8;
        }
        return 4;
    }

    /* JADX INFO: renamed from: e */
    private static void m70239e(String str, List list) {
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (Util.f80617a < 26 && Util.f80618b.equals("R9") && list.size() == 1 && ((MediaCodecInfo) list.get(0)).f76434a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(MediaCodecInfo.m70118F("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false, false));
            }
            m70232R(list, new ScoreProvider() { // from class: com.google.android.exoplayer2.mediacodec.e
                @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.ScoreProvider
                /* JADX INFO: renamed from: a */
                public final int mo70264a(Object obj) {
                    return MediaCodecUtil.m70226L((MediaCodecInfo) obj);
                }
            });
        }
        int i3 = Util.f80617a;
        if (i3 < 21 && list.size() > 1) {
            String str2 = ((MediaCodecInfo) list.get(0)).f76434a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m70232R(list, new ScoreProvider() { // from class: com.google.android.exoplayer2.mediacodec.f
                    @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.ScoreProvider
                    /* JADX INFO: renamed from: a */
                    public final int mo70264a(Object obj) {
                        return MediaCodecUtil.m70227M((MediaCodecInfo) obj);
                    }
                });
            }
        }
        if (i3 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((MediaCodecInfo) list.get(0)).f76434a)) {
            return;
        }
        list.add((MediaCodecInfo) list.remove(0));
    }

    /* JADX INFO: renamed from: f */
    private static int m70240f(int i3) {
        switch (i3) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return C13781a.f101803n;
            case 12:
                return 4096;
            case 13:
                return Segment.SIZE;
            case 14:
                return Http2.INITIAL_MAX_FRAME_SIZE;
            case 15:
                return 32768;
            case 16:
                return 65536;
            case 17:
                return 131072;
            case 18:
                return 262144;
            case 19:
                return 524288;
            case 20:
                return ExtractorMediaSource.DEFAULT_LOADING_CHECK_INTERVAL_BYTES;
            case 21:
                return 2097152;
            case 22:
                return 4194304;
            case 23:
                return 8388608;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: g */
    private static int m70241g(int i3) {
        switch (i3) {
            case 10:
                return 1;
            case 11:
                return 4;
            case 12:
                return 8;
            case 13:
                return 16;
            default:
                switch (i3) {
                    case 20:
                        return 32;
                    case 21:
                        return 64;
                    case 22:
                        return 128;
                    default:
                        switch (i3) {
                            case 30:
                                return 256;
                            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                return 512;
                            case 32:
                                return 1024;
                            default:
                                switch (i3) {
                                    case 40:
                                        return C13781a.f101803n;
                                    case 41:
                                        return 4096;
                                    case 42:
                                        return Segment.SIZE;
                                    default:
                                        switch (i3) {
                                            case 50:
                                                return Http2.INITIAL_MAX_FRAME_SIZE;
                                            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                                                return 32768;
                                            case IronSourceConstants.SET_USER_ID /* 52 */:
                                                return 65536;
                                            default:
                                                return -1;
                                        }
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: h */
    private static int m70242h(int i3) {
        if (i3 == 1 || i3 == 2) {
            return 25344;
        }
        switch (i3) {
            case 8:
            case 16:
            case 32:
                return 101376;
            case 64:
                return 202752;
            case 128:
            case 256:
                return 414720;
            case 512:
                return 921600;
            case 1024:
                return 1310720;
            case C13781a.f101803n /* 2048 */:
            case 4096:
                return 2097152;
            case Segment.SIZE /* 8192 */:
                return 2228224;
            case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
                return 5652480;
            case 32768:
            case 65536:
                return 9437184;
            case 131072:
            case 262144:
            case 524288:
                return 35651584;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: i */
    private static int m70243i(int i3) {
        if (i3 == 66) {
            return 1;
        }
        if (i3 == 77) {
            return 2;
        }
        if (i3 == 88) {
            return 4;
        }
        if (i3 == 100) {
            return 8;
        }
        if (i3 == 110) {
            return 16;
        }
        if (i3 != 122) {
            return i3 != 244 ? -1 : 64;
        }
        return 32;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: j */
    private static Integer m70244j(String str) {
        if (str == null) {
            return null;
        }
        byte b3 = -1;
        switch (str.hashCode()) {
            case 1537:
                if (str.equals("01")) {
                    b3 = 0;
                }
                break;
            case 1538:
                if (str.equals("02")) {
                    b3 = 1;
                }
                break;
            case 1539:
                if (str.equals("03")) {
                    b3 = 2;
                }
                break;
            case 1540:
                if (str.equals("04")) {
                    b3 = 3;
                }
                break;
            case 1541:
                if (str.equals("05")) {
                    b3 = 4;
                }
                break;
            case 1542:
                if (str.equals("06")) {
                    b3 = 5;
                }
                break;
            case 1543:
                if (str.equals("07")) {
                    b3 = 6;
                }
                break;
            case 1544:
                if (str.equals("08")) {
                    b3 = 7;
                }
                break;
            case 1545:
                if (str.equals("09")) {
                    b3 = 8;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    b3 = 9;
                }
                break;
            case 1568:
                if (str.equals("11")) {
                    b3 = 10;
                }
                break;
            case 1569:
                if (str.equals("12")) {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 1570:
                if (str.equals("13")) {
                    b3 = Ascii.f52482FF;
                }
                break;
        }
        switch (b3) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 8;
            case 4:
                return 16;
            case 5:
                return 32;
            case 6:
                return 64;
            case 7:
                return 128;
            case 8:
                return 256;
            case 9:
                return 512;
            case 10:
                return 1024;
            case 11:
                return Integer.valueOf(C13781a.f101803n);
            case 12:
                return 4096;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: k */
    private static Integer m70245k(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "00":
                return 1;
            case "01":
                return 2;
            case "02":
                return 4;
            case "03":
                return 8;
            case "04":
                return 16;
            case "05":
                return 32;
            case "06":
                return 64;
            case "07":
                return 128;
            case "08":
                return 256;
            case "09":
                return 512;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: l */
    private static Pair m70246l(String str, String[] strArr) {
        int iM70231Q;
        if (strArr.length != 3) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if (MimeTypes.AUDIO_AAC.equals(com.google.android.exoplayer2.util.MimeTypes.m73771h(Integer.parseInt(strArr[1], 16))) && (iM70231Q = m70231Q(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair(Integer.valueOf(iM70231Q), 0);
            }
        } catch (NumberFormatException unused) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static String m70247m(Format format) {
        Pair pairM70252r;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(format.f73597n)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (!"video/dolby-vision".equals(format.f73597n) || (pairM70252r = m70252r(format)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairM70252r.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static List m70248n(MediaCodecSelector mediaCodecSelector, Format format, boolean z2, boolean z3) {
        String strM70247m = m70247m(format);
        return strM70247m == null ? ImmutableList.m80208z() : mediaCodecSelector.m70214a(strM70247m, z2, z3);
    }

    /* JADX INFO: renamed from: o */
    private static Pair m70249o(String str, String[] strArr, ColorInfo colorInfo) {
        int i3;
        if (strArr.length < 4) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i4 = 1;
        try {
            int i5 = Integer.parseInt(strArr[1]);
            int i6 = Integer.parseInt(strArr[2].substring(0, 2));
            int i7 = Integer.parseInt(strArr[3]);
            if (i5 != 0) {
                Log.m73742i("MediaCodecUtil", "Unknown AV1 profile: " + i5);
                return null;
            }
            if (i7 != 8 && i7 != 10) {
                Log.m73742i("MediaCodecUtil", "Unknown AV1 bit depth: " + i7);
                return null;
            }
            if (i7 != 8) {
                i4 = (colorInfo == null || !(colorInfo.f80665f != null || (i3 = colorInfo.f80664d) == 7 || i3 == 6)) ? 2 : 4096;
            }
            int iM70240f = m70240f(i6);
            if (iM70240f != -1) {
                return new Pair(Integer.valueOf(i4), Integer.valueOf(iM70240f));
            }
            Log.m73742i("MediaCodecUtil", "Unknown AV1 level: " + i6);
            return null;
        } catch (NumberFormatException unused) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    private static Pair m70250p(String str, String[] strArr) {
        int i3;
        int i4;
        if (strArr.length < 2) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i4 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i3 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    Log.m73742i("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i5 = Integer.parseInt(strArr[1]);
                i3 = Integer.parseInt(strArr[2]);
                i4 = i5;
            }
            int iM70243i = m70243i(i4);
            if (iM70243i == -1) {
                Log.m73742i("MediaCodecUtil", "Unknown AVC profile: " + i4);
                return null;
            }
            int iM70241g = m70241g(i3);
            if (iM70241g != -1) {
                return new Pair(Integer.valueOf(iM70243i), Integer.valueOf(iM70241g));
            }
            Log.m73742i("MediaCodecUtil", "Unknown AVC level: " + i3);
            return null;
        } catch (NumberFormatException unused) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    private static String m70251q(android.media.MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals(MimeTypes.AUDIO_ALAC) && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals(MimeTypes.AUDIO_FLAC) && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals(MimeTypes.AUDIO_AC3) && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:11:0x002b  */
    /* JADX INFO: renamed from: r */
    public static Pair m70252r(Format format) {
        byte b3 = 0;
        String str = format.f73594k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(format.f73597n)) {
            return m70259y(format.f73594k, strArrSplit);
        }
        String str2 = strArrSplit[0];
        str2.hashCode();
        switch (str2.hashCode()) {
            case 3004662:
                if (!str2.equals("av01")) {
                    b3 = -1;
                }
                break;
            case 3006243:
                if (!str2.equals("avc1")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case 3006244:
                if (!str2.equals("avc2")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 3199032:
                if (!str2.equals("hev1")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 3214780:
                if (!str2.equals("hvc1")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 3356560:
                if (!str2.equals("mp4a")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 3624515:
                if (!str2.equals("vp09")) {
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
                return m70249o(format.f73594k, strArrSplit, format.f73609z);
            case 1:
            case 2:
                return m70250p(format.f73594k, strArrSplit);
            case 3:
            case 4:
                return m70260z(format.f73594k, strArrSplit, format.f73609z);
            case 5:
                return m70246l(format.f73594k, strArrSplit);
            case 6:
                return m70215A(format.f73594k, strArrSplit);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public static MediaCodecInfo m70253s(String str, boolean z2, boolean z3) {
        List listM70254t = m70254t(str, z2, z3);
        if (listM70254t.isEmpty()) {
            return null;
        }
        return (MediaCodecInfo) listM70254t.get(0);
    }

    /* JADX INFO: renamed from: t */
    public static synchronized List m70254t(String str, boolean z2, boolean z3) {
        try {
            CodecKey codecKey = new CodecKey(str, z2, z3);
            HashMap map = f76525b;
            List list = (List) map.get(codecKey);
            if (list != null) {
                return list;
            }
            int i3 = Util.f80617a;
            ArrayList arrayListM70255u = m70255u(codecKey, i3 >= 21 ? new MediaCodecListCompatV21(z2, z3) : new MediaCodecListCompatV16());
            if (z2 && arrayListM70255u.isEmpty() && 21 <= i3 && i3 <= 23) {
                arrayListM70255u = m70255u(codecKey, new MediaCodecListCompatV16());
                if (!arrayListM70255u.isEmpty()) {
                    Log.m73742i("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((MediaCodecInfo) arrayListM70255u.get(0)).f76434a);
                }
            }
            m70239e(str, arrayListM70255u);
            ImmutableList immutableListM80205u = ImmutableList.m80205u(arrayListM70255u);
            map.put(codecKey, immutableListM80205u);
            return immutableListM80205u;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:58:0x0105 A[Catch: Exception -> 0x012e, TRY_ENTER, TryCatch #1 {Exception -> 0x012e, blocks: (B:3:0x0008, B:5:0x001b, B:61:0x0124, B:8:0x002d, B:11:0x0038, B:55:0x00fd, B:58:0x0105, B:60:0x010b, B:64:0x0130, B:65:0x0153), top: B:71:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0025  */
    /* JADX WARN: Code duplicated, block: B:83:0x0130 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: u */
    private static ArrayList m70255u(CodecKey codecKey, MediaCodecListCompat mediaCodecListCompat) throws DecoderQueryException {
        String strM70251q;
        String str;
        int i3;
        boolean z2;
        int i4;
        CodecKey codecKey2 = codecKey;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = codecKey2.f76527a;
            int codecCount = mediaCodecListCompat.getCodecCount();
            boolean zSecureDecodersExplicit = mediaCodecListCompat.secureDecodersExplicit();
            int i5 = 0;
            while (i5 < codecCount) {
                android.media.MediaCodecInfo codecInfoAt = mediaCodecListCompat.getCodecInfoAt(i5);
                if (m70217C(codecInfoAt)) {
                    i3 = i5;
                    z2 = zSecureDecodersExplicit;
                    i4 = codecCount;
                } else {
                    String name = codecInfoAt.getName();
                    if (m70219E(codecInfoAt, name, zSecureDecodersExplicit, str2) && (strM70251q = m70251q(codecInfoAt, name, str2)) != null) {
                        try {
                            android.media.MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(strM70251q);
                            boolean zMo70262b = mediaCodecListCompat.mo70262b("tunneled-playback", strM70251q, capabilitiesForType);
                            boolean zMo70261a = mediaCodecListCompat.mo70261a("tunneled-playback", strM70251q, capabilitiesForType);
                            boolean z3 = codecKey2.f76529c;
                            if ((z3 || !zMo70261a) && (!z3 || zMo70262b)) {
                                boolean zMo70262b2 = mediaCodecListCompat.mo70262b("secure-playback", strM70251q, capabilitiesForType);
                                boolean zMo70261a2 = mediaCodecListCompat.mo70261a("secure-playback", strM70251q, capabilitiesForType);
                                boolean z4 = codecKey2.f76528b;
                                if ((z4 || !zMo70261a2) && (!z4 || zMo70262b2)) {
                                    boolean zM70220F = m70220F(codecInfoAt, str2);
                                    boolean zM70222H = m70222H(codecInfoAt, str2);
                                    boolean zM70224J = m70224J(codecInfoAt);
                                    if (zSecureDecodersExplicit && codecKey2.f76528b == zMo70262b2) {
                                        i3 = i5;
                                        z2 = zSecureDecodersExplicit;
                                        i4 = codecCount;
                                        arrayList.add(MediaCodecInfo.m70118F(name, str2, strM70251q, capabilitiesForType, zM70220F, zM70222H, zM70224J, false, false));
                                    } else {
                                        if (!zSecureDecodersExplicit) {
                                            try {
                                                if (!codecKey2.f76528b) {
                                                    i3 = i5;
                                                    z2 = zSecureDecodersExplicit;
                                                    i4 = codecCount;
                                                    try {
                                                        arrayList.add(MediaCodecInfo.m70118F(name, str2, strM70251q, capabilitiesForType, zM70220F, zM70222H, zM70224J, false, false));
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        str = name;
                                                        if (Util.f80617a <= 23) {
                                                        }
                                                        Log.m73736c("MediaCodecUtil", "Failed to query codec " + str + " (" + strM70251q + ")");
                                                        throw e;
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                i3 = i5;
                                                z2 = zSecureDecodersExplicit;
                                                i4 = codecCount;
                                                str = name;
                                                if (Util.f80617a <= 23 || arrayList.isEmpty()) {
                                                    Log.m73736c("MediaCodecUtil", "Failed to query codec " + str + " (" + strM70251q + ")");
                                                    throw e;
                                                }
                                                Log.m73736c("MediaCodecUtil", "Skipping codec " + str + " (failed to query capabilities)");
                                                i5 = i3 + 1;
                                                codecKey2 = codecKey;
                                                codecCount = i4;
                                                zSecureDecodersExplicit = z2;
                                            }
                                        }
                                        strM70251q = strM70251q;
                                        i3 = i5;
                                        z2 = zSecureDecodersExplicit;
                                        i4 = codecCount;
                                        if (!z2 && zMo70262b2) {
                                            StringBuilder sb = new StringBuilder();
                                            try {
                                                sb.append(name);
                                                sb.append(".secure");
                                                str = name;
                                                try {
                                                    arrayList.add(MediaCodecInfo.m70118F(sb.toString(), str2, strM70251q, capabilitiesForType, zM70220F, zM70222H, zM70224J, false, true));
                                                    return arrayList;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    if (Util.f80617a <= 23) {
                                                    }
                                                    Log.m73736c("MediaCodecUtil", "Failed to query codec " + str + " (" + strM70251q + ")");
                                                    throw e;
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                str = name;
                                            }
                                        }
                                    }
                                } else {
                                    i3 = i5;
                                    z2 = zSecureDecodersExplicit;
                                    i4 = codecCount;
                                }
                            } else {
                                i3 = i5;
                                z2 = zSecureDecodersExplicit;
                                i4 = codecCount;
                            }
                        } catch (Exception e7) {
                            e = e7;
                            strM70251q = strM70251q;
                            str = name;
                            i3 = i5;
                            z2 = zSecureDecodersExplicit;
                            i4 = codecCount;
                        }
                    } else {
                        i3 = i5;
                        z2 = zSecureDecodersExplicit;
                        i4 = codecCount;
                    }
                }
                i5 = i3 + 1;
                codecKey2 = codecKey;
                codecCount = i4;
                zSecureDecodersExplicit = z2;
            }
            return arrayList;
        } catch (Exception e8) {
            throw new DecoderQueryException(e8);
        }
    }

    /* JADX INFO: renamed from: v */
    public static List m70256v(MediaCodecSelector mediaCodecSelector, Format format, boolean z2, boolean z3) {
        List listM70214a = mediaCodecSelector.m70214a(format.f73597n, z2, z3);
        return ImmutableList.m80202o().m80216k(listM70214a).m80216k(m70248n(mediaCodecSelector, format, z2, z3)).m80218m();
    }

    /* JADX INFO: renamed from: w */
    public static List m70257w(List list, final Format format) {
        ArrayList arrayList = new ArrayList(list);
        m70232R(arrayList, new ScoreProvider() { // from class: com.google.android.exoplayer2.mediacodec.g
            @Override // com.google.android.exoplayer2.mediacodec.MediaCodecUtil.ScoreProvider
            /* JADX INFO: renamed from: a */
            public final int mo70264a(Object obj) {
                return MediaCodecUtil.m70228N(format, (MediaCodecInfo) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: x */
    public static MediaCodecInfo m70258x() {
        return m70253s(MimeTypes.AUDIO_RAW, false, false);
    }

    /* JADX INFO: renamed from: y */
    private static Pair m70259y(String str, String[] strArr) {
        if (strArr.length < 3) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f76524a.matcher(strArr[1]);
        if (!matcher.matches()) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numM70245k = m70245k(strGroup);
        if (numM70245k == null) {
            Log.m73742i("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numM70244j = m70244j(str2);
        if (numM70244j != null) {
            return new Pair(numM70245k, numM70244j);
        }
        Log.m73742i("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    /* JADX INFO: renamed from: z */
    private static Pair m70260z(String str, String[] strArr, ColorInfo colorInfo) {
        if (strArr.length < 4) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i3 = 1;
        Matcher matcher = f76524a.matcher(strArr[1]);
        if (!matcher.matches()) {
            Log.m73742i("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                Log.m73742i("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i3 = (colorInfo == null || colorInfo.f80664d != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        Integer numM70216B = m70216B(str2);
        if (numM70216B != null) {
            return new Pair(Integer.valueOf(i3), numM70216B);
        }
        Log.m73742i("MediaCodecUtil", "Unknown HEVC level string: " + str2);
        return null;
    }
}
