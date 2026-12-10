package com.yandex.mobile.ads.impl;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class yd1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f161400a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f161401b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private final Map<String, Object> f161402c;

    public yd1(@NotNull String packageName, @NotNull String url, @Nullable LinkedHashMap linkedHashMap) {
        Intrinsics.m151744j(packageName, "packageName");
        Intrinsics.m151744j(url, "url");
        this.f161400a = packageName;
        this.f161401b = url;
        this.f161402c = linkedHashMap;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m143180a() {
        return this.f161402c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m143181b() {
        return this.f161400a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m143182c() {
        return this.f161401b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd1)) {
            return false;
        }
        yd1 yd1Var = (yd1) obj;
        return Intrinsics.m151739e(this.f161400a, yd1Var.f161400a) && Intrinsics.m151739e(this.f161401b, yd1Var.f161401b) && Intrinsics.m151739e(this.f161402c, yd1Var.f161402c);
    }

    public final int hashCode() {
        int iM139341a = C22159o3.m139341a(this.f161401b, this.f161400a.hashCode() * 31, 31);
        Map<String, Object> map = this.f161402c;
        return iM139341a + (map == null ? 0 : map.hashCode());
    }

    @NotNull
    public final String toString() {
        return "PreferredPackage(packageName=" + this.f161400a + ", url=" + this.f161401b + ", extras=" + this.f161402c + ")";
    }
}
