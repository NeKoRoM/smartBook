package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
@ElementTypesAreNonnullByDefault
abstract class AbstractCompositeHashFunction extends AbstractHashFunction {

    /* JADX INFO: renamed from: b */
    final HashFunction[] f87636b;

    /* JADX INFO: renamed from: d */
    private Hasher m81393d(final Hasher[] hasherArr) {
        return new Hasher() { // from class: com.google.common.hash.AbstractCompositeHashFunction.1
            @Override // com.google.common.hash.Hasher
            /* JADX INFO: renamed from: c */
            public HashCode mo81396c() {
                return AbstractCompositeHashFunction.this.mo81395e(hasherArr);
            }

            @Override // com.google.common.hash.PrimitiveSink
            /* JADX INFO: renamed from: d */
            public Hasher mo81385d(byte b3) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo81385d(b3);
                }
                return this;
            }

            @Override // com.google.common.hash.PrimitiveSink
            /* JADX INFO: renamed from: e */
            public Hasher mo81386e(int i3) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo81386e(i3);
                }
                return this;
            }

            @Override // com.google.common.hash.PrimitiveSink
            /* JADX INFO: renamed from: f */
            public Hasher mo81387f(long j3) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo81387f(j3);
                }
                return this;
            }

            @Override // com.google.common.hash.PrimitiveSink
            /* JADX INFO: renamed from: g */
            public Hasher mo81388g(byte[] bArr) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo81388g(bArr);
                }
                return this;
            }

            @Override // com.google.common.hash.PrimitiveSink
            /* JADX INFO: renamed from: h */
            public Hasher mo81397h(CharSequence charSequence) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo81397h(charSequence);
                }
                return this;
            }

            @Override // com.google.common.hash.PrimitiveSink
            /* JADX INFO: renamed from: i */
            public Hasher mo81389i(byte[] bArr, int i3, int i4) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo81389i(bArr, i3, i4);
                }
                return this;
            }

            @Override // com.google.common.hash.PrimitiveSink
            /* JADX INFO: renamed from: j */
            public Hasher mo81398j(CharSequence charSequence, Charset charset) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo81398j(charSequence, charset);
                }
                return this;
            }

            @Override // com.google.common.hash.Hasher
            /* JADX INFO: renamed from: k */
            public Hasher mo81399k(Object obj, Funnel funnel) {
                for (Hasher hasher : hasherArr) {
                    hasher.mo81399k(obj, funnel);
                }
                return this;
            }
        };
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: c */
    public Hasher mo81394c() {
        int length = this.f87636b.length;
        Hasher[] hasherArr = new Hasher[length];
        for (int i3 = 0; i3 < length; i3++) {
            hasherArr[i3] = this.f87636b[i3].mo81394c();
        }
        return m81393d(hasherArr);
    }

    /* JADX INFO: renamed from: e */
    abstract HashCode mo81395e(Hasher[] hasherArr);
}
