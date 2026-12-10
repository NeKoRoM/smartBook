package com.google.android.gms.internal.ads;

import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;
import okio.Utf8;

/* JADX INFO: loaded from: classes4.dex */
public final class zzadm {
    public static int zza(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }

    public static int zzb(ByteBuffer byteBuffer) {
        int i3;
        if ((byteBuffer.get(5) & 2) == 0) {
            i3 = 0;
        } else {
            byte b3 = byteBuffer.get(26);
            int i4 = 28;
            int i5 = 28;
            for (int i6 = 0; i6 < b3; i6++) {
                i5 += byteBuffer.get(i6 + 27);
            }
            byte b4 = byteBuffer.get(i5 + 26);
            for (int i7 = 0; i7 < b4; i7++) {
                i4 += byteBuffer.get(i5 + 27 + i7);
            }
            i3 = i5 + i4;
        }
        int i8 = byteBuffer.get(i3 + 26) + Ascii.ESC + i3;
        return (int) ((zzg(byteBuffer.get(i8), byteBuffer.limit() - i8 > 1 ? byteBuffer.get(i8 + 1) : (byte) 0) * 48000) / 1000000);
    }

    public static int zzc(ByteBuffer byteBuffer) {
        return (int) ((zzg(byteBuffer.get(0), byteBuffer.limit() > 1 ? byteBuffer.get(1) : (byte) 0) * 48000) / 1000000);
    }

    public static long zzd(byte[] bArr) {
        return zzg(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0);
    }

    public static List zze(byte[] bArr) {
        long jZza = zza(bArr);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(zzi(zzh(jZza)));
        arrayList.add(zzi(zzh(3840L)));
        return arrayList;
    }

    public static boolean zzf(long j3, long j4) {
        return j3 - j4 <= zzh(3840L) / 1000;
    }

    private static long zzg(byte b3, byte b4) {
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

    private static long zzh(long j3) {
        return (j3 * C16907C.NANOS_PER_SECOND) / 48000;
    }

    private static byte[] zzi(long j3) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j3).array();
    }
}
