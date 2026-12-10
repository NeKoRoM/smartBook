package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes10.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class ChecksumHashFunction extends AbstractHashFunction implements Serializable {

    /* JADX INFO: renamed from: b */
    private final ImmutableSupplier f87652b;

    /* JADX INFO: renamed from: c */
    private final int f87653c;

    /* JADX INFO: renamed from: d */
    private final String f87654d;

    /* JADX INFO: loaded from: classes8.dex */
    private final class ChecksumHasher extends AbstractByteHasher {

        /* JADX INFO: renamed from: b */
        private final Checksum f87655b;

        private ChecksumHasher(Checksum checksum) {
            this.f87655b = (Checksum) Preconditions.m79303q(checksum);
        }

        @Override // com.google.common.hash.Hasher
        /* JADX INFO: renamed from: c */
        public HashCode mo81396c() {
            long value = this.f87655b.getValue();
            return ChecksumHashFunction.this.f87653c == 32 ? HashCode.m81450g((int) value) : HashCode.m81451i(value);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* JADX INFO: renamed from: l */
        protected void mo81390l(byte b3) {
            this.f87655b.update(b3);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* JADX INFO: renamed from: n */
        protected void mo81392n(byte[] bArr, int i3, int i4) {
            this.f87655b.update(bArr, i3, i4);
        }
    }

    ChecksumHashFunction(ImmutableSupplier immutableSupplier, int i3, String str) {
        this.f87652b = (ImmutableSupplier) Preconditions.m79303q(immutableSupplier);
        Preconditions.m79293g(i3 == 32 || i3 == 64, "bits (%s) must be either 32 or 64", i3);
        this.f87653c = i3;
        this.f87654d = (String) Preconditions.m79303q(str);
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: b */
    public int mo81420b() {
        return this.f87653c;
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: c */
    public Hasher mo81394c() {
        return new ChecksumHasher((Checksum) this.f87652b.get());
    }

    public String toString() {
        return this.f87654d;
    }
}
