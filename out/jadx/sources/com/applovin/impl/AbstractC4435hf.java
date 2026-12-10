package com.applovin.impl;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.applovin.impl.hf */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC4435hf {

    /* JADX INFO: renamed from: a */
    private static final ArrayList f54947a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private static final Pattern f54948b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX INFO: renamed from: com.applovin.impl.hf$a */
    static final class a {

        /* JADX INFO: renamed from: a */
        public final int f54949a;

        /* JADX INFO: renamed from: b */
        public final int f54950b;

        public a(int i3, int i4) {
            this.f54949a = i3;
            this.f54950b = i4;
        }

        /* JADX INFO: renamed from: a */
        public int m48545a() {
            int i3 = this.f54950b;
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
    public static String m48532a(int i3) {
        if (i3 == 32) {
            return MimeTypes.VIDEO_MP4V;
        }
        if (i3 == 33) {
            return "video/avc";
        }
        if (i3 == 35) {
            return "video/hevc";
        }
        if (i3 == 64) {
            return MimeTypes.AUDIO_AAC;
        }
        if (i3 == 163) {
            return MimeTypes.VIDEO_VC1;
        }
        if (i3 == 177) {
            return MimeTypes.VIDEO_VP9;
        }
        if (i3 == 165) {
            return MimeTypes.AUDIO_AC3;
        }
        if (i3 == 166) {
            return MimeTypes.AUDIO_E_AC3;
        }
        switch (i3) {
            case 96:
            case 97:
            case 98:
            case 99:
            case 100:
            case 101:
                return MimeTypes.VIDEO_MPEG2;
            case 102:
            case InterfaceC13347c3.d.b.f99513d /* 103 */:
            case 104:
                return MimeTypes.AUDIO_AAC;
            case 105:
            case 107:
                return MimeTypes.AUDIO_MPEG;
            case 106:
                return MimeTypes.VIDEO_MPEG;
            default:
                switch (i3) {
                    case 169:
                    case 172:
                        return MimeTypes.AUDIO_DTS;
                    case 170:
                    case 171:
                        return MimeTypes.AUDIO_DTS_HD;
                    case 173:
                        return MimeTypes.AUDIO_OPUS;
                    case 174:
                        return "audio/ac4";
                    default:
                        return null;
                }
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m48533a(String str) {
        ArrayList arrayList = f54947a;
        if (arrayList.size() <= 0) {
            return null;
        }
        AbstractC4241c8.m46799a(arrayList.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m48534a(String str, String str2) {
        a aVarM48537c;
        int iM48545a;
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
                return (str2 == null || (aVarM48537c = m48537c(str2)) == null || (iM48545a = aVarM48537c.m48545a()) == 0 || iM48545a == 16) ? false : true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m48535b(String str, String str2) {
        a aVarM48537c;
        str.hashCode();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (aVarM48537c = m48537c(str2)) == null) {
                    return 0;
                }
                return aVarM48537c.m48545a();
            case "audio/ac3":
                return 5;
            case "audio/ac4":
                return 17;
            case "audio/eac3":
                return 6;
            case "audio/mpeg":
                return 9;
            case "audio/vnd.dts.hd":
                return 8;
            case "audio/true-hd":
                return 14;
            default:
                return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m48536b(String str) {
        a aVarM48537c;
        String strM48532a = null;
        if (str == null) {
            return null;
        }
        String lowerCase = Ascii.toLowerCase(str.trim());
        if (lowerCase.startsWith("avc1") || lowerCase.startsWith("avc3")) {
            return "video/avc";
        }
        if (lowerCase.startsWith("hev1") || lowerCase.startsWith("hvc1")) {
            return "video/hevc";
        }
        if (lowerCase.startsWith("dvav") || lowerCase.startsWith("dva1") || lowerCase.startsWith("dvhe") || lowerCase.startsWith("dvh1")) {
            return "video/dolby-vision";
        }
        if (lowerCase.startsWith("av01")) {
            return com.unity3d.services.core.device.MimeTypes.VIDEO_AV1;
        }
        if (lowerCase.startsWith("vp9") || lowerCase.startsWith("vp09")) {
            return MimeTypes.VIDEO_VP9;
        }
        if (lowerCase.startsWith("vp8") || lowerCase.startsWith("vp08")) {
            return MimeTypes.VIDEO_VP8;
        }
        if (lowerCase.startsWith("mp4a")) {
            if (lowerCase.startsWith("mp4a.") && (aVarM48537c = m48537c(lowerCase)) != null) {
                strM48532a = m48532a(aVarM48537c.f54949a);
            }
            return strM48532a == null ? MimeTypes.AUDIO_AAC : strM48532a;
        }
        if (lowerCase.startsWith("mha1")) {
            return "audio/mha1";
        }
        if (lowerCase.startsWith("mhm1")) {
            return "audio/mhm1";
        }
        if (lowerCase.startsWith("ac-3") || lowerCase.startsWith("dac3")) {
            return MimeTypes.AUDIO_AC3;
        }
        if (lowerCase.startsWith("ec-3") || lowerCase.startsWith("dec3")) {
            return MimeTypes.AUDIO_E_AC3;
        }
        if (lowerCase.startsWith("ec+3")) {
            return MimeTypes.AUDIO_E_AC3_JOC;
        }
        if (lowerCase.startsWith("ac-4") || lowerCase.startsWith("dac4")) {
            return "audio/ac4";
        }
        if (lowerCase.startsWith("dtsc")) {
            return MimeTypes.AUDIO_DTS;
        }
        if (lowerCase.startsWith("dtse")) {
            return MimeTypes.AUDIO_DTS_EXPRESS;
        }
        if (lowerCase.startsWith("dtsh") || lowerCase.startsWith("dtsl")) {
            return MimeTypes.AUDIO_DTS_HD;
        }
        if (lowerCase.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
        }
        if (lowerCase.startsWith("opus")) {
            return MimeTypes.AUDIO_OPUS;
        }
        if (lowerCase.startsWith("vorbis")) {
            return MimeTypes.AUDIO_VORBIS;
        }
        if (lowerCase.startsWith("flac")) {
            return MimeTypes.AUDIO_FLAC;
        }
        if (lowerCase.startsWith("stpp")) {
            return MimeTypes.APPLICATION_TTML;
        }
        if (lowerCase.startsWith("wvtt")) {
            return MimeTypes.TEXT_VTT;
        }
        if (lowerCase.contains("cea708")) {
            return MimeTypes.APPLICATION_CEA708;
        }
        return (lowerCase.contains("eia608") || lowerCase.contains("cea608")) ? MimeTypes.APPLICATION_CEA608 : m48533a(lowerCase);
    }

    /* JADX INFO: renamed from: c */
    static a m48537c(String str) {
        Matcher matcher = f54948b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String str2 = (String) AbstractC4198b1.m46363a((Object) matcher.group(1));
        String strGroup = matcher.group(2);
        try {
            return new a(Integer.parseInt(str2, 16), strGroup != null ? Integer.parseInt(strGroup) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m48538d(String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    /* JADX INFO: renamed from: e */
    public static int m48539e(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (m48541g(str)) {
            return 1;
        }
        if (m48543i(str)) {
            return 2;
        }
        if (m48542h(str)) {
            return 3;
        }
        if (MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str)) {
            return 5;
        }
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        return m48540f(str);
    }

    /* JADX INFO: renamed from: f */
    private static int m48540f(String str) {
        ArrayList arrayList = f54947a;
        if (arrayList.size() <= 0) {
            return -1;
        }
        AbstractC4241c8.m46799a(arrayList.get(0));
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m48541g(String str) {
        return "audio".equals(m48538d(str));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m48542h(String str) {
        return "text".equals(m48538d(str)) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str);
    }

    /* JADX INFO: renamed from: i */
    public static boolean m48543i(String str) {
        return "video".equals(m48538d(str));
    }

    /* JADX INFO: renamed from: j */
    public static String m48544j(String str) {
        str.hashCode();
        switch (str) {
            case "audio/x-flac":
                return MimeTypes.AUDIO_FLAC;
            case "audio/x-wav":
                return "audio/wav";
            case "audio/mp3":
                return MimeTypes.AUDIO_MPEG;
            default:
                return str;
        }
    }
}
