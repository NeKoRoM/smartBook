package androidx.media3.extractor.avi;

import androidx.media3.common.Format;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableByteArray;
import androidx.media3.common.util.Util;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes12.dex */
final class StreamFormatChunk implements AviChunk {

    /* JADX INFO: renamed from: a */
    public final Format f44197a;

    public StreamFormatChunk(Format format) {
        this.f44197a = format;
    }

    /* JADX INFO: renamed from: a */
    private static String m37400a(int i3) {
        switch (i3) {
            case 808802372:
            case 877677894:
            case 1145656883:
            case 1145656920:
            case 1482049860:
            case 1684633208:
            case 2021026148:
                return MimeTypes.VIDEO_MP4V;
            case 826496577:
            case 828601953:
            case 875967048:
                return "video/avc";
            case 842289229:
                return "video/mp42";
            case 859066445:
                return "video/mp43";
            case 1196444237:
            case 1735420525:
                return "video/mjpeg";
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m37401b(int i3) {
        if (i3 == 1) {
            return MimeTypes.AUDIO_RAW;
        }
        if (i3 == 85) {
            return MimeTypes.AUDIO_MPEG;
        }
        if (i3 == 255) {
            return MimeTypes.AUDIO_AAC;
        }
        if (i3 == 8192) {
            return MimeTypes.AUDIO_AC3;
        }
        if (i3 != 8193) {
            return null;
        }
        return MimeTypes.AUDIO_DTS;
    }

    /* JADX INFO: renamed from: c */
    private static AviChunk m37402c(ParsableByteArray parsableByteArray) {
        parsableByteArray.m32853V(4);
        int iM32871u = parsableByteArray.m32871u();
        int iM32871u2 = parsableByteArray.m32871u();
        parsableByteArray.m32853V(4);
        int iM32871u3 = parsableByteArray.m32871u();
        String strM37400a = m37400a(iM32871u3);
        if (strM37400a != null) {
            Format.Builder builder = new Format.Builder();
            builder.m31916p0(iM32871u).m31895U(iM32871u2).m31909i0(strM37400a);
            return new StreamFormatChunk(builder.m31882H());
        }
        Log.m32767i("StreamFormatChunk", "Ignoring track with unsupported compression " + iM32871u3);
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static AviChunk m37403d(int i3, ParsableByteArray parsableByteArray) {
        if (i3 == 2) {
            return m37402c(parsableByteArray);
        }
        if (i3 == 1) {
            return m37404e(parsableByteArray);
        }
        Log.m32767i("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + Util.m33012m0(i3));
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static AviChunk m37404e(ParsableByteArray parsableByteArray) {
        int iM32876z = parsableByteArray.m32876z();
        String strM37401b = m37401b(iM32876z);
        if (strM37401b == null) {
            Log.m32767i("StreamFormatChunk", "Ignoring track with unsupported format tag " + iM32876z);
            return null;
        }
        int iM32876z2 = parsableByteArray.m32876z();
        int iM32871u = parsableByteArray.m32871u();
        parsableByteArray.m32853V(6);
        int iM32985d0 = Util.m32985d0(parsableByteArray.m32845N());
        int iM32876z3 = parsableByteArray.m32876z();
        byte[] bArr = new byte[iM32876z3];
        parsableByteArray.m32863l(bArr, 0, iM32876z3);
        Format.Builder builder = new Format.Builder();
        builder.m31909i0(strM37401b).m31885K(iM32876z2).m31910j0(iM32871u);
        if (MimeTypes.AUDIO_RAW.equals(strM37401b) && iM32985d0 != 0) {
            builder.m31903c0(iM32985d0);
        }
        if (MimeTypes.AUDIO_AAC.equals(strM37401b) && iM32876z3 > 0) {
            builder.m31898X(ImmutableList.m80194A(bArr));
        }
        return new StreamFormatChunk(builder.m31882H());
    }

    @Override // androidx.media3.extractor.avi.AviChunk
    public int getType() {
        return 1718776947;
    }
}
