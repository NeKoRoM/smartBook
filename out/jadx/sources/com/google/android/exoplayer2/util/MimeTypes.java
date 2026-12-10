package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.VisibleForTesting;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes13.dex */
@Deprecated
public final class MimeTypes {

    /* JADX INFO: renamed from: a */
    private static final ArrayList f80510a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private static final Pattern f80511b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    private static final class CustomMimeType {

        /* JADX INFO: renamed from: a */
        public final String f80512a;

        /* JADX INFO: renamed from: b */
        public final String f80513b;

        /* JADX INFO: renamed from: c */
        public final int f80514c;
    }

    @VisibleForTesting
    static final class Mp4aObjectType {

        /* JADX INFO: renamed from: a */
        public final int f80515a;

        /* JADX INFO: renamed from: b */
        public final int f80516b;

        public Mp4aObjectType(int i3, int i4) {
            this.f80515a = i3;
            this.f80516b = i4;
        }

        /* JADX INFO: renamed from: a */
        public int m73784a() {
            int i3 = this.f80516b;
            if (i3 == 2) {
                return 10;
            }
            if (i3 == 5) {
                return 11;
            }
            if (i3 == 29) {
                return 12;
            }
            if (i3 == 42) {
                return 16;
            }
            if (i3 != 22) {
                return i3 != 23 ? 0 : 15;
            }
            return 1073741824;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m73764a(String str, String str2) {
        Mp4aObjectType mp4aObjectTypeM73772i;
        int iM73784a;
        if (str == null) {
            return false;
        }
        switch (str) {
            case "audio/eac3-joc":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/ac3":
            case "audio/raw":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
                return true;
            case "audio/mp4a-latm":
                return (str2 == null || (mp4aObjectTypeM73772i = m73772i(str2)) == null || (iM73784a = mp4aObjectTypeM73772i.m73784a()) == 0 || iM73784a == 16) ? false : true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m73765b(String str, String str2) {
        return m73767d(str, str2) != null;
    }

    /* JADX INFO: renamed from: c */
    public static String m73766c(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : Util.m74002W0(str)) {
            String strM73770g = m73770g(str2);
            if (strM73770g != null && m73778o(strM73770g)) {
                return strM73770g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static String m73767d(String str, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        String[] strArrM74002W0 = Util.m74002W0(str);
        StringBuilder sb = new StringBuilder();
        for (String str3 : strArrM74002W0) {
            if (str2.equals(m73770g(str3))) {
                if (sb.length() > 0) {
                    sb.append(StringUtils.COMMA);
                }
                sb.append(str3);
            }
        }
        if (sb.length() > 0) {
            return sb.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static String m73768e(String str) {
        int size = f80510a.size();
        for (int i3 = 0; i3 < size; i3++) {
            CustomMimeType customMimeType = (CustomMimeType) f80510a.get(i3);
            if (str.startsWith(customMimeType.f80513b)) {
                return customMimeType.f80512a;
            }
        }
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: f */
    public static int m73769f(String str, String str2) {
        Mp4aObjectType mp4aObjectTypeM73772i;
        str.hashCode();
        byte b3 = -1;
        switch (str.hashCode()) {
            case -2123537834:
                if (str.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_E_AC3_JOC)) {
                    b3 = 0;
                }
                break;
            case -1365340241:
                if (str.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_DTS_EXPRESS)) {
                    b3 = 1;
                }
                break;
            case -1095064472:
                if (str.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_DTS)) {
                    b3 = 2;
                }
                break;
            case -53558318:
                if (str.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AAC)) {
                    b3 = 3;
                }
                break;
            case 187078296:
                if (str.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AC3)) {
                    b3 = 4;
                }
                break;
            case 187078297:
                if (str.equals("audio/ac4")) {
                    b3 = 5;
                }
                break;
            case 550520934:
                if (str.equals("audio/vnd.dts.uhd;profile=p2")) {
                    b3 = 6;
                }
                break;
            case 1504578661:
                if (str.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_E_AC3)) {
                    b3 = 7;
                }
                break;
            case 1504831518:
                if (str.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MPEG)) {
                    b3 = 8;
                }
                break;
            case 1504891608:
                if (str.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_OPUS)) {
                    b3 = 9;
                }
                break;
            case 1505942594:
                if (str.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_DTS_HD)) {
                    b3 = 10;
                }
                break;
            case 1556697186:
                if (str.equals(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_TRUEHD)) {
                    b3 = Ascii.f52493VT;
                }
                break;
        }
        switch (b3) {
            case 0:
                return 18;
            case 1:
                return 8;
            case 2:
                return 7;
            case 3:
                if (str2 == null || (mp4aObjectTypeM73772i = m73772i(str2)) == null) {
                    return 0;
                }
                return mp4aObjectTypeM73772i.m73784a();
            case 4:
                return 5;
            case 5:
                return 17;
            case 6:
                return 30;
            case 7:
                return 6;
            case 8:
                return 9;
            case 9:
                return 20;
            case 10:
                return 8;
            case 11:
                return 14;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public static String m73770g(String str) {
        Mp4aObjectType mp4aObjectTypeM73772i;
        String strM73771h = null;
        if (str == null) {
            return null;
        }
        String strM79169e = com.google.common.base.Ascii.m79169e(str.trim());
        if (strM79169e.startsWith("avc1") || strM79169e.startsWith("avc3")) {
            return "video/avc";
        }
        if (strM79169e.startsWith("hev1") || strM79169e.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (strM79169e.startsWith("dvav") || strM79169e.startsWith("dva1") || strM79169e.startsWith("dvhe") || strM79169e.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (strM79169e.startsWith("av01")) {
            return com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
        }
        if (strM79169e.startsWith("vp9") || strM79169e.startsWith("vp09")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_VP9;
        }
        if (strM79169e.startsWith("vp8") || strM79169e.startsWith("vp08")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_VP8;
        }
        if (strM79169e.startsWith("mp4a")) {
            if (strM79169e.startsWith("mp4a.") && (mp4aObjectTypeM73772i = m73772i(strM79169e)) != null) {
                strM73771h = m73771h(mp4aObjectTypeM73772i.f80515a);
            }
            return strM73771h == null ? com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AAC : strM73771h;
        }
        if (strM79169e.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (strM79169e.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (strM79169e.startsWith("ac-3") || strM79169e.startsWith("dac3")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AC3;
        }
        if (strM79169e.startsWith("ec-3") || strM79169e.startsWith("dec3")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_E_AC3;
        }
        if (strM79169e.startsWith("ec+3")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_E_AC3_JOC;
        }
        if (strM79169e.startsWith("ac-4") || strM79169e.startsWith("dac4")) {
            return "audio/ac4";
        }
        if (strM79169e.startsWith("dtsc")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_DTS;
        }
        if (strM79169e.startsWith("dtse")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_DTS_EXPRESS;
        }
        if (strM79169e.startsWith("dtsh") || strM79169e.startsWith("dtsl")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_DTS_HD;
        }
        if (strM79169e.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
        }
        if (strM79169e.startsWith("opus")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_OPUS;
        }
        if (strM79169e.startsWith("vorbis")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_VORBIS;
        }
        if (strM79169e.startsWith("flac")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_FLAC;
        }
        if (strM79169e.startsWith("stpp")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_TTML;
        }
        if (strM79169e.startsWith("wvtt")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.TEXT_VTT;
        }
        if (strM79169e.contains("cea708")) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_CEA708;
        }
        return (strM79169e.contains("eia608") || strM79169e.contains("cea608")) ? com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_CEA608 : m73768e(strM79169e);
    }

    /* JADX INFO: renamed from: h */
    public static String m73771h(int i3) {
        if (i3 == 32) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_MP4V;
        }
        if (i3 == 33) {
            return "video/avc";
        }
        if (i3 == 35) {
            return "video/hevc";
        }
        if (i3 == 64) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AAC;
        }
        if (i3 == 163) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_VC1;
        }
        if (i3 == 177) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_VP9;
        }
        if (i3 == 165) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AC3;
        }
        if (i3 == 166) {
            return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_E_AC3;
        }
        switch (i3) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_MPEG2;
            case 102:
            case InterfaceC13347c3.d.b.f99513d /* 103 */:
            case 104:
                return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_AAC;
            case 105:
            case 107:
                return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MPEG;
            case 106:
                return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.VIDEO_MPEG;
            default:
                switch (i3) {
                    case 169:
                    case 172:
                        return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_DTS;
                    case 170:
                    case 171:
                        return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_DTS_HD;
                    case 173:
                        return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_OPUS;
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* JADX INFO: renamed from: i */
    static Mp4aObjectType m73772i(String str) {
        Matcher matcher = f80511b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) Assertions.m73586e(matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new Mp4aObjectType(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    private static String m73773j(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    /* JADX INFO: renamed from: k */
    public static int m73774k(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m73778o(str)) {
            return 1;
        }
        if (m73782s(str)) {
            return 2;
        }
        if (m73781r(str)) {
            return 3;
        }
        if (m73779p(str)) {
            return 4;
        }
        if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_ID3.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_EMSG.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_SCTE35.equals(str)) {
            return 5;
        }
        if (com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        return m73775l(str);
    }

    /* JADX INFO: renamed from: l */
    private static int m73775l(String str) {
        int size = f80510a.size();
        for (int i3 = 0; i3 < size; i3++) {
            CustomMimeType customMimeType = (CustomMimeType) f80510a.get(i3);
            if (str.equals(customMimeType.f80512a)) {
                return customMimeType.f80514c;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public static int m73776m(String str) {
        return m73774k(m73770g(str));
    }

    /* JADX INFO: renamed from: n */
    public static String m73777n(String str) {
        if (str == null) {
            return null;
        }
        for (String str2 : Util.m74002W0(str)) {
            String strM73770g = m73770g(str2);
            if (strM73770g != null && m73782s(strM73770g)) {
                return strM73770g;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static boolean m73778o(String str) {
        return "audio".equals(m73773j(str));
    }

    /* JADX INFO: renamed from: p */
    public static boolean m73779p(String str) {
        return "image".equals(m73773j(str));
    }

    /* JADX INFO: renamed from: q */
    public static boolean m73780q(String str) {
        if (str == null) {
            return false;
        }
        return str.startsWith("video/webm") || str.startsWith(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_WEBM) || str.startsWith(com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_WEBM) || str.startsWith("video/x-matroska") || str.startsWith("audio/x-matroska") || str.startsWith("application/x-matroska");
    }

    /* JADX INFO: renamed from: r */
    public static boolean m73781r(String str) {
        return "text".equals(m73773j(str)) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_CEA608.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_CEA708.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_MP4CEA608.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_SUBRIP.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_TTML.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_TX3G.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_MP4VTT.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_RAWCC.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_VOBSUB.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_PGS.equals(str) || com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.APPLICATION_DVBSUBS.equals(str);
    }

    /* JADX INFO: renamed from: s */
    public static boolean m73782s(String str) {
        return "video".equals(m73773j(str));
    }

    /* JADX INFO: renamed from: t */
    public static String m73783t(String str) {
        str.hashCode();
        switch (str) {
            case "audio/x-flac":
                return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_FLAC;
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mp3":
                return com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes.AUDIO_MPEG;
            default:
                return str;
        }
    }
}
