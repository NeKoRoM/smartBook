package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes9.dex */
public final class xv0 {

    /* JADX INFO: renamed from: a */
    private static final ArrayList<C22785a> f161069a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    private static final Pattern f161070b = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ int f161071c = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xv0$a */
    /* JADX INFO: loaded from: classes2.dex */
    private static final class C22785a {
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xv0$b */
    /* JADX INFO: loaded from: classes2.dex */
    @VisibleForTesting
    static final class C22786b {

        /* JADX INFO: renamed from: a */
        public final int f161072a;

        public C22786b(int i3) {
            this.f161072a = i3;
        }
    }

    @Nullable
    @VisibleForTesting
    /* JADX INFO: renamed from: a */
    static C22786b m142838a(String str) {
        Matcher matcher = f161070b.matcher(str);
        if (!matcher.matches()) {
            return null;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        String strGroup2 = matcher.group(2);
        try {
            Integer.parseInt(strGroup, 16);
            return new C22786b(strGroup2 != null ? Integer.parseInt(strGroup2) : 0);
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public static String m142839a(int i3) {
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
    public static boolean m142840a(@Nullable String str, @Nullable String str2) {
        C22786b c22786bM142838a;
        char c3 = '\n';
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
                if (str2 == null || (c22786bM142838a = m142838a(str2)) == null) {
                    return false;
                }
                int i3 = c22786bM142838a.f161072a;
                if (i3 != 2) {
                    if (i3 == 5) {
                        c3 = 11;
                    } else if (i3 == 29) {
                        c3 = '\f';
                    } else if (i3 == 42) {
                        c3 = 16;
                    } else if (i3 != 22) {
                        c3 = i3 != 23 ? (char) 0 : (char) 15;
                    } else {
                        c3 = Ascii.MIN;
                    }
                }
                return (c3 == 0 || c3 == 16) ? false : true;
            default:
                return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m142841b(String str, @Nullable String str2) {
        C22786b c22786bM142838a;
        str.hashCode();
        switch (str) {
            case "audio/eac3-joc":
                return 18;
            case "audio/vnd.dts":
                return 7;
            case "audio/mp4a-latm":
                if (str2 == null || (c22786bM142838a = m142838a(str2)) == null) {
                    return 0;
                }
                int i3 = c22786bM142838a.f161072a;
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

    @Nullable
    /* JADX INFO: renamed from: b */
    private static String m142842b(@Nullable String str) {
        int iIndexOf;
        if (str == null || (iIndexOf = str.indexOf(47)) == -1) {
            return null;
        }
        return str.substring(0, iIndexOf);
    }

    /* JADX INFO: renamed from: c */
    public static int m142843c(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if ("audio".equals(m142842b(str))) {
            return 1;
        }
        if ("video".equals(m142842b(str))) {
            return 2;
        }
        if (m142845e(str)) {
            return 3;
        }
        if ("image".equals(m142842b(str))) {
            return 4;
        }
        if (MimeTypes.APPLICATION_ID3.equals(str) || MimeTypes.APPLICATION_EMSG.equals(str) || MimeTypes.APPLICATION_SCTE35.equals(str)) {
            return 5;
        }
        if (MimeTypes.APPLICATION_CAMERA_MOTION.equals(str)) {
            return 6;
        }
        int size = f161069a.size();
        for (int i3 = 0; i3 < size; i3++) {
            f161069a.get(i3).getClass();
            if (str.equals(null)) {
                return 0;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m142844d(@Nullable String str) {
        return "audio".equals(m142842b(str));
    }

    /* JADX INFO: renamed from: e */
    public static boolean m142845e(@Nullable String str) {
        return "text".equals(m142842b(str)) || MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str) || MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_SUBRIP.equals(str) || MimeTypes.APPLICATION_TTML.equals(str) || MimeTypes.APPLICATION_TX3G.equals(str) || MimeTypes.APPLICATION_MP4VTT.equals(str) || MimeTypes.APPLICATION_RAWCC.equals(str) || MimeTypes.APPLICATION_VOBSUB.equals(str) || MimeTypes.APPLICATION_PGS.equals(str) || MimeTypes.APPLICATION_DVBSUBS.equals(str);
    }

    /* JADX INFO: renamed from: f */
    public static boolean m142846f(@Nullable String str) {
        return "video".equals(m142842b(str));
    }
}
