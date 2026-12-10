package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes7.dex */
@CanIgnoreReturnValue
@ElementTypesAreNonnullByDefault
abstract class AbstractHasher implements Hasher {
    AbstractHasher() {
    }

    /* JADX INFO: renamed from: a */
    public Hasher mo81384a(char c3) {
        mo81385d((byte) c3);
        mo81385d((byte) (c3 >>> '\b'));
        return this;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: d */
    public /* bridge */ /* synthetic */ PrimitiveSink mo81385d(byte b3) {
        return mo81385d(b3);
    }

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: e */
    public Hasher mo81386e(int i3) {
        mo81385d((byte) i3);
        mo81385d((byte) (i3 >>> 8));
        mo81385d((byte) (i3 >>> 16));
        mo81385d((byte) (i3 >>> 24));
        return this;
    }

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: f */
    public Hasher mo81387f(long j3) {
        for (int i3 = 0; i3 < 64; i3 += 8) {
            mo81385d((byte) (j3 >>> i3));
        }
        return this;
    }

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: g */
    public Hasher mo81388g(byte[] bArr) {
        return mo81389i(bArr, 0, bArr.length);
    }

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: h */
    public Hasher mo81397h(CharSequence charSequence) {
        int length = charSequence.length();
        for (int i3 = 0; i3 < length; i3++) {
            mo81384a(charSequence.charAt(i3));
        }
        return this;
    }

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: i */
    public Hasher mo81389i(byte[] bArr, int i3, int i4) {
        Preconditions.m79308v(i3, i3 + i4, bArr.length);
        for (int i5 = 0; i5 < i4; i5++) {
            mo81385d(bArr[i3 + i5]);
        }
        return this;
    }

    @Override // com.google.common.hash.PrimitiveSink
    /* JADX INFO: renamed from: j */
    public Hasher mo81398j(CharSequence charSequence, Charset charset) {
        return mo81388g(charSequence.toString().getBytes(charset));
    }

    @Override // com.google.common.hash.Hasher
    /* JADX INFO: renamed from: k */
    public Hasher mo81399k(Object obj, Funnel funnel) {
        funnel.mo81438l(obj, this);
        return this;
    }
}
