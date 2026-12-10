package com.fingerprintjs.android.fingerprint.tools.hashers;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0016\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0005\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0015\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0013\u0010\u0017¨\u0006\u001a"}, m150671d2 = {"Lcom/fingerprintjs/android/fingerprint/tools/hashers/MurMur3x64x128Hasher;", "Lcom/fingerprintjs/android/fingerprint/tools/hashers/Hasher;", "<init>", "()V", "", "data", "", "length", "", "seed", "", "c", "([BIJ)[J", "k1Prev", "e", "(J)J", "k2Prev", "f", "kPrev", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "a", "(Ljava/lang/String;)Ljava/lang/String;", "J", "X64_128_C1", "X64_128_C2", "fingerprint_release"}, m150672k = 1, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class MurMur3x64x128Hasher implements Hasher {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final long X64_128_C1 = -8663945395140668459L;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final long X64_128_C2 = 5545529020109919103L;

    /* JADX INFO: renamed from: b */
    private final long m66478b(long kPrev) {
        long j3 = (kPrev ^ (kPrev >>> 33)) * (-49064778989728563L);
        long j4 = (j3 ^ (j3 >>> 33)) * (-4265267296055464877L);
        return j4 ^ (j4 >>> 33);
    }

    /* JADX INFO: renamed from: c */
    private final long[] m66479c(byte[] data, int length, long seed) {
        long j3;
        long j4;
        long j5;
        byte b3;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(data);
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        long jM66481e = seed;
        long jM66482f = jM66481e;
        while (byteBufferWrap.remaining() >= 16) {
            long j6 = byteBufferWrap.getLong();
            long j7 = byteBufferWrap.getLong();
            long j8 = 5;
            jM66481e = ((Long.rotateLeft(jM66481e ^ m66481e(j6), 27) + jM66482f) * j8) + ((long) 1390208809);
            jM66482f = ((Long.rotateLeft(jM66482f ^ m66482f(j7), 31) + jM66481e) * j8) + ((long) 944331445);
        }
        byteBufferWrap.compact();
        byteBufferWrap.flip();
        if (byteBufferWrap.remaining() > 0) {
            long j9 = 0;
            switch (byteBufferWrap.remaining()) {
                case 1:
                    j3 = ((long) byteBufferWrap.get(0)) & 255;
                    long j10 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j10);
                    break;
                case 2:
                    j4 = (((long) byteBufferWrap.get(1)) & 255) << 8;
                    j5 = byteBufferWrap.get(0);
                    j3 = j4 ^ (j5 & 255);
                    long j11 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j11);
                    break;
                case 3:
                    j3 = (((((long) byteBufferWrap.get(2)) & 255) << 16) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8)) ^ (((long) byteBufferWrap.get(0)) & 255);
                    long j12 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j12);
                    break;
                case 4:
                    j4 = (((((long) byteBufferWrap.get(3)) & 255) << 24) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b3 = byteBufferWrap.get(0);
                    j5 = b3;
                    j3 = j4 ^ (j5 & 255);
                    long j13 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j13);
                    break;
                case 5:
                    j4 = ((((((long) byteBufferWrap.get(4)) & 255) << 32) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b3 = byteBufferWrap.get(0);
                    j5 = b3;
                    j3 = j4 ^ (j5 & 255);
                    long j14 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j14);
                    break;
                case 6:
                    j4 = (((((((long) byteBufferWrap.get(5)) & 255) << 40) ^ ((((long) byteBufferWrap.get(4)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b3 = byteBufferWrap.get(0);
                    j5 = b3;
                    j3 = j4 ^ (j5 & 255);
                    long j15 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j15);
                    break;
                case 7:
                    j4 = ((((((((long) byteBufferWrap.get(6)) & 255) << 48) ^ ((((long) byteBufferWrap.get(5)) & 255) << 40)) ^ ((((long) byteBufferWrap.get(4)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(3)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(2)) & 255) << 16)) ^ ((((long) byteBufferWrap.get(1)) & 255) << 8);
                    b3 = byteBufferWrap.get(0);
                    j5 = b3;
                    j3 = j4 ^ (j5 & 255);
                    long j16 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j16);
                    break;
                case 8:
                    j3 = byteBufferWrap.getLong();
                    long j17 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j17);
                    break;
                case 9:
                    j9 = ((long) byteBufferWrap.get(8)) & 255;
                    j3 = byteBufferWrap.getLong();
                    long j18 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j18);
                    break;
                case 10:
                    j9 = ((((long) byteBufferWrap.get(9)) & 255) << 8) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j3 = byteBufferWrap.getLong();
                    long j19 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j19);
                    break;
                case 11:
                    j9 = (((((long) byteBufferWrap.get(10)) & 255) << 16) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j3 = byteBufferWrap.getLong();
                    long j110 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j110);
                    break;
                case 12:
                    j9 = ((((((long) byteBufferWrap.get(10)) & 255) << 16) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24)) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j3 = byteBufferWrap.getLong();
                    long j111 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j111);
                    break;
                case 13:
                    j9 = ((((((long) byteBufferWrap.get(10)) & 255) << 16) ^ (((((long) byteBufferWrap.get(12)) & 255) << 32) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24))) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j3 = byteBufferWrap.getLong();
                    long j112 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j112);
                    break;
                case 14:
                    j9 = ((((((long) byteBufferWrap.get(10)) & 255) << 16) ^ ((((((long) byteBufferWrap.get(13)) & 255) << 40) ^ ((((long) byteBufferWrap.get(12)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24))) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j3 = byteBufferWrap.getLong();
                    long j113 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j113);
                    break;
                case 15:
                    j9 = ((((((long) byteBufferWrap.get(10)) & 255) << 16) ^ (((((((long) byteBufferWrap.get(14)) & 255) << 48) ^ ((((long) byteBufferWrap.get(13)) & 255) << 40)) ^ ((((long) byteBufferWrap.get(12)) & 255) << 32)) ^ ((((long) byteBufferWrap.get(11)) & 255) << 24))) ^ ((((long) byteBufferWrap.get(9)) & 255) << 8)) ^ (((long) byteBufferWrap.get(8)) & 255);
                    j3 = byteBufferWrap.getLong();
                    long j114 = j9;
                    jM66481e ^= m66481e(j3);
                    jM66482f ^= m66482f(j114);
                    break;
                default:
                    throw new AssertionError("Code should not reach here!");
            }
        }
        long j20 = length;
        long j21 = jM66481e ^ j20;
        long j22 = j20 ^ jM66482f;
        long j23 = j21 + j22;
        long j24 = j22 + j23;
        long jM66478b = m66478b(j23);
        long jM66478b2 = m66478b(j24);
        long j25 = jM66478b + jM66478b2;
        return new long[]{j25, jM66478b2 + j25};
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ long[] m66480d(MurMur3x64x128Hasher murMur3x64x128Hasher, byte[] bArr, int i3, long j3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            j3 = 0;
        }
        return murMur3x64x128Hasher.m66479c(bArr, i3, j3);
    }

    /* JADX INFO: renamed from: e */
    private final long m66481e(long k1Prev) {
        return Long.rotateLeft(k1Prev * this.X64_128_C1, 31) * this.X64_128_C2;
    }

    /* JADX INFO: renamed from: f */
    private final long m66482f(long k2Prev) {
        return Long.rotateLeft(k2Prev * this.X64_128_C2, 33) * this.X64_128_C1;
    }

    @Override // com.fingerprintjs.android.fingerprint.tools.hashers.Hasher
    /* JADX INFO: renamed from: a */
    public String mo66477a(String data) {
        Intrinsics.m151744j(data, "data");
        byte[] bytes = data.getBytes(Charsets.US_ASCII);
        Intrinsics.m151743i(bytes, "this as java.lang.String).getBytes(charset)");
        long[] jArrM66480d = m66480d(this, bytes, data.length(), 0L, 4, null);
        StringBuilder sb = new StringBuilder();
        for (long j3 : jArrM66480d) {
            sb.append(Long.toHexString(j3));
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "hashSb.toString()");
        return string;
    }
}
