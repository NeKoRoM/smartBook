package com.pgl.ssdk;

import java.io.Closeable;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.ZipFile;

/* JADX INFO: renamed from: com.pgl.ssdk.c */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC18315c {

    /* JADX INFO: renamed from: com.pgl.ssdk.c$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static class a extends C18334p {
        public a(long j3, long j4, int i3, long j5, ByteBuffer byteBuffer) {
            super(j3, j4, i3, j5, byteBuffer);
        }
    }

    /* JADX INFO: renamed from: a */
    public static a m119250a(InterfaceC18332n interfaceC18332n) throws C18333o, IOException {
        C18330l<ByteBuffer, Long> c18330lM119289a = AbstractC18331m.m119289a(interfaceC18332n);
        if (c18330lM119289a == null) {
            throw new C18333o("ZIP End of Central Directory record not found");
        }
        ByteBuffer byteBufferM119287a = c18330lM119289a.m119287a();
        long jLongValue = c18330lM119289a.m119288b().longValue();
        byteBufferM119287a.order(ByteOrder.LITTLE_ENDIAN);
        long jM119292b = AbstractC18331m.m119292b(byteBufferM119287a);
        if (jM119292b > jLongValue) {
            throw new C18333o("ZIP Central Directory start offset out of range: " + jM119292b + ". ZIP End of Central Directory offset: " + jLongValue);
        }
        long jM119293c = AbstractC18331m.m119293c(byteBufferM119287a);
        long j3 = jM119292b + jM119293c;
        if (j3 <= jLongValue) {
            C18334p c18334p = new C18334p(jM119292b, jM119293c, AbstractC18331m.m119294d(byteBufferM119287a), jLongValue, byteBufferM119287a);
            return new a(c18334p.m119295a(), c18334p.m119297c(), c18334p.m119296b(), c18334p.m119299e(), c18334p.m119298d());
        }
        throw new C18333o("ZIP Central Directory overlaps with End of Central Directory. CD end: " + j3 + ", EoCD start: " + jLongValue);
    }

    /* JADX INFO: renamed from: a */
    public static C18322d m119251a(InterfaceC18332n interfaceC18332n, C18334p c18334p) throws C18313b, IOException {
        long jM119295a = c18334p.m119295a();
        long jM119297c = c18334p.m119297c() + jM119295a;
        long jM119299e = c18334p.m119299e();
        if (jM119297c != jM119299e) {
            throw new C18313b("ZIP Central Directory is not immediately followed by End of Central Directory. CD end: " + jM119297c + ", EoCD start: " + jM119299e);
        }
        if (jM119295a < 32) {
            throw new C18313b("APK too small for APK Signing Block. ZIP Central Directory offset: ".concat(String.valueOf(jM119295a)));
        }
        C18329k c18329k = (C18329k) interfaceC18332n;
        ByteBuffer byteBufferM119286a = c18329k.m119286a(jM119295a - 24, 24);
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferM119286a.order(byteOrder);
        if (byteBufferM119286a.getLong(8) != 2334950737559900225L || byteBufferM119286a.getLong(16) != 3617552046287187010L) {
            throw new C18313b("No APK Signing Block before ZIP Central Directory");
        }
        long j3 = byteBufferM119286a.getLong(0);
        if (j3 < byteBufferM119286a.capacity() || j3 > 2147483639) {
            throw new C18313b("APK Signing Block size out of range: ".concat(String.valueOf(j3)));
        }
        long j4 = (int) (8 + j3);
        long j5 = jM119295a - j4;
        if (j5 < 0) {
            throw new C18313b("APK Signing Block offset out of range: ".concat(String.valueOf(j5)));
        }
        ByteBuffer byteBufferM119286a2 = c18329k.m119286a(j5, 8);
        byteBufferM119286a2.order(byteOrder);
        long j6 = byteBufferM119286a2.getLong(0);
        if (j6 == j3) {
            return new C18322d(j5, c18329k.m119285a(j5, j4));
        }
        throw new C18313b("APK Signing Block sizes in header and footer do not match: " + j6 + " vs " + j3);
    }

    /* JADX INFO: renamed from: a */
    public static void m119252a(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (IOException unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m119253a(Runnable runnable) {
        HandlerC18306Q handlerC18306QM119235c = C18302M.m119232a().m119235c();
        if (handlerC18306QM119235c != null) {
            handlerC18306QM119235c.post(runnable);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m119254a(ZipFile zipFile) {
        if (zipFile == null) {
            return;
        }
        try {
            zipFile.close();
        } catch (IOException unused) {
        }
    }
}
