package androidx.media3.exoplayer.mediacodec;

import android.annotation.SuppressLint;
import android.media.MediaCodecList;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.RequiresApi;
import androidx.media3.common.ColorInfo;
import androidx.media3.common.Format;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.applovin.exoplayer2.common.base.Ascii;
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
@UnstableApi
public final class MediaCodecUtil {

    /* JADX INFO: renamed from: a */
    private static final Pattern f42261a = Pattern.compile("^\\D?(\\d+)$");

    /* JADX INFO: renamed from: b */
    private static final HashMap f42262b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static int f42263c = -1;

    /* JADX INFO: loaded from: classes6.dex */
    private static final class CodecKey {

        /* JADX INFO: renamed from: a */
        public final String f42264a;

        /* JADX INFO: renamed from: b */
        public final boolean f42265b;

        /* JADX INFO: renamed from: c */
        public final boolean f42266c;

        public CodecKey(String str, boolean z2, boolean z3) {
            this.f42264a = str;
            this.f42265b = z2;
            this.f42266c = z3;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || obj.getClass() != CodecKey.class) {
                return false;
            }
            CodecKey codecKey = (CodecKey) obj;
            return TextUtils.equals(this.f42264a, codecKey.f42264a) && this.f42265b == codecKey.f42265b && this.f42266c == codecKey.f42266c;
        }

