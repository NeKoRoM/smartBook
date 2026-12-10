package androidx.media3.extractor;

import androidx.media3.common.util.UnstableApi;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: classes6.dex */
@UnstableApi
public class OpusUtil {
    /* JADX INFO: renamed from: a */
    public static List m37311a(byte[] bArr) {
        long jM37321k = m37321k(m37316f(bArr));
        long jM37321k2 = m37321k(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m37312b(jM37321k));
        arrayList.add(m37312b(jM37321k2));
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m37312b(long j3) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j3).array();
    }

    /* JADX INFO: renamed from: c */
    public static int m37313c(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* JADX INFO: renamed from: d */
    private static long m37314d(byte b3, byte b4) {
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
    public static long m37315e(byte[] bArr) {
        return m37314d(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0);
    }

    /* JADX INFO: renamed from: f */
    public static int m37316f(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m37317g(long j3, long j4) {
        return j3 - j4 <= m37321k(3840L) / 1000;
    }

    /* JADX INFO: renamed from: h */
    public static int m37318h(ByteBuffer byteBuffer) {
        int iM37319i = m37319i(byteBuffer);
        int i3 = byteBuffer.get(iM37319i + 26) + Ascii.ESC + iM37319i;
        return (int) ((m37314d(byteBuffer.get(i3), byteBuffer.limit() - i3 > 1 ? byteBuffer.get(i3 + 1) : (byte) 0) * 48000) / 1000000);
    }

    /* JADX INFO: renamed from: i */
    public static int m37319i(ByteBuffer byteBuffer) {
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

    /* JADX INFO: renamed from: j */
    public static int m37320j(ByteBuffer byteBuffer) {
        return (int) ((m37314d(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    /* JADX INFO: renamed from: k */
    private static long m37321k(long j3) {
        return (j3 * C16907C.NANOS_PER_SECOND) / 48000;
    }
}
