package com.applovin.impl;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.p8 */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC4824p8 {
    /* JADX INFO: renamed from: a */
    public static int m50643a(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        return (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) ? 14 : -1;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX INFO: renamed from: a */
    public static int m50644a(String str) {
        byte b3;
        if (str == null) {
            return -1;
        }
        String strM48544j = AbstractC4435hf.m48544j(str);
        strM48544j.hashCode();
        switch (strM48544j.hashCode()) {
            case -2123537834:
                if (!strM48544j.equals(MimeTypes.AUDIO_E_AC3_JOC)) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -1662384011:
                if (!strM48544j.equals("video/mp2p")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -1662384007:
                if (!strM48544j.equals("video/mp2t")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -1662095187:
                if (!strM48544j.equals("video/webm")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -1606874997:
                if (!strM48544j.equals(MimeTypes.AUDIO_AMR_WB)) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -1487394660:
                if (!strM48544j.equals("image/jpeg")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -1248337486:
                if (!strM48544j.equals(MimeTypes.APPLICATION_MP4)) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1004728940:
                if (!strM48544j.equals(MimeTypes.TEXT_VTT)) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -387023398:
                if (!strM48544j.equals("audio/x-matroska")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -43467528:
                if (!strM48544j.equals(MimeTypes.APPLICATION_WEBM)) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 13915911:
                if (!strM48544j.equals("video/x-flv")) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case 187078296:
                if (!strM48544j.equals(MimeTypes.AUDIO_AC3)) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 187078297:
                if (!strM48544j.equals("audio/ac4")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 187078669:
                if (!strM48544j.equals("audio/amr")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 187090232:
                if (!strM48544j.equals(MimeTypes.AUDIO_MP4)) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 187091926:
                if (!strM48544j.equals("audio/ogg")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 187099443:
                if (!strM48544j.equals("audio/wav")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 1331848029:
                if (!strM48544j.equals(MimeTypes.VIDEO_MP4)) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 1503095341:
                if (!strM48544j.equals(MimeTypes.AUDIO_AMR_NB)) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 1504578661:
                if (!strM48544j.equals(MimeTypes.AUDIO_E_AC3)) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 1504619009:
                if (!strM48544j.equals(MimeTypes.AUDIO_FLAC)) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case 1504831518:
                if (!strM48544j.equals(MimeTypes.AUDIO_MPEG)) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 1505118770:
                if (!strM48544j.equals(MimeTypes.AUDIO_WEBM)) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case 2039520277:
                if (!strM48544j.equals("video/x-matroska")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 11:
            case 19:
                return 0;
            case 1:
                return 10;
            case 2:
                return 11;
            case 3:
            case 8:
            case 9:
            case 22:
            case 23:
                return 6;
            case 4:
            case 13:
            case 18:
                return 3;
            case 5:
                return 14;
            case 6:
            case 14:
            case 17:
                return 8;
            case 7:
                return 13;
            case 10:
                return 5;
            case 12:
                return 1;
            case 15:
                return 9;
            case 16:
                return 12;
            case 20:
                return 4;
            case 21:
                return 7;
            default:
                return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m50645a(Map map) {
        List list = (List) map.get("Content-Type");
        return m50644a((list == null || list.isEmpty()) ? null : (String) list.get(0));
    }
}
