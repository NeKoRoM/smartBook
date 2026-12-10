package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class pe0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21785id f156688a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f156689b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ue0 f156690c;

    public pe0(@NotNull C21785id appMetricaIdentifiers, @NotNull String mauid, @NotNull ue0 identifiersType) {
        Intrinsics.m151744j(appMetricaIdentifiers, "appMetricaIdentifiers");
        Intrinsics.m151744j(mauid, "mauid");
        Intrinsics.m151744j(identifiersType, "identifiersType");
        this.f156688a = appMetricaIdentifiers;
        this.f156689b = mauid;
        this.f156690c = identifiersType;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21785id m139778a() {
        return this.f156688a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final ue0 m139779b() {
        return this.f156690c;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final String m139780c() {
        return this.f156689b;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pe0)) {
            return false;
        }
        pe0 pe0Var = (pe0) obj;
        return Intrinsics.m151739e(this.f156688a, pe0Var.f156688a) && Intrinsics.m151739e(this.f156689b, pe0Var.f156689b) && this.f156690c == pe0Var.f156690c;
    }

    public final int hashCode() {
        return this.f156690c.hashCode() + C22159o3.m139341a(this.f156689b, this.f156688a.hashCode() * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "Identifiers(appMetricaIdentifiers=" + this.f156688a + ", mauid=" + this.f156689b + ", identifiersType=" + this.f156690c + ")";
    }
}
