package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreutils.internal.encryption.AESEncrypter;
import io.appmetrica.analytics.coreutils.internal.p389io.GZIPCompressor;
import java.util.Arrays;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.m3 */
/* JADX INFO: loaded from: classes6.dex */
public final class C24280m3 {

    /* JADX INFO: renamed from: a */
    public final C24254l3 f165293a;

    /* JADX INFO: renamed from: b */
    public final GZIPCompressor f165294b;

    public C24280m3() {
        this(new C24254l3(), new GZIPCompressor());
    }

    public C24280m3(C24254l3 c24254l3, GZIPCompressor gZIPCompressor) {
        this.f165293a = c24254l3;
        this.f165294b = gZIPCompressor;
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m145450a(byte[] bArr) {
        try {
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
            C24254l3 c24254l3 = this.f165293a;
            byte[] bytes = "hBnBQbZrmjPXEWVJ".getBytes();
            c24254l3.getClass();
            AESEncrypter aESEncrypter = new AESEncrypter(AESEncrypter.DEFAULT_ALGORITHM, bytes, bArrCopyOfRange);
            if (bArr != null && bArr.length != 0) {
                return this.f165294b.uncompress(aESEncrypter.decrypt(bArr, 16, bArr.length - 16));
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
