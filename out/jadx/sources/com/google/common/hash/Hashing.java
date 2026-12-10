package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.util.Arrays;
import java.util.zip.Adler32;
import java.util.zip.CRC32;
import java.util.zip.Checksum;

/* JADX INFO: loaded from: classes5.dex */
@ElementTypesAreNonnullByDefault
public final class Hashing {

    /* JADX INFO: renamed from: a */
    static final int f87683a = (int) System.currentTimeMillis();

    /* JADX INFO: loaded from: classes10.dex */
    @Immutable
    enum ChecksumType implements ImmutableSupplier<Checksum> {
        CRC_32("Hashing.crc32()") { // from class: com.google.common.hash.Hashing.ChecksumType.1
            @Override // com.google.common.base.Supplier
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Checksum get() {
                return new CRC32();
            }
        },
        ADLER_32("Hashing.adler32()") { // from class: com.google.common.hash.Hashing.ChecksumType.2
            @Override // com.google.common.base.Supplier
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public Checksum get() {
                return new Adler32();
            }
        };


        /* JADX INFO: renamed from: b */
        public final HashFunction f87687b;

        ChecksumType(String str) {
            this.f87687b = new ChecksumHashFunction(this, 32, str);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class ConcatenatedHashFunction extends AbstractCompositeHashFunction {
        @Override // com.google.common.hash.HashFunction
        /* JADX INFO: renamed from: b */
        public int mo81420b() {
            int iMo81420b = 0;
            for (HashFunction hashFunction : this.f87636b) {
                iMo81420b += hashFunction.mo81420b();
            }
            return iMo81420b;
        }

        @Override // com.google.common.hash.AbstractCompositeHashFunction
        /* JADX INFO: renamed from: e */
        HashCode mo81395e(Hasher[] hasherArr) {
            byte[] bArr = new byte[mo81420b() / 8];
            int iM81458k = 0;
            for (Hasher hasher : hasherArr) {
                HashCode hashCodeMo81396c = hasher.mo81396c();
                iM81458k += hashCodeMo81396c.m81458k(bArr, iM81458k, hashCodeMo81396c.mo81455d() / 8);
            }
            return HashCode.m81449f(bArr);
        }

        public boolean equals(Object obj) {
            if (obj instanceof ConcatenatedHashFunction) {
                return Arrays.equals(this.f87636b, ((ConcatenatedHashFunction) obj).f87636b);
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(this.f87636b);
        }
    }

    private static final class LinearCongruentialGenerator {
    }

    private static class Md5Holder {

        /* JADX INFO: renamed from: a */
        static final HashFunction f87688a = new MessageDigestHashFunction(SameMD5.TAG, "Hashing.md5()");
    }

    private static class Sha1Holder {

        /* JADX INFO: renamed from: a */
        static final HashFunction f87689a = new MessageDigestHashFunction(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1, "Hashing.sha1()");
    }

    private static class Sha256Holder {

        /* JADX INFO: renamed from: a */
        static final HashFunction f87690a = new MessageDigestHashFunction("SHA-256", "Hashing.sha256()");
    }

    private static class Sha384Holder {

        /* JADX INFO: renamed from: a */
        static final HashFunction f87691a = new MessageDigestHashFunction("SHA-384", "Hashing.sha384()");
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static class Sha512Holder {

        /* JADX INFO: renamed from: a */
        static final HashFunction f87692a = new MessageDigestHashFunction("SHA-512", "Hashing.sha512()");
    }

    /* JADX INFO: renamed from: a */
    public static HashFunction m81461a() {
        return Murmur3_128HashFunction.f87718c;
    }
}
