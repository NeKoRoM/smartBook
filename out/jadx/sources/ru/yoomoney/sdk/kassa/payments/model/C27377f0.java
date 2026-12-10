package ru.yoomoney.sdk.kassa.payments.model;

import kotlin.jvm.internal.Intrinsics;
import p000a.C0245y;

/* JADX INFO: renamed from: ru.yoomoney.sdk.kassa.payments.model.f0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C27377f0 {

    /* JADX INFO: renamed from: a */
    public final String f192736a;

    public C27377f0(String str) {
        this.f192736a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C27377f0) && Intrinsics.m151739e(this.f192736a, ((C27377f0) obj).f192736a);
    }

    public final int hashCode() {
        String str = this.f192736a;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        return C0245y.m153a(new StringBuilder("ProfilingInfo(publicCardId="), this.f192736a, ')');
    }
}
