package ru.yoomoney.sdk.kassa.payments.utils;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.utils.d */
/* JADX INFO: loaded from: classes12.dex */
public final class C27869d {

    /* JADX INFO: renamed from: a */
    public final String f194147a;

    /* JADX INFO: renamed from: b */
    public final String f194148b;

    public C27869d(String ruName, String enName) {
        Intrinsics.m151744j(ruName, "ruName");
        Intrinsics.m151744j(enName, "enName");
        this.f194147a = ruName;
        this.f194148b = enName;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C27869d)) {
            return false;
        }
        C27869d c27869d = (C27869d) obj;
        return Intrinsics.m151739e(this.f194147a, c27869d.f194147a) && Intrinsics.m151739e(this.f194148b, c27869d.f194148b);
    }

    public final int hashCode() {
        return this.f194148b.hashCode() + (this.f194147a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BankName(ruName=");
        sb.append(this.f194147a);
        sb.append(", enName=");
        return C0245y.m153a(sb, this.f194148b, ')');
    }
}
