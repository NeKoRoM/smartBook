package androidx.webkit.internal;

import com.applovin.exoplayer2.common.base.Ascii;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.appmetrica.analytics.impl.C24020c9;
import java.net.URLConnection;

/* JADX INFO: loaded from: classes10.dex */
class MimeUtil {
    /* JADX INFO: renamed from: a */
    public static String m41547a(String str) {
        if (str == null) {
            return null;
        }
        String strGuessContentTypeFromName = URLConnection.guessContentTypeFromName(str);
        return strGuessContentTypeFromName != null ? strGuessContentTypeFromName : m41548b(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:7:0x001f  */
    /* JADX INFO: renamed from: b */
    private static String m41548b(String str) {
        byte b3 = 1;
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf == -1) {
            return null;
        }
        String lowerCase = str.substring(iLastIndexOf + 1).toLowerCase();
        lowerCase.hashCode();
        switch (lowerCase.hashCode()) {
            case 3315:
                if (!lowerCase.equals("gz")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case 3401:
                if (!lowerCase.equals("js")) {
                    b3 = -1;
                }
                break;
            case 97669:
                if (!lowerCase.equals("bmp")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case 98819:
                if (!lowerCase.equals("css")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case 102340:
                if (!lowerCase.equals("gif")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case 103649:
                if (!lowerCase.equals("htm")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case 104085:
                if (!lowerCase.equals("ico")) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case 105441:
                if (!lowerCase.equals("jpg")) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case 106458:
                if (!lowerCase.equals("m4a")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case 106479:
                if (!lowerCase.equals("m4v")) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case 108089:
                if (!lowerCase.equals("mht")) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case 108150:
                if (!lowerCase.equals("mjs")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case 108272:
                if (!lowerCase.equals("mp3")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case 108273:
                if (!lowerCase.equals("mp4")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case 108324:
                if (!lowerCase.equals("mpg")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case 109961:
                if (!lowerCase.equals("oga")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case 109967:
                if (!lowerCase.equals("ogg")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case 109973:
                if (!lowerCase.equals("ogm")) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case 109982:
                if (!lowerCase.equals("ogv")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case 110834:
                if (!lowerCase.equals("pdf")) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case 111030:
                if (!lowerCase.equals("pjp")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case 111145:
                if (!lowerCase.equals("png")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case 114276:
                if (!lowerCase.equals("svg")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case 114791:
                if (!lowerCase.equals("tgz")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case 114833:
                if (!lowerCase.equals("tif")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case 117484:
                if (!lowerCase.equals("wav")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case 118660:
                if (!lowerCase.equals("xht")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case 118807:
                if (!lowerCase.equals("xml")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case 120609:
                if (!lowerCase.equals("zip")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52483FS;
                }
                break;
            case 3000872:
                if (!lowerCase.equals("apng")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52484GS;
                }
                break;
            case 3145576:
                if (!lowerCase.equals("flac")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 3213227:
                if (!lowerCase.equals("html")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52492US;
                }
                break;
            case 3259225:
                if (!lowerCase.equals("jfif")) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case 3268712:
                if (!lowerCase.equals("jpeg")) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case 3271912:
                if (!lowerCase.equals("json")) {
                    b3 = -1;
                } else {
                    b3 = 34;
                }
                break;
            case 3358085:
                if (!lowerCase.equals("mpeg")) {
                    b3 = -1;
                } else {
                    b3 = 35;
                }
                break;
            case 3418175:
                if (!lowerCase.equals("opus")) {
                    b3 = -1;
                } else {
                    b3 = 36;
                }
                break;
            case 3529614:
                if (!lowerCase.equals("shtm")) {
                    b3 = -1;
                } else {
                    b3 = 37;
                }
                break;
            case 3542678:
                if (!lowerCase.equals("svgz")) {
                    b3 = -1;
                } else {
                    b3 = 38;
                }
                break;
            case 3559925:
                if (!lowerCase.equals("tiff")) {
                    b3 = -1;
                } else {
                    b3 = 39;
                }
                break;
            case 3642020:
                if (!lowerCase.equals("wasm")) {
                    b3 = -1;
                } else {
                    b3 = 40;
                }
                break;
            case 3645337:
                if (!lowerCase.equals("webm")) {
                    b3 = -1;
                } else {
                    b3 = 41;
                }
                break;
            case 3645340:
                if (!lowerCase.equals("webp")) {
                    b3 = -1;
                } else {
                    b3 = 42;
                }
                break;
            case 3655064:
                if (!lowerCase.equals("woff")) {
                    b3 = -1;
                } else {
                    b3 = 43;
                }
                break;
            case 3678569:
                if (!lowerCase.equals("xhtm")) {
                    b3 = -1;
                } else {
                    b3 = 44;
                }
                break;
            case 96488848:
                if (!lowerCase.equals("ehtml")) {
                    b3 = -1;
                } else {
                    b3 = 45;
                }
                break;
            case 103877016:
                if (!lowerCase.equals("mhtml")) {
                    b3 = -1;
                } else {
                    b3 = 46;
                }
                break;
            case 106703064:
                if (!lowerCase.equals("pjpeg")) {
                    b3 = -1;
                } else {
                    b3 = 47;
                }
                break;
            case 109418142:
                if (!lowerCase.equals("shtml")) {
                    b3 = -1;
                } else {
                    b3 = 48;
                }
                break;
            case 114035747:
                if (!lowerCase.equals("xhtml")) {
                    b3 = -1;
                } else {
                    b3 = 49;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
            case 23:
                return "application/gzip";
            case 1:
            case 11:
                return "application/javascript";
            case 2:
                return "image/bmp";
            case 3:
                return "text/css";
            case 4:
                return "image/gif";
            case 5:
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
            case 37:
            case 45:
            case 48:
                return "text/html";
            case 6:
                return "image/x-icon";
            case 7:
            case 20:
            case 32:
            case 33:
            case 47:
                return "image/jpeg";
            case 8:
                return "audio/x-m4a";
            case 9:
            case 13:
                return MimeTypes.VIDEO_MP4;
            case 10:
            case 46:
                return "multipart/related";
            case 12:
                return MimeTypes.AUDIO_MPEG;
            case 14:
            case C24020c9.f164483J /* 35 */:
                return MimeTypes.VIDEO_MPEG;
            case 15:
            case 16:
            case 36:
                return "audio/ogg";
            case 17:
            case 18:
                return "video/ogg";
            case 19:
                return "application/pdf";
            case 21:
                return "image/png";
            case 22:
            case C24020c9.f164484K /* 38 */:
                return "image/svg+xml";
            case 24:
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                return "image/tiff";
            case 25:
                return "audio/wav";
            case 26:
            case 44:
            case 49:
                return "application/xhtml+xml";
            case 27:
                return "text/xml";
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                return "application/zip";
            case 29:
                return "image/apng";
            case 30:
                return MimeTypes.AUDIO_FLAC;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                return C13832nb.f102270L;
            case 40:
                return "application/wasm";
            case 41:
                return "video/webm";
            case 42:
                return "image/webp";
            case 43:
                return "application/font-woff";
            default:
                return null;
        }
    }
}
