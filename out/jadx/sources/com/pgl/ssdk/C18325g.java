package com.pgl.ssdk;

import java.io.IOException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: com.pgl.ssdk.g */
/* JADX INFO: loaded from: classes12.dex */
public class C18325g {
    static {
        "0123456789abcdef".toCharArray();
    }

    /* JADX INFO: renamed from: a */
    public static C18326h m119277a(InterfaceC18332n interfaceC18332n, C18334p c18334p, int i3) throws C18327i, IOException {
        try {
            C18322d c18322dM119251a = AbstractC18315c.m119251a(interfaceC18332n, c18334p);
            long jM119274b = c18322dM119251a.m119274b();
            C18329k c18329k = (C18329k) c18322dM119251a.m119273a();
            ByteBuffer byteBufferM119286a = c18329k.m119286a(0L, (int) c18329k.m119284a());
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            byteBufferM119286a.order(byteOrder);
            if (byteBufferM119286a.order() != byteOrder) {
                throw new IllegalArgumentException("ByteBuffer byte order must be little endian");
            }
            int iCapacity = byteBufferM119286a.capacity() - 24;
            if (iCapacity < 8) {
                throw new IllegalArgumentException("end < start: " + iCapacity + " < 8");
            }
            int iCapacity2 = byteBufferM119286a.capacity();
            if (iCapacity > byteBufferM119286a.capacity()) {
                throw new IllegalArgumentException("end > capacity: " + iCapacity + " > " + iCapacity2);
            }
            int iLimit = byteBufferM119286a.limit();
            int iPosition = byteBufferM119286a.position();
            int i4 = 0;
            try {
                byteBufferM119286a.position(0);
                byteBufferM119286a.limit(iCapacity);
                byteBufferM119286a.position(8);
                ByteBuffer byteBufferSlice = byteBufferM119286a.slice();
                byteBufferSlice.order(byteBufferM119286a.order());
                byteBufferM119286a.position(0);
                byteBufferM119286a.limit(iLimit);
                byteBufferM119286a.position(iPosition);
                while (byteBufferSlice.hasRemaining()) {
                    i4++;
                    if (byteBufferSlice.remaining() < 8) {
                        throw new C18327i("Insufficient data to read size of APK Signing Block entry #".concat(String.valueOf(i4)));
                    }
                    long j3 = byteBufferSlice.getLong();
                    if (j3 < 4 || j3 > 2147483647L) {
                        throw new C18327i("APK Signing Block entry #" + i4 + " size out of range: " + j3);
                    }
                    int i5 = (int) j3;
                    int iPosition2 = byteBufferSlice.position() + i5;
                    if (i5 > byteBufferSlice.remaining()) {
                        throw new C18327i("APK Signing Block entry #" + i4 + " size out of range: " + i5 + ", available: " + byteBufferSlice.remaining());
                    }
                    if (byteBufferSlice.getInt() == i3) {
                        return new C18326h(m119279a(byteBufferSlice, i5 - 4), jM119274b, c18334p.m119295a(), c18334p.m119299e(), c18334p.m119298d());
                    }
                    byteBufferSlice.position(iPosition2);
                }
                throw new C18327i("No APK Signature Scheme block in APK Signing Block with ID: ".concat(String.valueOf(i3)));
            } catch (Throwable th) {
                byteBufferM119286a.position(0);
                byteBufferM119286a.limit(iLimit);
                byteBufferM119286a.position(iPosition);
                throw th;
            }
        } catch (C18313b e3) {
            throw new C18327i(e3.getMessage(), e3);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ByteBuffer m119278a(ByteBuffer byteBuffer) throws C18311a {
        if (byteBuffer.remaining() < 4) {
            throw new C18311a("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
        }
        int i3 = byteBuffer.getInt();
        if (i3 < 0) {
            throw new IllegalArgumentException("Negative length");
        }
        if (i3 <= byteBuffer.remaining()) {
            return m119279a(byteBuffer, i3);
        }
        throw new C18311a("Length-prefixed field longer than remaining buffer. Field length: " + i3 + ", remaining: " + byteBuffer.remaining());
    }

    /* JADX INFO: renamed from: a */
    private static ByteBuffer m119279a(ByteBuffer byteBuffer, int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException("size: ".concat(String.valueOf(i3)));
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i4 = i3 + iPosition;
        if (i4 < iPosition || i4 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i4);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i4);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m119280b(ByteBuffer byteBuffer) throws C18311a {
        int i3 = byteBuffer.getInt();
        if (i3 < 0) {
            throw new C18311a("Negative length");
        }
        if (i3 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i3];
            byteBuffer.get(bArr);
            return bArr;
        }
        throw new C18311a("Underflow while reading length-prefixed value. Length: " + i3 + ", available: " + byteBuffer.remaining());
    }
}
