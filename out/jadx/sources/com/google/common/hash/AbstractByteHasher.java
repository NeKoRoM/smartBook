package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes9.dex */
@CanIgnoreReturnValue
@ElementTypesAreNonnullByDefault
abstract class AbstractByteHasher extends AbstractHasher {

    /* JADX INFO: renamed from: a */
    private final ByteBuffer f87635a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);

    AbstractByteHasher() {
    }

    /* JADX INFO: renamed from: b */
    private Hasher m81383b(int i3) {
        try {
            mo81392n(this.f87635a.array(), 0, i3);
            return this;
        } finally {
            Java8Compatibility.m81465a(this.f87635a);
        }
    }

    @Override // com.google.common.hash.AbstractHasher
    /* JADX INFO: renamed from: a */
    public Hasher mo81384a(char c3) {
        this.f87635a.putChar(c3);
        return m81383b(2);
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: d */
    public Hasher mo81385d(byte b3) {
        mo81390l(b3);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: e */
    public Hasher mo81386e(int i3) {
        this.f87635a.putInt(i3);
        return m81383b(4);
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: f */
    public Hasher mo81387f(long j3) {
        this.f87635a.putLong(j3);
        return m81383b(8);
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: g */
    public Hasher mo81388g(byte[] bArr) {
        Preconditions.m79303q(bArr);
        mo81391m(bArr);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: i */
    public Hasher mo81389i(byte[] bArr, int i3, int i4) {
        Preconditions.m79308v(i3, i3 + i4, bArr.length);
        mo81392n(bArr, i3, i4);
        return this;
    }

    /* JADX INFO: renamed from: l */
    protected abstract void mo81390l(byte b3);

    /* JADX INFO: renamed from: m */
    protected void mo81391m(byte[] bArr) {
        mo81392n(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: n */
    protected void mo81392n(byte[] bArr, int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            mo81390l(bArr[i5]);
        }
    }
}
