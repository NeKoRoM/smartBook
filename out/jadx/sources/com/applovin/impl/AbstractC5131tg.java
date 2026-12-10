package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.applovin.impl.tg */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC5131tg {
    /* JADX INFO: renamed from: a */
    public static List m52648a(byte[] bArr) {
        long jM52651b = m52651b(m52652c(bArr));
        long jM52651b2 = m52651b(3840L);
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(bArr);
        arrayList.add(m52649a(jM52651b));
        arrayList.add(m52649a(jM52651b2));
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m52649a(long j3) {
        return ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(j3).array();
    }

    /* JADX INFO: renamed from: b */
    public static int m52650b(byte[] bArr) {
        return bArr[9] & 255;
    }

    /* JADX INFO: renamed from: b */
    private static long m52651b(long j3) {
        return (j3 * C16907C.NANOS_PER_SECOND) / 48000;
    }

    /* JADX INFO: renamed from: c */
    private static int m52652c(byte[] bArr) {
        return (bArr[10] & 255) | ((bArr[11] & 255) << 8);
    }
}
