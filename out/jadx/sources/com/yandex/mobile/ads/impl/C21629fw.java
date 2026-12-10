package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.fw */
/* JADX INFO: loaded from: classes10.dex */
public final class C21629fw implements InterfaceC22723x {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f152552a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f152553b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<yd1> f152554c;

    public C21629fw(@NotNull String actionType, @NotNull String fallbackUrl, @NotNull ArrayList preferredPackages) {
        Intrinsics.m151744j(actionType, "actionType");
        Intrinsics.m151744j(fallbackUrl, "fallbackUrl");
        Intrinsics.m151744j(preferredPackages, "preferredPackages");
        this.f152552a = actionType;
        this.f152553b = fallbackUrl;
        this.f152554c = preferredPackages;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22723x
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo134098a() {
        return this.f152552a;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m136469c() {
        return this.f152553b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<yd1> m136470d() {
        return this.f152554c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21629fw)) {
            return false;
        }
        C21629fw c21629fw = (C21629fw) obj;
        return Intrinsics.m151739e(this.f152552a, c21629fw.f152552a) && Intrinsics.m151739e(this.f152553b, c21629fw.f152553b) && Intrinsics.m151739e(this.f152554c, c21629fw.f152554c);
    }

    public final int hashCode() {
        return this.f152554c.hashCode() + C22159o3.m139341a(this.f152553b, this.f152552a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "DeeplinkAction(actionType=" + this.f152552a + ", fallbackUrl=" + this.f152553b + ", preferredPackages=" + this.f152554c + ")";
    }
}
