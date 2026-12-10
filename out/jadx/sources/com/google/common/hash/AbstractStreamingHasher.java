package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes12.dex */
@CanIgnoreReturnValue
@ElementTypesAreNonnullByDefault
abstract class AbstractStreamingHasher extends AbstractHasher {

    /* JADX INFO: renamed from: a */
    private final ByteBuffer f87641a;

    /* JADX INFO: renamed from: b */
    private final int f87642b;

    /* JADX INFO: renamed from: c */
    private final int f87643c;

    protected AbstractStreamingHasher(int i3) {
        this(i3, i3);
    }

    protected AbstractStreamingHasher(int i3, int i4) {
        Preconditions.m79290d(i4 % i3 == 0);
        this.f87641a = ByteBuffer.allocate(i4 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f87642b = i4;
        this.f87643c = i3;
    }

    /* JADX INFO: renamed from: l */
    private void m81405l() {
        Java8Compatibility.m81466b(this.f87641a);
        while (this.f87641a.remaining() >= this.f87643c) {
            mo81409n(this.f87641a);
        }
        this.f87641a.compact();
    }

    /* JADX INFO: renamed from: m */
    private void m81406m() {
        if (this.f87641a.remaining() < 8) {
            m81405l();
        }
    }

    /* JADX INFO: renamed from: p */
    private Hasher m81407p(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() <= this.f87641a.remaining()) {
            this.f87641a.put(byteBuffer);
            m81406m();
            return this;
        }
        int iPosition = this.f87642b - this.f87641a.position();
        for (int i3 = 0; i3 < iPosition; i3++) {
            this.f87641a.put(byteBuffer.get());
        }
        m81405l();
        while (byteBuffer.remaining() >= this.f87643c) {
            mo81409n(byteBuffer);
        }
        this.f87641a.put(byteBuffer);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher
    /* JADX INFO: renamed from: a */
    public final Hasher mo81384a(char c3) {
        this.f87641a.putChar(c3);
        m81406m();
        return this;
    }

    /* JADX INFO: renamed from: b */
    protected abstract HashCode mo81408b();

    @Override // com.google.common.hash.Hasher
    /* JADX INFO: renamed from: c */
    public final HashCode mo81396c() {
        m81405l();
        Java8Compatibility.m81466b(this.f87641a);
        if (this.f87641a.remaining() > 0) {
            mo81410o(this.f87641a);
            ByteBuffer byteBuffer = this.f87641a;
            Java8Compatibility.m81468d(byteBuffer, byteBuffer.limit());
        }
        return mo81408b();
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: d */
    public final Hasher mo81385d(byte b3) {
        this.f87641a.put(b3);
        m81406m();
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: e */
    public final Hasher mo81386e(int i3) {
        this.f87641a.putInt(i3);
        m81406m();
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: f */
    public final Hasher mo81387f(long j3) {
        this.f87641a.putLong(j3);
        m81406m();
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: i */
    public final Hasher mo81389i(byte[] bArr, int i3, int i4) {
        return m81407p(ByteBuffer.wrap(bArr, i3, i4).order(ByteOrder.LITTLE_ENDIAN));
    }

    /* JADX INFO: renamed from: n */
    protected abstract void mo81409n(ByteBuffer byteBuffer);

    /* JADX INFO: renamed from: o */
    protected void mo81410o(ByteBuffer byteBuffer) {
        Java8Compatibility.m81468d(byteBuffer, byteBuffer.limit());
        Java8Compatibility.m81467c(byteBuffer, this.f87643c + 7);
        while (true) {
            int iPosition = byteBuffer.position();
            int i3 = this.f87643c;
            if (iPosition >= i3) {
                Java8Compatibility.m81467c(byteBuffer, i3);
                Java8Compatibility.m81466b(byteBuffer);
                mo81409n(byteBuffer);
                return;
            }
            byteBuffer.putLong(0L);
        }
    }
}
