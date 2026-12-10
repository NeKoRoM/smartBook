package com.pgl.ssdk;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import okhttp3.internal.http2.Settings;

/* JADX INFO: renamed from: com.pgl.ssdk.m */
/* JADX INFO: loaded from: classes9.dex */
public abstract class AbstractC18331m {
    /* JADX INFO: renamed from: a */
    public static C18330l<ByteBuffer, Long> m119289a(InterfaceC18332n interfaceC18332n) throws IOException {
        C18329k c18329k = (C18329k) interfaceC18332n;
        if (c18329k.m119284a() < 22) {
            return null;
        }
        C18330l<ByteBuffer, Long> c18330lM119290a = m119290a(c18329k, 0);
        return c18330lM119290a != null ? c18330lM119290a : m119290a(c18329k, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
    }

    /* JADX INFO: renamed from: a */
    private static C18330l<ByteBuffer, Long> m119290a(InterfaceC18332n interfaceC18332n, int i3) throws IOException {
        int i4;
        if (i3 < 0 || i3 > 65535) {
            throw new IllegalArgumentException("maxCommentSize: ".concat(String.valueOf(i3)));
        }
        C18329k c18329k = (C18329k) interfaceC18332n;
        long jM119284a = c18329k.m119284a();
        if (jM119284a < 22) {
            return null;
        }
        int iMin = ((int) Math.min(i3, jM119284a - 22)) + 22;
        long j3 = jM119284a - ((long) iMin);
        ByteBuffer byteBufferM119286a = c18329k.m119286a(j3, iMin);
        byteBufferM119286a.order(ByteOrder.LITTLE_ENDIAN);
        m119291a(byteBufferM119286a);
        int iCapacity = byteBufferM119286a.capacity();
        if (iCapacity < 22) {
            i4 = -1;
            break;
        }
        int i5 = iCapacity - 22;
        int iMin2 = Math.min(i5, Settings.DEFAULT_INITIAL_WINDOW_SIZE);
        int i6 = 0;
        while (true) {
            if (i6 > iMin2) {
                i4 = -1;
                break;
            }
            i4 = i5 - i6;
            if (byteBufferM119286a.getInt(i4) == 101010256 && (byteBufferM119286a.getShort(i4 + 20) & 65535) == i6) {
                break;
            }
            i6++;
        }
        if (i4 == -1) {
            return null;
        }
        byteBufferM119286a.position(i4);
        ByteBuffer byteBufferSlice = byteBufferM119286a.slice();
        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
        return new C18330l<>(byteBufferSlice, Long.valueOf(j3 + ((long) i4)));
    }

    /* JADX INFO: renamed from: a */
    static void m119291a(ByteBuffer byteBuffer) {
        if (byteBuffer.order() != ByteOrder.LITTLE_ENDIAN) {
            throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
        }
    }

    /* JADX INFO: renamed from: b */
    public static long m119292b(ByteBuffer byteBuffer) {
        m119291a(byteBuffer);
        return ((long) byteBuffer.getInt(byteBuffer.position() + 16)) & 4294967295L;
    }

    /* JADX INFO: renamed from: c */
    public static long m119293c(ByteBuffer byteBuffer) {
        m119291a(byteBuffer);
        return ((long) byteBuffer.getInt(byteBuffer.position() + 12)) & 4294967295L;
    }

    /* JADX INFO: renamed from: d */
    public static int m119294d(ByteBuffer byteBuffer) {
        m119291a(byteBuffer);
        return byteBuffer.getShort(byteBuffer.position() + 10) & 65535;
    }
}
