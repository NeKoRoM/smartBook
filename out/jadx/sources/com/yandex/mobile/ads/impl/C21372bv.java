package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bv */
/* JADX INFO: loaded from: classes7.dex */
public final class C21372bv {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f150648a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f150649b;

    public C21372bv(@NotNull String name, @NotNull String value) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(value, "value");
        this.f150648a = name;
        this.f150649b = value;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m134625a() {
        return this.f150648a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m134626b() {
        return this.f150649b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21372bv)) {
            return false;
        }
        C21372bv c21372bv = (C21372bv) obj;
        return Intrinsics.m151739e(this.f150648a, c21372bv.f150648a) && Intrinsics.m151739e(this.f150649b, c21372bv.f150649b);
    }

    public final int hashCode() {
        return this.f150649b.hashCode() + (this.f150648a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelMediationAdapterParameterData(name=" + this.f150648a + ", value=" + this.f150649b + ")";
    }
}
