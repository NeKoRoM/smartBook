package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.q0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C27408q0 {

    /* JADX INFO: renamed from: a */
    public final boolean f192795a;

    /* JADX INFO: renamed from: b */
    public final boolean f192796b;

    /* JADX INFO: renamed from: c */
    public final String f192797c;

    public C27408q0(boolean z2, boolean z3, String str) {
        this.f192795a = z2;
        this.f192796b = z3;
        this.f192797c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27408q0)) {
            return false;
        }
        C27408q0 c27408q0 = (C27408q0) obj;
        return this.f192795a == c27408q0.f192795a && this.f192796b == c27408q0.f192796b && Intrinsics.m151739e(this.f192797c, c27408q0.f192797c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public final int hashCode() {
        boolean z2 = this.f192795a;
        ?? r2 = z2;
        if (z2) {
            r2 = 1;
        }
        int i3 = r2 * 31;
        boolean z3 = this.f192796b;
        int i4 = (i3 + (z3 ? 1 : z3)) * 31;
        String str = this.f192797c;
        return i4 + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShopProperties(isSafeDeal=");
        sb.append(this.f192795a);
        sb.append(", isMarketplace=");
        sb.append(this.f192796b);
        sb.append(", agentSchemeData=");
        return C0245y.m153a(sb, this.f192797c, ')');
    }
}
