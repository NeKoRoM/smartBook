package com.pgl.ssdk;

import java.io.IOException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.pgl.ssdk.k */
/* JADX INFO: loaded from: classes2.dex */
public class C18329k implements InterfaceC18332n {

    /* JADX INFO: renamed from: a */
    private final FileChannel f130517a;

    /* JADX INFO: renamed from: b */
    private final long f130518b;

    /* JADX INFO: renamed from: c */
    private final long f130519c;

    public C18329k(FileChannel fileChannel, long j3, long j4) {
        if (j3 < 0) {
            throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j4)));
        }
        if (j4 < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j4)));
        }
        this.f130517a = fileChannel;
        this.f130518b = j3;
        this.f130519c = j4;
    }

    /* JADX INFO: renamed from: a */
    private static void m119283a(long j3, long j4, long j5) {
        if (j3 < 0) {
            throw new IndexOutOfBoundsException("offset: ".concat(String.valueOf(j3)));
        }
        if (j4 < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(j4)));
        }
        if (j3 > j5) {
            throw new IndexOutOfBoundsException("offset (" + j3 + ") > source size (" + j5 + ")");
        }
        long j6 = j3 + j4;
        if (j6 < j3) {
            throw new IndexOutOfBoundsException("offset (" + j3 + ") + size (" + j4 + ") overflow");
        }
        if (j6 <= j5) {
            return;
        }
        throw new IndexOutOfBoundsException("offset (" + j3 + ") + size (" + j4 + ") > source size (" + j5 + ")");
    }

    /* JADX INFO: renamed from: a */
    public long m119284a() {
        long j3 = this.f130519c;
        if (j3 != -1) {
            return j3;
        }
        try {
            return this.f130517a.size();
        } catch (IOException unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC18332n m119285a(long j3, long j4) {
        long jM119284a = m119284a();
        m119283a(j3, j4, jM119284a);
        return (j3 == 0 && j4 == jM119284a) ? this : new C18329k(this.f130517a, this.f130518b + j3, j4);
    }

    /* JADX INFO: renamed from: a */
    public ByteBuffer m119286a(long j3, int i3) throws IOException {
        int i4;
        if (i3 < 0) {
            throw new IndexOutOfBoundsException("size: ".concat(String.valueOf(i3)));
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i3);
        m119283a(j3, i3, m119284a());
        if (i3 != 0) {
            if (i3 > byteBufferAllocate.remaining()) {
                throw new BufferOverflowException();
            }
            long j4 = this.f130518b + j3;
            int iLimit = byteBufferAllocate.limit();
            try {
                byteBufferAllocate.limit(byteBufferAllocate.position() + i3);
                while (i3 > 0) {
                    synchronized (this.f130517a) {
                        this.f130517a.position(j4);
                        i4 = this.f130517a.read(byteBufferAllocate);
                    }
                    j4 += (long) i4;
                    i3 -= i4;
                }
                byteBufferAllocate.limit(iLimit);
            } catch (Throwable th) {
                byteBufferAllocate.limit(iLimit);
                throw th;
            }
        }
        byteBufferAllocate.flip();
        return byteBufferAllocate;
    }
}
