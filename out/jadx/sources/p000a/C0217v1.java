package p000a;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a.v1 */
/* JADX INFO: loaded from: classes2.dex */
public final class C0217v1 {

    /* JADX INFO: renamed from: a */
    public final int f1162a;

    /* JADX INFO: renamed from: b */
    public final int f1163b;

    /* JADX INFO: renamed from: c */
    public final String f1164c;

    /* JADX INFO: renamed from: d */
    public final String f1165d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC0153o7.a f1166e;

    public C0217v1(int i3, int i4, String name, String str, InterfaceC0153o7.a cardNumber) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(cardNumber, "cardNumber");
        this.f1162a = i3;
        this.f1163b = i4;
        this.f1164c = name;
        this.f1165d = str;
        this.f1166e = cardNumber;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0217v1)) {
            return false;
        }
        C0217v1 c0217v1 = (C0217v1) obj;
        return this.f1162a == c0217v1.f1162a && this.f1163b == c0217v1.f1163b && Intrinsics.m151739e(this.f1164c, c0217v1.f1164c) && Intrinsics.m151739e(this.f1165d, c0217v1.f1165d) && Intrinsics.m151739e(this.f1166e, c0217v1.f1166e);
    }

    public final int hashCode() {
        int iM152a = C0239x3.m152a(this.f1164c, (this.f1163b + (this.f1162a * 31)) * 31);
        String str = this.f1165d;
        return this.f1166e.hashCode() + ((iM152a + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final String toString() {
        return "BankCard(backgroundColor=" + this.f1162a + ", statusImage=" + this.f1163b + ", name=" + this.f1164c + ", cardLogo=" + this.f1165d + ", cardNumber=" + this.f1166e + ')';
    }
}
