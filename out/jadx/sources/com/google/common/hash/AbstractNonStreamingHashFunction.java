package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes11.dex */
@Immutable
@ElementTypesAreNonnullByDefault
abstract class AbstractNonStreamingHashFunction extends AbstractHashFunction {

    /* JADX INFO: loaded from: classes.dex */
    private final class BufferingHasher extends AbstractHasher {

        /* JADX INFO: renamed from: a */
        final ExposedByteArrayOutputStream f87639a;

        BufferingHasher(int i3) {
            this.f87639a = new ExposedByteArrayOutputStream(i3);
        }

        @Override // com.google.common.hash.Hasher
        /* JADX INFO: renamed from: c */
        public HashCode mo81396c() {
            return AbstractNonStreamingHashFunction.this.mo81401d(this.f87639a.m81403a(), 0, this.f87639a.m81404b());
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        /* JADX INFO: renamed from: d */
        public Hasher mo81385d(byte b3) throws IOException {
            this.f87639a.write(b3);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.PrimitiveSink
        /* JADX INFO: renamed from: i */
        public Hasher mo81389i(byte[] bArr, int i3, int i4) throws IOException {
            this.f87639a.write(bArr, i3, i4);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class ExposedByteArrayOutputStream extends ByteArrayOutputStream {
        ExposedByteArrayOutputStream(int i3) {
            super(i3);
        }

        /* JADX INFO: renamed from: a */
        byte[] m81403a() {
            return ((ByteArrayOutputStream) this).buf;
        }

        /* JADX INFO: renamed from: b */
        int m81404b() {
            return ((ByteArrayOutputStream) this).count;
        }
    }

    AbstractNonStreamingHashFunction() {
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: c */
    public Hasher mo81394c() {
        return m81402e(32);
    }

    /* JADX INFO: renamed from: d */
    public abstract HashCode mo81401d(byte[] bArr, int i3, int i4);

    /* JADX INFO: renamed from: e */
    public Hasher m81402e(int i3) {
        Preconditions.m79290d(i3 >= 0);
        return new BufferingHasher(i3);
    }
}
