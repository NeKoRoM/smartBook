package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.lang.ref.SoftReference;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes9.dex */
final class ByteBufferWriter {

    /* JADX INFO: renamed from: a */
    private static final ThreadLocal f93693a = new ThreadLocal();

    /* JADX INFO: renamed from: b */
    private static final Class f93694b;

    /* JADX INFO: renamed from: c */
    private static final long f93695c;

    static {
        Class clsM88214e = m88214e("java.io.FileOutputStream");
        f93694b = clsM88214e;
        f93695c = m88211b(clsM88214e);
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m88210a() {
        SoftReference softReference = (SoftReference) f93693a.get();
        if (softReference == null) {
            return null;
        }
        return (byte[]) softReference.get();
    }

    /* JADX INFO: renamed from: b */
    private static long m88211b(Class cls) {
        if (cls == null) {
            return -1L;
        }
        try {
            if (UnsafeUtil.m88728J()) {
                return UnsafeUtil.m88731M(cls.getDeclaredField("channel"));
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m88212c(int i3) {
        int iMax = Math.max(i3, 1024);
        byte[] bArrM88210a = m88210a();
        if (bArrM88210a == null || m88213d(iMax, bArrM88210a.length)) {
            bArrM88210a = new byte[iMax];
            if (iMax <= 16384) {
                m88215f(bArrM88210a);
            }
        }
        return bArrM88210a;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m88213d(int i3, int i4) {
        return i4 < i3 && ((float) i4) < ((float) i3) * 0.5f;
    }

    /* JADX INFO: renamed from: e */
    private static Class m88214e(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m88215f(byte[] bArr) {
        f93693a.set(new SoftReference(bArr));
    }

    /* JADX INFO: renamed from: g */
    static void m88216g(ByteBuffer byteBuffer, OutputStream outputStream) {
        int iPosition = byteBuffer.position();
        try {
            if (byteBuffer.hasArray()) {
                outputStream.write(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining());
            } else if (!m88217h(byteBuffer, outputStream)) {
                byte[] bArrM88212c = m88212c(byteBuffer.remaining());
                while (byteBuffer.hasRemaining()) {
                    int iMin = Math.min(byteBuffer.remaining(), bArrM88212c.length);
                    byteBuffer.get(bArrM88212c, 0, iMin);
                    outputStream.write(bArrM88212c, 0, iMin);
                }
            }
        } finally {
            Java8Compatibility.m88423d(byteBuffer, iPosition);
        }
    }

    /* JADX INFO: renamed from: h */
    private static boolean m88217h(ByteBuffer byteBuffer, OutputStream outputStream) throws IOException {
        WritableByteChannel writableByteChannel;
        long j3 = f93695c;
        if (j3 < 0 || !f93694b.isInstance(outputStream)) {
            return false;
        }
        try {
            writableByteChannel = (WritableByteChannel) UnsafeUtil.m88726H(outputStream, j3);
        } catch (ClassCastException unused) {
            writableByteChannel = null;
        }
        if (writableByteChannel == null) {
            return false;
        }
        writableByteChannel.write(byteBuffer);
        return true;
    }
}
