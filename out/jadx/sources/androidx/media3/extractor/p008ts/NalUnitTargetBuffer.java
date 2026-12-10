package androidx.media3.extractor.p008ts;

import androidx.media3.common.util.Assertions;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class NalUnitTargetBuffer {

    /* JADX INFO: renamed from: a */
    private final int f45466a;

    /* JADX INFO: renamed from: b */
    private boolean f45467b;

    /* JADX INFO: renamed from: c */
    private boolean f45468c;

    /* JADX INFO: renamed from: d */
    public byte[] f45469d;

    /* JADX INFO: renamed from: e */
    public int f45470e;

    public NalUnitTargetBuffer(int i3, int i4) {
        this.f45466a = i3;
        byte[] bArr = new byte[i4 + 3];
        this.f45469d = bArr;
        bArr[2] = 1;
    }

    /* JADX INFO: renamed from: a */
    public void m38361a(byte[] bArr, int i3, int i4) {
        if (this.f45467b) {
            int i5 = i4 - i3;
            byte[] bArr2 = this.f45469d;
            int length = bArr2.length;
            int i6 = this.f45470e;
            if (length < i6 + i5) {
                this.f45469d = Arrays.copyOf(bArr2, (i6 + i5) * 2);
            }
            System.arraycopy(bArr, i3, this.f45469d, this.f45470e, i5);
            this.f45470e += i5;
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m38362b(int i3) {
        if (!this.f45467b) {
            return false;
        }
        this.f45470e -= i3;
        this.f45467b = false;
        this.f45468c = true;
        return true;
    }

    /* JADX INFO: renamed from: c */
    public boolean m38363c() {
        return this.f45468c;
    }

    /* JADX INFO: renamed from: d */
    public void m38364d() {
        this.f45467b = false;
        this.f45468c = false;
    }

    /* JADX INFO: renamed from: e */
    public void m38365e(int i3) {
        Assertions.m32646g(!this.f45467b);
        boolean z2 = i3 == this.f45466a;
        this.f45467b = z2;
        if (z2) {
            this.f45470e = 3;
            this.f45468c = false;
        }
    }
}
