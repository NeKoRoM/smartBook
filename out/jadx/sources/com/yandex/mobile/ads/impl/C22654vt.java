package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vt */
/* JADX INFO: loaded from: classes.dex */
public final class C22654vt {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f160292a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f160293b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f160294c;

    public C22654vt(@NotNull String name, @NotNull String format, @NotNull String adUnitId) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(format, "format");
        Intrinsics.m151744j(adUnitId, "adUnitId");
        this.f160292a = name;
        this.f160293b = format;
        this.f160294c = adUnitId;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m142240a() {
        return this.f160294c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m142241b() {
        return this.f160293b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m142242c() {
        return this.f160292a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22654vt)) {
            return false;
        }
        C22654vt c22654vt = (C22654vt) obj;
        return Intrinsics.m151739e(this.f160292a, c22654vt.f160292a) && Intrinsics.m151739e(this.f160293b, c22654vt.f160293b) && Intrinsics.m151739e(this.f160294c, c22654vt.f160294c);
    }

    public final int hashCode() {
        return this.f160294c.hashCode() + C22159o3.m139341a(this.f160293b, this.f160292a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdUnitData(name=" + this.f160292a + ", format=" + this.f160293b + ", adUnitId=" + this.f160294c + ")";
    }
}
