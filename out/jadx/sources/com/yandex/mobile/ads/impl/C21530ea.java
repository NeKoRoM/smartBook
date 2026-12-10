package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ea */
/* JADX INFO: loaded from: classes5.dex */
public final class C21530ea implements InterfaceC21547ei {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f151879a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f151880b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<String> f151881c;

    public C21530ea(@NotNull String actionType, @NotNull String adtuneUrl, @NotNull ArrayList trackingUrls) {
        Intrinsics.m151744j(actionType, "actionType");
        Intrinsics.m151744j(adtuneUrl, "adtuneUrl");
        Intrinsics.m151744j(trackingUrls, "trackingUrls");
        this.f151879a = actionType;
        this.f151880b = adtuneUrl;
        this.f151881c = trackingUrls;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22723x
    @NotNull
    /* JADX INFO: renamed from: a */
    public final String mo134098a() {
        return this.f151879a;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21547ei
    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<String> mo135734b() {
        return this.f151881c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m135735c() {
        return this.f151880b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21530ea)) {
            return false;
        }
        C21530ea c21530ea = (C21530ea) obj;
        return Intrinsics.m151739e(this.f151879a, c21530ea.f151879a) && Intrinsics.m151739e(this.f151880b, c21530ea.f151880b) && Intrinsics.m151739e(this.f151881c, c21530ea.f151881c);
    }

    public final int hashCode() {
        return this.f151881c.hashCode() + C22159o3.m139341a(this.f151880b, this.f151879a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "AdtuneAction(actionType=" + this.f151879a + ", adtuneUrl=" + this.f151880b + ", trackingUrls=" + this.f151881c + ")";
    }
}
