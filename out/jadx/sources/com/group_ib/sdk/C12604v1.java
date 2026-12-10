package com.group_ib.sdk;

/* JADX INFO: renamed from: com.group_ib.sdk.v1 */
/* JADX INFO: loaded from: classes9.dex */
public final class C12604v1 {

    /* JADX INFO: renamed from: a */
    public byte[] f94472a = null;

    /* JADX INFO: renamed from: b */
    public int f94473b = 0;

    /* JADX INFO: renamed from: a */
    public final void m89167a(int i3) {
        if (i3 > 0) {
            byte[] bArr = this.f94472a;
            if (bArr == null) {
                this.f94472a = new byte[i3];
                this.f94473b = 0;
                return;
            }
            int length = bArr.length;
            int i4 = this.f94473b;
            int i5 = i3 + i4;
            if (length < i5) {
                byte[] bArr2 = new byte[i5];
                System.arraycopy(bArr, 0, bArr2, 0, i4);
                this.f94472a = bArr2;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m89168b() {
        return this.f94472a == null || this.f94473b == 0;
    }
}
