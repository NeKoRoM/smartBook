package com.yandex.metrica.identifiers.impl;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.yandex.metrica.identifiers.impl.g */
/* JADX INFO: loaded from: classes3.dex */
public final class C19825g {

    /* JADX INFO: renamed from: a */
    private final EnumC19830l f144761a;

    /* JADX INFO: renamed from: b */
    private final C19824f f144762b;

    /* JADX INFO: renamed from: c */
    private final String f144763c;

    public C19825g(EnumC19830l status, C19824f c19824f, String str) {
        Intrinsics.m151744j(status, "status");
        this.f144761a = status;
        this.f144762b = c19824f;
        this.f144763c = str;
    }

    public /* synthetic */ C19825g(EnumC19830l enumC19830l, C19824f c19824f, String str, int i3) {
        this(enumC19830l, (i3 & 2) != 0 ? null : c19824f, (i3 & 4) != 0 ? null : str);
    }

    /* JADX INFO: renamed from: a */
    public final Bundle m129999a() {
        Bundle bundle = new Bundle();
        C19824f c19824f = this.f144762b;
        if (c19824f != null) {
            bundle.putBundle("com.yandex.metrica.identifiers.extra.TRACKING_INFO", c19824f.m129998a());
        }
        bundle.putString("com.yandex.metrica.identifiers.extra.STATUS", this.f144761a.m130002a());
        bundle.putString("com.yandex.metrica.identifiers.extra.ERROR_MESSAGE", this.f144763c);
        return bundle;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19825g)) {
            return false;
        }
        C19825g c19825g = (C19825g) obj;
        return Intrinsics.m151739e(this.f144761a, c19825g.f144761a) && Intrinsics.m151739e(this.f144762b, c19825g.f144762b) && Intrinsics.m151739e(this.f144763c, c19825g.f144763c);
    }

    public int hashCode() {
        EnumC19830l enumC19830l = this.f144761a;
        int iHashCode = (enumC19830l != null ? enumC19830l.hashCode() : 0) * 31;
        C19824f c19824f = this.f144762b;
        int iHashCode2 = (iHashCode + (c19824f != null ? c19824f.hashCode() : 0)) * 31;
        String str = this.f144763c;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "AdsIdResult(status=" + this.f144761a + ", adsIdInfo=" + this.f144762b + ", errorExplanation=" + this.f144763c + ")";
    }
}
