package com.yandex.metrica.identifiers.impl;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.f */
/* JADX INFO: loaded from: classes13.dex */
public final class C19824f {

    /* JADX INFO: renamed from: a */
    private final String f144758a;

    /* JADX INFO: renamed from: b */
    private final String f144759b;

    /* JADX INFO: renamed from: c */
    private final Boolean f144760c;

    public C19824f(String provider, String str, Boolean bool) {
        Intrinsics.m151744j(provider, "provider");
        this.f144758a = provider;
        this.f144759b = str;
        this.f144760c = bool;
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m129998a() {
        Bundle bundle = new Bundle();
        bundle.putString("com.yandex.metrica.identifiers.extra.PROVIDER", this.f144758a);
        bundle.putString("com.yandex.metrica.identifiers.extra.ID", this.f144759b);
        Boolean bool = this.f144760c;
        if (bool != null) {
            bundle.putBoolean("com.yandex.metrica.identifiers.extra.LIMITED", bool.booleanValue());
        }
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19824f)) {
            return false;
        }
        C19824f c19824f = (C19824f) obj;
        return Intrinsics.m151739e(this.f144758a, c19824f.f144758a) && Intrinsics.m151739e(this.f144759b, c19824f.f144759b) && Intrinsics.m151739e(this.f144760c, c19824f.f144760c);
    }

    public int hashCode() {
        String str = this.f144758a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.f144759b;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Boolean bool = this.f144760c;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "AdsIdInfo(provider=" + this.f144758a + ", advId=" + this.f144759b + ", limitedAdTracking=" + this.f144760c + ")";
    }
}
