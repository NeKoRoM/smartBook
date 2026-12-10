package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0229w3;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.z */
/* JADX INFO: loaded from: classes8.dex */
public final class C27422z {

    /* JADX INFO: renamed from: a */
    public final PaymentMethodType f192821a;

    /* JADX INFO: renamed from: b */
    public final String f192822b;

    /* JADX INFO: renamed from: c */
    public final boolean f192823c;

    /* JADX INFO: renamed from: d */
    public final boolean f192824d;

    /* JADX INFO: renamed from: e */
    public final String f192825e;

    /* JADX INFO: renamed from: f */
    public final C27380h f192826f;

    public C27422z(PaymentMethodType type, String id, boolean z2, boolean z3, String str, C27380h c27380h) {
        Intrinsics.m151744j(type, "type");
        Intrinsics.m151744j(id, "id");
        this.f192821a = type;
        this.f192822b = id;
        this.f192823c = z2;
        this.f192824d = z3;
        this.f192825e = str;
        this.f192826f = c27380h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27422z)) {
            return false;
        }
        C27422z c27422z = (C27422z) obj;
        return this.f192821a == c27422z.f192821a && Intrinsics.m151739e(this.f192822b, c27422z.f192822b) && this.f192823c == c27422z.f192823c && this.f192824d == c27422z.f192824d && Intrinsics.m151739e(this.f192825e, c27422z.f192825e) && Intrinsics.m151739e(this.f192826f, c27422z.f192826f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    public final int hashCode() {
        int iM149a = C0229w3.m149a(this.f192822b, this.f192821a.hashCode() * 31, 31);
        boolean z2 = this.f192823c;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = (iM149a + r2) * 31;
        boolean z3 = this.f192824d;
        int i4 = (i3 + (z3 ? 1 : z3)) * 31;
        String str = this.f192825e;
        int iHashCode = (i4 + (str == null ? 0 : str.hashCode())) * 31;
        C27380h c27380h = this.f192826f;
        return iHashCode + (c27380h != null ? c27380h.hashCode() : 0);
    }

    public final String toString() {
        return "PaymentMethodBankCard(type=" + this.f192821a + ", id=" + this.f192822b + ", saved=" + this.f192823c + ", cscRequired=" + this.f192824d + ", title=" + this.f192825e + ", card=" + this.f192826f + ')';
    }
}
