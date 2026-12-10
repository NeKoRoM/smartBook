package org.jose4j.jwe;

import org.jose4j.lang.ByteUtil;

/* JADX INFO: loaded from: classes2.dex */
public class ContentEncryptionKeys {

    /* JADX INFO: renamed from: a */
    private final byte[] f186372a;

    /* JADX INFO: renamed from: b */
    private final byte[] f186373b;

    public ContentEncryptionKeys(byte[] bArr, byte[] bArr2) {
        this.f186372a = bArr;
        this.f186373b = bArr2 == null ? ByteUtil.f186483a : bArr2;
    }
}
