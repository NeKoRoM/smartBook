package com.google.crypto.tink.subtle;

/* JADX INFO: loaded from: classes4.dex */
public final class ImmutableByteArray {
    private final byte[] data;

    private ImmutableByteArray(byte[] bArr, int i3, int i4) {
        byte[] bArr2 = new byte[i4];
        this.data = bArr2;
        System.arraycopy(bArr, i3, bArr2, 0, i4);
    }

    /* JADX INFO: renamed from: of */
    public static ImmutableByteArray m82254of(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        return m82255of(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: of */
    public static ImmutableByteArray m82255of(byte[] bArr, int i3, int i4) {
        return new ImmutableByteArray(bArr, i3, i4);
    }

    public byte[] getBytes() {
        byte[] bArr = this.data;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    public int getLength() {
        return this.data.length;
    }
}
