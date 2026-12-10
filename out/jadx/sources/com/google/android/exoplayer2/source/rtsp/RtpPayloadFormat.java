package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.gms.drive.DriveFile;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableMap;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class RtpPayloadFormat {

    /* JADX INFO: renamed from: a */
    public final int f78313a;

    /* JADX INFO: renamed from: b */
    public final int f78314b;

    /* JADX INFO: renamed from: c */
    public final Format f78315c;

    /* JADX INFO: renamed from: d */
    public final ImmutableMap f78316d;

    /* JADX INFO: renamed from: e */
    public final String f78317e;

    public RtpPayloadFormat(Format format, int i3, int i4, Map map, String str) {
        this.f78313a = i3;
        this.f78314b = i4;
        this.f78315c = format;
        this.f78316d = ImmutableMap.m80233c(map);
        this.f78317e = str;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static String m71867a(String str) {
        String strM79171g = Ascii.m79171g(str);
        strM79171g.hashCode();
        byte b3 = -1;
        switch (strM79171g.hashCode()) {
            case -1922091719:
                if (strM79171g.equals("MPEG4-GENERIC")) {
                    b3 = 0;
                }
                break;
            case 2412:
                if (strM79171g.equals("L8")) {
                    b3 = 1;
                }
                break;
            case 64593:
                if (strM79171g.equals("AC3")) {
                    b3 = 2;
                }
                break;
            case 64934:
                if (strM79171g.equals("AMR")) {
                    b3 = 3;
                }
                break;
            case 74609:
                if (strM79171g.equals("L16")) {
                    b3 = 4;
                }
                break;
            case 85182:
                if (strM79171g.equals("VP8")) {
                    b3 = 5;
                }
                break;
            case 85183:
                if (strM79171g.equals("VP9")) {
                    b3 = 6;
                }
                break;
            case 2194728:
                if (strM79171g.equals("H264")) {
                    b3 = 7;
                }
                break;
            case 2194729:
                if (strM79171g.equals("H265")) {
                    b3 = 8;
                }
                break;
            case 2433087:
                if (strM79171g.equals("OPUS")) {
                    b3 = 9;
                }
                break;
            case 2450119:
                if (strM79171g.equals("PCMA")) {
                    b3 = 10;
                }
                break;
            case 2450139:
                if (strM79171g.equals("PCMU")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52493VT;
                }
                break;
            case 1061166827:
                if (strM79171g.equals("MP4A-LATM")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52482FF;
                }
                break;
            case 1934494802:
                if (strM79171g.equals("AMR-WB")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52480CR;
                }
                break;
            case 1959269366:
                if (strM79171g.equals("MP4V-ES")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52490SO;
                }
                break;
            case 2137188397:
                if (strM79171g.equals("H263-1998")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52489SI;
                }
                break;
            case 2137209252:
                if (strM79171g.equals("H263-2000")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.DLE;
                }
                break;
        }
        switch (b3) {
            case 0:
            case 12:
                return MimeTypes.AUDIO_AAC;
            case 1:
            case 4:
                return MimeTypes.AUDIO_RAW;
            case 2:
                return MimeTypes.AUDIO_AC3;
            case 3:
                return MimeTypes.AUDIO_AMR_NB;
            case 5:
                return MimeTypes.VIDEO_VP8;
            case 6:
                return MimeTypes.VIDEO_VP9;
            case 7:
                return "video/avc";
            case 8:
                return "video/hevc";
            case 9:
                return MimeTypes.AUDIO_OPUS;
            case 10:
                return MimeTypes.AUDIO_ALAW;
            case 11:
                return MimeTypes.AUDIO_MLAW;
            case 13:
                return MimeTypes.AUDIO_AMR_WB;
            case 14:
                return MimeTypes.VIDEO_MP4V;
            case 15:
            case 16:
                return MimeTypes.VIDEO_H263;
            default:
                throw new IllegalArgumentException(str);
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m71868b(String str) {
        Assertions.m73582a(str.equals("L8") || str.equals("L16"));
        if (str.equals("L8")) {
            return 3;
        }
        return DriveFile.MODE_READ_ONLY;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: c */
    static boolean m71869c(MediaDescription mediaDescription) {
        String strM79171g = Ascii.m79171g(mediaDescription.f78242j.f78253b);
        strM79171g.hashCode();
        byte b3 = -1;
        switch (strM79171g.hashCode()) {
            case -1922091719:
                if (strM79171g.equals("MPEG4-GENERIC")) {
                    b3 = 0;
                }
                break;
            case 2412:
                if (strM79171g.equals("L8")) {
                    b3 = 1;
                }
                break;
            case 64593:
                if (strM79171g.equals("AC3")) {
                    b3 = 2;
                }
                break;
            case 64934:
                if (strM79171g.equals("AMR")) {
                    b3 = 3;
                }
                break;
            case 74609:
                if (strM79171g.equals("L16")) {
                    b3 = 4;
                }
                break;
            case 85182:
                if (strM79171g.equals("VP8")) {
                    b3 = 5;
                }
                break;
            case 85183:
                if (strM79171g.equals("VP9")) {
                    b3 = 6;
                }
                break;
            case 2194728:
                if (strM79171g.equals("H264")) {
                    b3 = 7;
                }
                break;
            case 2194729:
                if (strM79171g.equals("H265")) {
                    b3 = 8;
                }
                break;
            case 2433087:
                if (strM79171g.equals("OPUS")) {
                    b3 = 9;
                }
                break;
            case 2450119:
                if (strM79171g.equals("PCMA")) {
                    b3 = 10;
                }
                break;
            case 2450139:
                if (strM79171g.equals("PCMU")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52493VT;
                }
                break;
            case 1061166827:
                if (strM79171g.equals("MP4A-LATM")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52482FF;
                }
                break;
            case 1934494802:
                if (strM79171g.equals("AMR-WB")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52480CR;
                }
                break;
            case 1959269366:
                if (strM79171g.equals("MP4V-ES")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52490SO;
                }
                break;
            case 2137188397:
                if (strM79171g.equals("H263-1998")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.f52489SI;
                }
                break;
            case 2137209252:
                if (strM79171g.equals("H263-2000")) {
                    b3 = com.applovin.exoplayer2.common.base.Ascii.DLE;
                }
                break;
        }
        switch (b3) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                return true;
            default:
                return false;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || RtpPayloadFormat.class != obj.getClass()) {
            return false;
        }
        RtpPayloadFormat rtpPayloadFormat = (RtpPayloadFormat) obj;
        return this.f78313a == rtpPayloadFormat.f78313a && this.f78314b == rtpPayloadFormat.f78314b && this.f78315c.equals(rtpPayloadFormat.f78315c) && this.f78316d.equals(rtpPayloadFormat.f78316d) && this.f78317e.equals(rtpPayloadFormat.f78317e);
    }

    public int hashCode() {
        return ((((((((217 + this.f78313a) * 31) + this.f78314b) * 31) + this.f78315c.hashCode()) * 31) + this.f78316d.hashCode()) * 31) + this.f78317e.hashCode();
    }
}
