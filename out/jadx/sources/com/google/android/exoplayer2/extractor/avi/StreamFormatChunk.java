package com.google.android.exoplayer2.extractor.avi;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
final class StreamFormatChunk implements AviChunk {

    /* JADX INFO: renamed from: a */
    public final Format f75419a;

    public StreamFormatChunk(Format format) {
        this.f75419a = format;
    }

    /* JADX INFO: renamed from: a */
    private static String m69451a(int i3) {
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
    private static String m69452b(int i3) {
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
    private static AviChunk m69453c(ParsableByteArray parsableByteArray) {
        parsableByteArray.m73854V(4);
        int iM73872u = parsableByteArray.m73872u();
        int iM73872u2 = parsableByteArray.m73872u();
        parsableByteArray.m73854V(4);
        int iM73872u3 = parsableByteArray.m73872u();
        String strM69451a = m69451a(iM73872u3);
        if (strM69451a != null) {
            Format.Builder builder = new Format.Builder();
            builder.m67641n0(iM73872u).m67620S(iM73872u2).m67634g0(strM69451a);
            return new StreamFormatChunk(builder.m67608G());
        }
        Log.m73742i("StreamFormatChunk", "Ignoring track with unsupported compression " + iM73872u3);
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static AviChunk m69454d(int i3, ParsableByteArray parsableByteArray) {
        if (i3 == 2) {
            return m69453c(parsableByteArray);
        }
        if (i3 == 1) {
            return m69455e(parsableByteArray);
        }
        Log.m73742i("StreamFormatChunk", "Ignoring strf box for unsupported track type: " + Util.m74031h0(i3));
        return null;
    }

    /* JADX INFO: renamed from: e */
    private static AviChunk m69455e(ParsableByteArray parsableByteArray) {
        int iM73877z = parsableByteArray.m73877z();
        String strM69452b = m69452b(iM73877z);
        if (strM69452b == null) {
            Log.m73742i("StreamFormatChunk", "Ignoring track with unsupported format tag " + iM73877z);
            return null;
        }
        int iM73877z2 = parsableByteArray.m73877z();
        int iM73872u = parsableByteArray.m73872u();
        parsableByteArray.m73854V(6);
        int iM74005Y = Util.m74005Y(parsableByteArray.m73846N());
        int iM73877z3 = parsableByteArray.m73877z();
        byte[] bArr = new byte[iM73877z3];
        parsableByteArray.m73864l(bArr, 0, iM73877z3);
        Format.Builder builder = new Format.Builder();
        builder.m67634g0(strM69452b).m67611J(iM73877z2).m67635h0(iM73872u);
        if (MimeTypes.AUDIO_RAW.equals(strM69452b) && iM74005Y != 0) {
            builder.m67628a0(iM74005Y);
        }
        if (MimeTypes.AUDIO_AAC.equals(strM69452b) && iM73877z3 > 0) {
            builder.m67623V(ImmutableList.m80194A(bArr));
        }
        return new StreamFormatChunk(builder.m67608G());
    }

    @Override // com.google.android.exoplayer2.extractor.avi.AviChunk
    public int getType() {
        return 1718776947;
    }
}
