package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class MessageDigestHashFunction extends AbstractHashFunction implements Serializable {

    /* JADX INFO: renamed from: b */
    private final MessageDigest f87711b;

    /* JADX INFO: renamed from: c */
    private final int f87712c;

    /* JADX INFO: renamed from: d */
    private final boolean f87713d;

    /* JADX INFO: renamed from: f */
    private final String f87714f;

    /* JADX INFO: loaded from: classes8.dex */
    private static final class MessageDigestHasher extends AbstractByteHasher {

        /* JADX INFO: renamed from: b */
        private final MessageDigest f87715b;

        /* JADX INFO: renamed from: c */
        private final int f87716c;

        /* JADX INFO: renamed from: d */
        private boolean f87717d;

        private MessageDigestHasher(MessageDigest messageDigest, int i3) {
            this.f87715b = messageDigest;
            this.f87716c = i3;
        }

        /* JADX INFO: renamed from: o */
        private void m81486o() {
            Preconditions.m79310x(!this.f87717d, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.Hasher
        /* JADX INFO: renamed from: c */
        public HashCode mo81396c() {
            m81486o();
            this.f87717d = true;
            return this.f87716c == this.f87715b.getDigestLength() ? HashCode.m81449f(this.f87715b.digest()) : HashCode.m81449f(Arrays.copyOf(this.f87715b.digest(), this.f87716c));
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* JADX INFO: renamed from: l */
        protected void mo81390l(byte b3) {
            m81486o();
            this.f87715b.update(b3);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        /* JADX INFO: renamed from: n */
        protected void mo81392n(byte[] bArr, int i3, int i4) {
            m81486o();
            this.f87715b.update(bArr, i3, i4);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class SerializedForm implements Serializable {
    }

    MessageDigestHashFunction(String str, String str2) {
        MessageDigest messageDigestM81484d = m81484d(str);
        this.f87711b = messageDigestM81484d;
        this.f87712c = messageDigestM81484d.getDigestLength();
        this.f87714f = (String) Preconditions.m79303q(str2);
        this.f87713d = m81485e(messageDigestM81484d);
    }

    /* JADX INFO: renamed from: d */
    private static MessageDigest m81484d(String str) {
        try {
            return MessageDigest.getInstance(str);
        } catch (NoSuchAlgorithmException e3) {
            throw new AssertionError(e3);
        }
    }

    /* JADX INFO: renamed from: e */
    private static boolean m81485e(MessageDigest messageDigest) {
        try {
            messageDigest.clone();
            return true;
        } catch (CloneNotSupportedException unused) {
            return false;
        }
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: b */
    public int mo81420b() {
        return this.f87712c * 8;
    }

    @Override // com.google.common.hash.HashFunction
    /* JADX INFO: renamed from: c */
    public Hasher mo81394c() {
        if (this.f87713d) {
            try {
                return new MessageDigestHasher((MessageDigest) this.f87711b.clone(), this.f87712c);
            } catch (CloneNotSupportedException unused) {
            }
        }
        return new MessageDigestHasher(m81484d(this.f87711b.getAlgorithm()), this.f87712c);
    }

    public String toString() {
        return this.f87714f;
    }
}
