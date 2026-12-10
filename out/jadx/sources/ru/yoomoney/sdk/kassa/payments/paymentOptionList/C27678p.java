package ru.yoomoney.sdk.kassa.payments.paymentOptionList;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;
import p000a.C0225w;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.paymentOptionList.p */
/* JADX INFO: loaded from: classes4.dex */
public final class C27678p {

    /* JADX INFO: renamed from: a */
    public final int f193667a;

    /* JADX INFO: renamed from: b */
    public final String f193668b;

    /* JADX INFO: renamed from: c */
    public final String f193669c;

    /* JADX INFO: renamed from: d */
    public final Drawable f193670d;

    /* JADX INFO: renamed from: e */
    public final CharSequence f193671e;

    /* JADX INFO: renamed from: f */
    public final CharSequence f193672f;

    /* JADX INFO: renamed from: g */
    public final boolean f193673g;

    /* JADX INFO: renamed from: h */
    public final boolean f193674h;

    /* JADX INFO: renamed from: i */
    public final boolean f193675i;

    public C27678p(int i3, String str, String str2, Drawable logo, CharSequence title, CharSequence charSequence, boolean z2, boolean z3, boolean z4) {
        Intrinsics.m151744j(logo, "logo");
        Intrinsics.m151744j(title, "title");
        this.f193667a = i3;
        this.f193668b = str;
        this.f193669c = str2;
        this.f193670d = logo;
        this.f193671e = title;
        this.f193672f = charSequence;
        this.f193673g = z2;
        this.f193674h = z3;
        this.f193675i = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27678p)) {
            return false;
        }
        C27678p c27678p = (C27678p) obj;
        return this.f193667a == c27678p.f193667a && Intrinsics.m151739e(this.f193668b, c27678p.f193668b) && Intrinsics.m151739e(this.f193669c, c27678p.f193669c) && Intrinsics.m151739e(this.f193670d, c27678p.f193670d) && Intrinsics.m151739e(this.f193671e, c27678p.f193671e) && Intrinsics.m151739e(this.f193672f, c27678p.f193672f) && this.f193673g == c27678p.f193673g && this.f193674h == c27678p.f193674h && this.f193675i == c27678p.f193675i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v14, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12, types: [int] */
    /* JADX WARN: Type inference failed for: r1v14, types: [int] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v21 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final int hashCode() {
        int i3 = this.f193667a * 31;
        String str = this.f193668b;
        int iHashCode = (i3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f193669c;
        int iHashCode2 = (this.f193671e.hashCode() + ((this.f193670d.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31)) * 31;
        CharSequence charSequence = this.f193672f;
        int iHashCode3 = (iHashCode2 + (charSequence != null ? charSequence.hashCode() : 0)) * 31;
        boolean z2 = this.f193673g;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i4 = (iHashCode3 + r2) * 31;
        boolean z3 = this.f193674h;
        ?? r3 = z3;
        if (z3) {
            r3 = 1;
        }
        int i5 = (i4 + r3) * 31;
        boolean z4 = this.f193675i;
        return i5 + (z4 ? 1 : z4);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PaymentOptionListItem(optionId=");
        sb.append(this.f193667a);
        sb.append(", instrumentId=");
        sb.append(this.f193668b);
        sb.append(", urlLogo=");
        sb.append(this.f193669c);
        sb.append(", logo=");
        sb.append(this.f193670d);
        sb.append(", title=");
        sb.append((Object) this.f193671e);
        sb.append(", additionalInfo=");
        sb.append((Object) this.f193672f);
        sb.append(", canLogout=");
        sb.append(this.f193673g);
        sb.append(", hasOptions=");
        sb.append(this.f193674h);
        sb.append(", isWalletLinked=");
        return C0225w.m145a(sb, this.f193675i, ')');
    }
}
