package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes11.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class MacHashFunction extends AbstractHashFunction {

    /* JADX INFO: renamed from: b */
    private final Mac f87704b;

    /* JADX INFO: renamed from: c */
    private final Key f87705c;

    /* JADX INFO: renamed from: d */
    private final String f87706d;

    /* JADX INFO: renamed from: f */
    private final int f87707f;

    /* JADX INFO: renamed from: g */
    private final boolean f87708g;

    /* JADX INFO: loaded from: classes2.dex */
    private static final class MacHasher extends AbstractByteHasher {

        /* JADX INFO: renamed from: b */
        private final Mac f87709b;

        /* JADX INFO: renamed from: c */
        private boolean f87710c;

        private MacHasher(Mac mac) {
            this.f87709b = mac;
        }

        /* JADX INFO: renamed from: o */
        private void m81483o() {
            Preconditions.m79310x(!this.f87710c, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.Hasher
        /* JADX INFO: renamed from: c */
        public HashCode mo81396c() {
            m81483o();
            this.f87710c = true;
            return HashCode.m81449f(this.f87709b.doFinal());
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* JADX INFO: renamed from: l */
        protected void mo81390l(byte b3) {
            m81483o();
            this.f87709b.update(b3);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* JADX INFO: renamed from: m */
        protected void mo81391m(byte[] bArr) {
            m81483o();
            this.f87709b.update(bArr);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* JADX INFO: renamed from: n */
        protected void mo81392n(byte[] bArr, int i3, int i4) {
            m81483o();
            this.f87709b.update(bArr, i3, i4);
        }
    }

    /* JADX INFO: renamed from: d */
    private static Mac m81482d(String str, Key key) {
        try {
            Mac mac = Mac.getInstance(str);
            mac.init(key);
            return mac;
        } catch (InvalidKeyException e3) {
            throw new IllegalArgumentException(e3);
        } catch (NoSuchAlgorithmException e4) {
            throw new IllegalStateException(e4);
        }
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: b */
    public int mo81420b() {
        return this.f87707f;
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: c */
    public Hasher mo81394c() {
        if (this.f87708g) {
            try {
                return new MacHasher((Mac) this.f87704b.clone());
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new MacHasher(m81482d(this.f87704b.getAlgorithm(), this.f87705c));
    }

    public String toString() {
        return this.f87706d;
    }
}
