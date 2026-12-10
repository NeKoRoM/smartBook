package io.appmetrica.analytics.identifiers.impl;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.appmetrica.analytics.identifiers.impl.a */
/* JADX INFO: loaded from: classes13.dex */
public final class C23308a {

    /* JADX INFO: renamed from: a */
    public final String f162908a;

    /* JADX INFO: renamed from: b */
    public final String f162909b;

    /* JADX INFO: renamed from: c */
    public final Boolean f162910c;

    public C23308a(String str, String str2, Boolean bool) {
        this.f162908a = str;
        this.f162909b = str2;
        this.f162910c = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23308a)) {
            return false;
        }
        C23308a c23308a = (C23308a) obj;
        return Intrinsics.m151739e(this.f162908a, c23308a.f162908a) && Intrinsics.m151739e(this.f162909b, c23308a.f162909b) && Intrinsics.m151739e(this.f162910c, c23308a.f162910c);
    }

    public final int hashCode() {
        int iHashCode = this.f162908a.hashCode() * 31;
        String str = this.f162909b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f162910c;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "AdvIdInfo(provider=" + this.f162908a + ", advId=" + this.f162909b + ", limitedAdTracking=" + this.f162910c + ')';
    }
}
