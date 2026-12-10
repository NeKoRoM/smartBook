package com.applovin.impl;

import android.os.Bundle;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.r3 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4899r3 implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: g */
    public static final InterfaceC4781o2.a f57659g = new InterfaceC4781o2.a() { // from class: com.applovin.impl.l40
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C4899r3.m51100a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final int f57660a;

    /* JADX INFO: renamed from: b */
    public final int f57661b;

    /* JADX INFO: renamed from: c */
    public final int f57662c;

    /* JADX INFO: renamed from: d */
    public final byte[] f57663d;

    /* JADX INFO: renamed from: f */
    private int f57664f;

    public C4899r3(int i3, int i4, int i5, byte[] bArr) {
        this.f57660a = i3;
        this.f57661b = i4;
        this.f57662c = i5;
        this.f57663d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public static int m51099a(int i3) {
        if (i3 == 1) {
            return 1;
        }
        if (i3 != 9) {
            return (i3 == 4 || i3 == 5 || i3 == 6 || i3 == 7) ? 2 : -1;
        }
        return 6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C4899r3 m51100a(Bundle bundle) {
        return new C4899r3(bundle.getInt(m51103c(0), -1), bundle.getInt(m51103c(1), -1), bundle.getInt(m51103c(2), -1), bundle.getByteArray(m51103c(3)));
    }

    /* JADX INFO: renamed from: b */
    public static int m51101b(int i3) {
        if (i3 == 1) {
            return 3;
        }
        if (i3 == 16) {
            return 6;
        }
        if (i3 != 18) {
            return (i3 == 6 || i3 == 7) ? 3 : -1;
        }
        return 7;
    }

    /* JADX INFO: renamed from: c */
    private static String m51103c(int i3) {
        return Integer.toString(i3, 36);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4899r3.class != obj.getClass()) {
            return false;
        }
        C4899r3 c4899r3 = (C4899r3) obj;
        return this.f57660a == c4899r3.f57660a && this.f57661b == c4899r3.f57661b && this.f57662c == c4899r3.f57662c && Arrays.equals(this.f57663d, c4899r3.f57663d);
    }

    public int hashCode() {
        if (this.f57664f == 0) {
            this.f57664f = ((((((this.f57660a + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + this.f57661b) * 31) + this.f57662c) * 31) + Arrays.hashCode(this.f57663d);
        }
        return this.f57664f;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(this.f57660a);
        sb.append(", ");
        sb.append(this.f57661b);
        sb.append(", ");
        sb.append(this.f57662c);
        sb.append(", ");
        sb.append(this.f57663d != null);
        sb.append(")");
        return sb.toString();
    }
}
