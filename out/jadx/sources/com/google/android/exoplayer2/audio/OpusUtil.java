package com.google.android.exoplayer2.audio;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: classes9.dex */
@Deprecated
public class OpusUtil {
    /* JADX INFO: renamed from: a */
    public static List m68951a(byte[] bArr) {
        long jM68960j = m68960j(m68956f(bArr));
        long jM68960j2 = m68960j(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m68952b(jM68960j));
        arrayList.add(m68952b(jM68960j2));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m68952b(long j3) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j3).array();
    }

    /* JADX INFO: renamed from: c */
    public static int m68953c(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* JADX INFO: renamed from: d */
    private static long m68954d(byte b3, byte b4) {
        int i3;
        int i4;
        int i5 = b3 & 255;
        int i6 = b3 & 3;
        if (i6 != 0) {
            i3 = 2;
            if (i6 != 1 && i6 != 2) {
                i3 = b4 & Utf8.REPLACEMENT_BYTE;
            }
        } else {
            i3 = 1;
        }
        int i7 = i5 >> 3;
        int i8 = i7 & 3;
        if (i7 >= 16) {
            i4 = 2500 << i8;
        } else if (i7 >= 12) {
            i4 = 10000 << (i7 & 1);
        } else {
            i4 = i8 == 3 ? MBridgeCommon.DEFAULT_LOAD_TIMEOUT : 10000 << i8;
        }
        return ((long) i3) * ((long) i4);
    }

    /* JADX INFO: renamed from: e */
    public static long m68955e(byte[] bArr) {
        return m68954d(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0);
    }

    /* JADX INFO: renamed from: f */
    private static int m68956f(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    /* JADX INFO: renamed from: g */
    public static int m68957g(ByteBuffer byteBuffer) {
        int iM68958h = m68958h(byteBuffer);
        int i3 = byteBuffer.get(iM68958h + 26) + Ascii.ESC + iM68958h;
        return (int) ((m68954d(byteBuffer.get(i3), byteBuffer.limit() - i3 > 1 ? byteBuffer.get(i3 + 1) : (byte) 0) * 48000) / 1000000);
    }

    /* JADX INFO: renamed from: h */
    public static int m68958h(ByteBuffer byteBuffer) {
        if ((byteBuffer.get(5) & 2) == 0) {
            return 0;
        }
        byte b3 = byteBuffer.get(26);
        int i3 = 28;
        int i4 = 28;
        for (int i5 = 0; i5 < b3; i5++) {
            i4 += byteBuffer.get(i5 + 27);
        }
        byte b4 = byteBuffer.get(i4 + 26);
        for (int i6 = 0; i6 < b4; i6++) {
            i3 += byteBuffer.get(i4 + 27 + i6);
        }
        return i4 + i3;
    }

    /* JADX INFO: renamed from: i */
    public static int m68959i(ByteBuffer byteBuffer) {
        return (int) ((m68954d(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    /* JADX INFO: renamed from: j */
    private static long m68960j(long j3) {
        return (j3 * C16907C.NANOS_PER_SECOND) / 48000;
    }
}