        public int hashCode() {
            return ((((this.f42264a.hashCode() + 31) * 31) + (this.f42265b ? 1231 : 1237)) * 31) + (this.f42266c ? 1231 : 1237);
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static class DecoderQueryException extends Exception {
        private DecoderQueryException(Throwable th) {
            super("Failed to query underlying media codecs", th);
        }
    }

    private interface MediaCodecListCompat {
        /* JADX INFO: renamed from: a */
        boolean mo35613a(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities);

        /* JADX INFO: renamed from: b */
        boolean mo35614b(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities);

        int getCodecCount();

        android.media.MediaCodecInfo getCodecInfoAt(int i3);

        boolean secureDecodersExplicit();
    }

    /* JADX INFO: loaded from: classes2.dex */
    private static final class MediaCodecListCompatV16 implements MediaCodecListCompat {
        private MediaCodecListCompatV16() {
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: a */
        public boolean mo35613a(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return false;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: b */
        public boolean mo35614b(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return "secure-playback".equals(str) && "video/avc".equals(str2);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public int getCodecCount() {
            return MediaCodecList.getCodecCount();
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public android.media.MediaCodecInfo getCodecInfoAt(int i3) {
            return MediaCodecList.getCodecInfoAt(i3);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean secureDecodersExplicit() {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    private static final class MediaCodecListCompatV21 implements MediaCodecListCompat {

        /* JADX INFO: renamed from: a */
        private final int f42267a;

        /* JADX INFO: renamed from: b */
        private android.media.MediaCodecInfo[] f42268b;

        public MediaCodecListCompatV21(boolean z2, boolean z3) {
            this.f42267a = (z2 || z3) ? 1 : 0;
        }

        /* JADX INFO: renamed from: c */
        private void m35615c() {
            if (this.f42268b == null) {
                this.f42268b = new MediaCodecList(this.f42267a).getCodecInfos();
            }
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: a */
        public boolean mo35613a(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureRequired(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        /* JADX INFO: renamed from: b */
        public boolean mo35614b(String str, String str2, android.media.MediaCodecInfo.CodecCapabilities codecCapabilities) {
            return codecCapabilities.isFeatureSupported(str);
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public int getCodecCount() {
            m35615c();
            return this.f42268b.length;
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public android.media.MediaCodecInfo getCodecInfoAt(int i3) {
            m35615c();
            return this.f42268b[i3];
        }

        @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.MediaCodecListCompat
        public boolean secureDecodersExplicit() {
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes6.dex */
    interface ScoreProvider<T> {
        /* JADX INFO: renamed from: a */
        int mo35616a(Object obj);
    }

    /* JADX INFO: renamed from: A */
    private static Pair m35567A(String str, String[] strArr) {
        if (strArr.length < 3) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
        try {
            int i3 = Integer.parseInt(strArr[1]);
            int i4 = Integer.parseInt(strArr[2]);
            int iM35586T = m35586T(i3);
            if (iM35586T == -1) {
                Log.m32767i("MediaCodecUtil", "Unknown VP9 profile: " + i3);
                return null;
            }
            int iM35585S = m35585S(i4);
            if (iM35585S != -1) {
                return new Pair(Integer.valueOf(iM35586T), Integer.valueOf(iM35585S));
            }
            Log.m32767i("MediaCodecUtil", "Unknown VP9 level: " + i4);
            return null;
        } catch (NumberFormatException unused) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed VP9 codec string: " + str);
            return null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: B */
    private static Integer m35568B(String str) {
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
    private static boolean m35569C(android.media.MediaCodecInfo mediaCodecInfo) {
        return Util.f39943a >= 29 && m35570D(mediaCodecInfo);
    }

    /* JADX INFO: renamed from: D */
    private static boolean m35570D(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isAlias();
    }

    /* JADX INFO: renamed from: E */
    private static boolean m35571E(android.media.MediaCodecInfo mediaCodecInfo, String str, boolean z2, String str2) {
        if (mediaCodecInfo.isEncoder() || (!z2 && str.endsWith(".secure"))) {
            return false;
        }
        int i3 = Util.f39943a;
        if (i3 < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
            return false;
        }
        if (i3 < 18 && "OMX.MTK.AUDIO.DECODER.AAC".equals(str)) {
            String str3 = Util.f39944b;
            if ("a70".equals(str3) || ("Xiaomi".equals(Util.f39945c) && str3.startsWith("HM"))) {
                return false;
            }
        }
        if (i3 == 16 && "OMX.qcom.audio.decoder.mp3".equals(str)) {
            String str4 = Util.f39944b;
            if ("dlxu".equals(str4) || "protou".equals(str4) || "ville".equals(str4) || "villeplus".equals(str4) || "villec2".equals(str4) || str4.startsWith("gee") || "C6602".equals(str4) || "C6603".equals(str4) || "C6606".equals(str4) || "C6616".equals(str4) || "L36h".equals(str4) || "SO-02E".equals(str4)) {
                return false;
            }
        }
        if (i3 == 16 && "OMX.qcom.audio.decoder.aac".equals(str)) {
            String str5 = Util.f39944b;
            if ("C1504".equals(str5) || "C1505".equals(str5) || "C1604".equals(str5) || "C1605".equals(str5)) {
                return false;
            }
        }
        if (i3 < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(Util.f39945c))) {
            String str6 = Util.f39944b;
            if (str6.startsWith("zeroflte") || str6.startsWith("zerolte") || str6.startsWith("zenlte") || "SC-05G".equals(str6) || "marinelteatt".equals(str6) || "404SC".equals(str6) || "SC-04G".equals(str6) || "SCV31".equals(str6)) {
                return false;
            }
        }
        if (i3 <= 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(Util.f39945c)) {
            String str7 = Util.f39944b;
            if (str7.startsWith("d2") || str7.startsWith("serrano") || str7.startsWith("jflte") || str7.startsWith("santos") || str7.startsWith("t0")) {
                return false;
            }
        }
        if (i3 <= 19 && Util.f39944b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
            return false;
        }
        return (i3 <= 23 && MimeTypes.AUDIO_E_AC3_JOC.equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
    }

    /* JADX INFO: renamed from: F */
    private static boolean m35572F(android.media.MediaCodecInfo mediaCodecInfo, String str) {
        return Util.f39943a >= 29 ? m35573G(mediaCodecInfo) : !m35574H(mediaCodecInfo, str);
    }

    /* JADX INFO: renamed from: G */
    private static boolean m35573G(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isHardwareAccelerated();
    }

    /* JADX INFO: renamed from: H */
    private static boolean m35574H(android.media.MediaCodecInfo mediaCodecInfo, String str) {
        if (Util.f39943a >= 29) {
            return m35575I(mediaCodecInfo);
        }
        if (androidx.media3.common.MimeTypes.m32127o(str)) {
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
    private static boolean m35575I(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isSoftwareOnly();
    }

    /* JADX INFO: renamed from: J */
    private static boolean m35576J(android.media.MediaCodecInfo mediaCodecInfo) {
        if (Util.f39943a >= 29) {
            return m35577K(mediaCodecInfo);
        }
        String strM79169e = com.google.common.base.Ascii.m79169e(mediaCodecInfo.getName());
        return (strM79169e.startsWith("omx.google.") || strM79169e.startsWith("c2.android.") || strM79169e.startsWith("c2.google.")) ? false : true;
    }

    /* JADX INFO: renamed from: K */
    private static boolean m35577K(android.media.MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.isVendor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static /* synthetic */ int m35578L(MediaCodecInfo mediaCodecInfo) {
        String str = mediaCodecInfo.f42172a;
        if (str.startsWith("OMX.google") || str.startsWith("c2.android")) {
            return 1;
        }
        return (Util.f39943a >= 26 || !str.equals("OMX.MTK.AUDIO.DECODER.RAW")) ? 0 : -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static /* synthetic */ int m35579M(MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.f42172a.startsWith("OMX.google") ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static /* synthetic */ int m35580N(Format format, MediaCodecInfo mediaCodecInfo) {
        return mediaCodecInfo.m35487m(format) ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static /* synthetic */ int m35581O(ScoreProvider scoreProvider, Object obj, Object obj2) {
        return scoreProvider.mo35616a(obj2) - scoreProvider.mo35616a(obj);
    }

    /* JADX INFO: renamed from: P */
    public static int m35582P() {
        if (f42263c == -1) {
            int iMax = 0;
            MediaCodecInfo mediaCodecInfoM35605s = m35605s("video/avc", false, false);
            if (mediaCodecInfoM35605s != null) {
                android.media.MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArrM35484g = mediaCodecInfoM35605s.m35484g();
                int length = codecProfileLevelArrM35484g.length;
                int iMax2 = 0;
                while (iMax < length) {
                    iMax2 = Math.max(m35594h(codecProfileLevelArrM35484g[iMax].level), iMax2);
                    iMax++;
                }
                iMax = Math.max(iMax2, Util.f39943a >= 21 ? 345600 : 172800);
            }
            f42263c = iMax;
        }
        return f42263c;
    }

    /* JADX INFO: renamed from: Q */
    private static int m35583Q(int i3) {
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
    private static void m35584R(List list, final ScoreProvider scoreProvider) {
        Collections.sort(list, new Comparator() { // from class: androidx.media3.exoplayer.mediacodec.x
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return MediaCodecUtil.m35581O(scoreProvider, obj, obj2);
            }
        });
    }

    /* JADX INFO: renamed from: S */
    private static int m35585S(int i3) {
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
    private static int m35586T(int i3) {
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
    private static void m35591e(String str, List list) {
        if (MimeTypes.AUDIO_RAW.equals(str)) {
            if (Util.f39943a < 26 && Util.f39944b.equals("R9") && list.size() == 1 && ((MediaCodecInfo) list.get(0)).f42172a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                list.add(MediaCodecInfo.m35465D("OMX.google.raw.decoder", MimeTypes.AUDIO_RAW, MimeTypes.AUDIO_RAW, null, false, true, false, false, false));
            }
            m35584R(list, new ScoreProvider() { // from class: androidx.media3.exoplayer.mediacodec.u
                @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
                /* JADX INFO: renamed from: a */
                public final int mo35616a(Object obj) {
                    return MediaCodecUtil.m35578L((MediaCodecInfo) obj);
                }
            });
        }
        int i3 = Util.f39943a;
        if (i3 < 21 && list.size() > 1) {
            String str2 = ((MediaCodecInfo) list.get(0)).f42172a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                m35584R(list, new ScoreProvider() { // from class: androidx.media3.exoplayer.mediacodec.v
                    @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
                    /* JADX INFO: renamed from: a */
                    public final int mo35616a(Object obj) {
                        return MediaCodecUtil.m35579M((MediaCodecInfo) obj);
                    }
                });
            }
        }
        if (i3 >= 32 || list.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((MediaCodecInfo) list.get(0)).f42172a)) {
            return;
        }
        list.add((MediaCodecInfo) list.remove(0));
    }

    /* JADX INFO: renamed from: f */
    private static int m35592f(int i3) {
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
    private static int m35593g(int i3) {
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
    private static int m35594h(int i3) {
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
    private static int m35595i(int i3) {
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
    private static Integer m35596j(String str) {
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
    private static Integer m35597k(String str) {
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
    private static Pair m35598l(String str, String[] strArr) {
        int iM35583Q;
        if (strArr.length != 3) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
            return null;
        }
        try {
            if (MimeTypes.AUDIO_AAC.equals(androidx.media3.common.MimeTypes.m32120h(Integer.parseInt(strArr[1], 16))) && (iM35583Q = m35583Q(Integer.parseInt(strArr[2]))) != -1) {
                return new Pair(Integer.valueOf(iM35583Q), 0);
            }
        } catch (NumberFormatException unused) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed MP4A codec string: " + str);
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public static String m35599m(Format format) {
        Pair pairM35604r;
        if (MimeTypes.AUDIO_E_AC3_JOC.equals(format.f38947n)) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (!"video/dolby-vision".equals(format.f38947n) || (pairM35604r = m35604r(format)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairM35604r.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static List m35600n(MediaCodecSelector mediaCodecSelector, Format format, boolean z2, boolean z3) {
        String strM35599m = m35599m(format);
        return strM35599m == null ? ImmutableList.m80208z() : mediaCodecSelector.mo35566a(strM35599m, z2, z3);
    }

    /* JADX INFO: renamed from: o */
    private static Pair m35601o(String str, String[] strArr, ColorInfo colorInfo) {
        int i3;
        if (strArr.length < 4) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
        int i4 = 1;
        try {
            int i5 = Integer.parseInt(strArr[1]);
            int i6 = Integer.parseInt(strArr[2].substring(0, 2));
            int i7 = Integer.parseInt(strArr[3]);
            if (i5 != 0) {
                Log.m32767i("MediaCodecUtil", "Unknown AV1 profile: " + i5);
                return null;
            }
            if (i7 != 8 && i7 != 10) {
                Log.m32767i("MediaCodecUtil", "Unknown AV1 bit depth: " + i7);
                return null;
            }
            if (i7 != 8) {
                i4 = (colorInfo == null || !(colorInfo.f38854f != null || (i3 = colorInfo.f38853d) == 7 || i3 == 6)) ? 2 : 4096;
            }
            int iM35592f = m35592f(i6);
            if (iM35592f != -1) {
                return new Pair(Integer.valueOf(i4), Integer.valueOf(iM35592f));
            }
            Log.m32767i("MediaCodecUtil", "Unknown AV1 level: " + i6);
            return null;
        } catch (NumberFormatException unused) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed AV1 codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    private static Pair m35602p(String str, String[] strArr) {
        int i3;
        int i4;
        if (strArr.length < 2) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
        try {
            if (strArr[1].length() == 6) {
                i4 = Integer.parseInt(strArr[1].substring(0, 2), 16);
                i3 = Integer.parseInt(strArr[1].substring(4), 16);
            } else {
                if (strArr.length < 3) {
                    Log.m32767i("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
                    return null;
                }
                int i5 = Integer.parseInt(strArr[1]);
                i3 = Integer.parseInt(strArr[2]);
                i4 = i5;
            }
            int iM35595i = m35595i(i4);
            if (iM35595i == -1) {
                Log.m32767i("MediaCodecUtil", "Unknown AVC profile: " + i4);
                return null;
            }
            int iM35593g = m35593g(i3);
            if (iM35593g != -1) {
                return new Pair(Integer.valueOf(iM35595i), Integer.valueOf(iM35593g));
            }
            Log.m32767i("MediaCodecUtil", "Unknown AVC level: " + i3);
            return null;
        } catch (NumberFormatException unused) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed AVC codec string: " + str);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    private static String m35603q(android.media.MediaCodecInfo mediaCodecInfo, String str, String str2) {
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
    public static Pair m35604r(Format format) {
        byte b3 = 0;
        String str = format.f38944k;
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("\\.");
        if ("video/dolby-vision".equals(format.f38947n)) {
            return m35611y(format.f38944k, strArrSplit);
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
                return m35601o(format.f38944k, strArrSplit, format.f38959z);
            case 1:
            case 2:
                return m35602p(format.f38944k, strArrSplit);
            case 3:
            case 4:
                return m35612z(format.f38944k, strArrSplit, format.f38959z);
            case 5:
                return m35598l(format.f38944k, strArrSplit);
            case 6:
                return m35567A(format.f38944k, strArrSplit);
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: s */
    public static MediaCodecInfo m35605s(String str, boolean z2, boolean z3) {
        List listM35606t = m35606t(str, z2, z3);
        if (listM35606t.isEmpty()) {
            return null;
        }
        return (MediaCodecInfo) listM35606t.get(0);
    }

    /* JADX INFO: renamed from: t */
    public static synchronized List m35606t(String str, boolean z2, boolean z3) {
        try {
            CodecKey codecKey = new CodecKey(str, z2, z3);
            HashMap map = f42262b;
            List list = (List) map.get(codecKey);
            if (list != null) {
                return list;
            }
            int i3 = Util.f39943a;
            ArrayList arrayListM35607u = m35607u(codecKey, i3 >= 21 ? new MediaCodecListCompatV21(z2, z3) : new MediaCodecListCompatV16());
            if (z2 && arrayListM35607u.isEmpty() && 21 <= i3 && i3 <= 23) {
                arrayListM35607u = m35607u(codecKey, new MediaCodecListCompatV16());
                if (!arrayListM35607u.isEmpty()) {
                    Log.m32767i("MediaCodecUtil", "MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((MediaCodecInfo) arrayListM35607u.get(0)).f42172a);
                }
            }
            m35591e(str, arrayListM35607u);
            ImmutableList immutableListM80205u = ImmutableList.m80205u(arrayListM35607u);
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
    private static ArrayList m35607u(CodecKey codecKey, MediaCodecListCompat mediaCodecListCompat) throws DecoderQueryException {
        String strM35603q;
        String str;
        int i3;
        boolean z2;
        int i4;
        CodecKey codecKey2 = codecKey;
        try {
            ArrayList arrayList = new ArrayList();
            String str2 = codecKey2.f42264a;
            int codecCount = mediaCodecListCompat.getCodecCount();
            boolean zSecureDecodersExplicit = mediaCodecListCompat.secureDecodersExplicit();
            int i5 = 0;
            while (i5 < codecCount) {
                android.media.MediaCodecInfo codecInfoAt = mediaCodecListCompat.getCodecInfoAt(i5);
                if (m35569C(codecInfoAt)) {
                    i3 = i5;
                    z2 = zSecureDecodersExplicit;
                    i4 = codecCount;
                } else {
                    String name = codecInfoAt.getName();
                    if (m35571E(codecInfoAt, name, zSecureDecodersExplicit, str2) && (strM35603q = m35603q(codecInfoAt, name, str2)) != null) {
                        try {
                            android.media.MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(strM35603q);
                            boolean zMo35614b = mediaCodecListCompat.mo35614b("tunneled-playback", strM35603q, capabilitiesForType);
                            boolean zMo35613a = mediaCodecListCompat.mo35613a("tunneled-playback", strM35603q, capabilitiesForType);
                            boolean z3 = codecKey2.f42266c;
                            if ((z3 || !zMo35613a) && (!z3 || zMo35614b)) {
                                boolean zMo35614b2 = mediaCodecListCompat.mo35614b("secure-playback", strM35603q, capabilitiesForType);
                                boolean zMo35613a2 = mediaCodecListCompat.mo35613a("secure-playback", strM35603q, capabilitiesForType);
                                boolean z4 = codecKey2.f42265b;
                                if ((z4 || !zMo35613a2) && (!z4 || zMo35614b2)) {
                                    boolean zM35572F = m35572F(codecInfoAt, str2);
                                    boolean zM35574H = m35574H(codecInfoAt, str2);
                                    boolean zM35576J = m35576J(codecInfoAt);
                                    if (zSecureDecodersExplicit && codecKey2.f42265b == zMo35614b2) {
                                        i3 = i5;
                                        z2 = zSecureDecodersExplicit;
                                        i4 = codecCount;
                                        arrayList.add(MediaCodecInfo.m35465D(name, str2, strM35603q, capabilitiesForType, zM35572F, zM35574H, zM35576J, false, false));
                                    } else {
                                        if (!zSecureDecodersExplicit) {
                                            try {
                                                if (!codecKey2.f42265b) {
                                                    i3 = i5;
                                                    z2 = zSecureDecodersExplicit;
                                                    i4 = codecCount;
                                                    try {
                                                        arrayList.add(MediaCodecInfo.m35465D(name, str2, strM35603q, capabilitiesForType, zM35572F, zM35574H, zM35576J, false, false));
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        str = name;
                                                        if (Util.f39943a <= 23) {
                                                        }
                                                        Log.m32761c("MediaCodecUtil", "Failed to query codec " + str + " (" + strM35603q + ")");
                                                        throw e;
                                                    }
                                                }
                                            } catch (Exception e4) {
                                                e = e4;
                                                i3 = i5;
                                                z2 = zSecureDecodersExplicit;
                                                i4 = codecCount;
                                                str = name;
                                                if (Util.f39943a <= 23 || arrayList.isEmpty()) {
                                                    Log.m32761c("MediaCodecUtil", "Failed to query codec " + str + " (" + strM35603q + ")");
                                                    throw e;
                                                }
                                                Log.m32761c("MediaCodecUtil", "Skipping codec " + str + " (failed to query capabilities)");
                                                i5 = i3 + 1;
                                                codecKey2 = codecKey;
                                                codecCount = i4;
                                                zSecureDecodersExplicit = z2;
                                            }
                                        }
                                        strM35603q = strM35603q;
                                        i3 = i5;
                                        z2 = zSecureDecodersExplicit;
                                        i4 = codecCount;
                                        if (!z2 && zMo35614b2) {
                                            StringBuilder sb = new StringBuilder();
                                            try {
                                                sb.append(name);
                                                sb.append(".secure");
                                                str = name;
                                                try {
                                                    arrayList.add(MediaCodecInfo.m35465D(sb.toString(), str2, strM35603q, capabilitiesForType, zM35572F, zM35574H, zM35576J, false, true));
                                                    return arrayList;
                                                } catch (Exception e5) {
                                                    e = e5;
                                                    if (Util.f39943a <= 23) {
                                                    }
                                                    Log.m32761c("MediaCodecUtil", "Failed to query codec " + str + " (" + strM35603q + ")");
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
                            strM35603q = strM35603q;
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
    public static List m35608v(MediaCodecSelector mediaCodecSelector, Format format, boolean z2, boolean z3) {
        List listMo35566a = mediaCodecSelector.mo35566a(format.f38947n, z2, z3);
        return ImmutableList.m80202o().m80216k(listMo35566a).m80216k(m35600n(mediaCodecSelector, format, z2, z3)).m80218m();
    }

    /* JADX INFO: renamed from: w */
    public static List m35609w(List list, final Format format) {
        ArrayList arrayList = new ArrayList(list);
        m35584R(arrayList, new ScoreProvider() { // from class: androidx.media3.exoplayer.mediacodec.w
            @Override // androidx.media3.exoplayer.mediacodec.MediaCodecUtil.ScoreProvider
            /* JADX INFO: renamed from: a */
            public final int mo35616a(Object obj) {
                return MediaCodecUtil.m35580N(format, (MediaCodecInfo) obj);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: x */
    public static MediaCodecInfo m35610x() {
        return m35605s(MimeTypes.AUDIO_RAW, false, false);
    }

    /* JADX INFO: renamed from: y */
    private static Pair m35611y(String str, String[] strArr) {
        if (strArr.length < 3) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        Matcher matcher = f42261a.matcher(strArr[1]);
        if (!matcher.matches()) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed Dolby Vision codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        Integer numM35597k = m35597k(strGroup);
        if (numM35597k == null) {
            Log.m32767i("MediaCodecUtil", "Unknown Dolby Vision profile string: " + strGroup);
            return null;
        }
        String str2 = strArr[2];
        Integer numM35596j = m35596j(str2);
        if (numM35596j != null) {
            return new Pair(numM35597k, numM35596j);
        }
        Log.m32767i("MediaCodecUtil", "Unknown Dolby Vision level string: " + str2);
        return null;
    }

    /* JADX INFO: renamed from: z */
    private static Pair m35612z(String str, String[] strArr, ColorInfo colorInfo) {
        if (strArr.length < 4) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        int i3 = 1;
        Matcher matcher = f42261a.matcher(strArr[1]);
        if (!matcher.matches()) {
            Log.m32767i("MediaCodecUtil", "Ignoring malformed HEVC codec string: " + str);
            return null;
        }
        String strGroup = matcher.group(1);
        if (!"1".equals(strGroup)) {
            if (!"2".equals(strGroup)) {
                Log.m32767i("MediaCodecUtil", "Unknown HEVC profile string: " + strGroup);
                return null;
            }
            i3 = (colorInfo == null || colorInfo.f38853d != 6) ? 2 : 4096;
        }
        String str2 = strArr[3];
        Integer numM35568B = m35568B(str2);
        if (numM35568B != null) {
            return new Pair(Integer.valueOf(i3), numM35568B);
        }
        Log.m32767i("MediaCodecUtil", "Unknown HEVC level string: " + str2);
        return null;
    }
}
