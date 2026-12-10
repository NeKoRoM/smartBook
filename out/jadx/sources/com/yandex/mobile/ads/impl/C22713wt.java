package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wt */
/* JADX INFO: loaded from: classes10.dex */
public final class C22713wt {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final String f160639a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final String f160640b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final String f160641c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22907zt f160642d;

    public C22713wt(@NotNull String name, @NotNull String format, @NotNull String adUnitId, @NotNull C22907zt mediation) {
        Intrinsics.m151744j(name, "name");
        Intrinsics.m151744j(format, "format");
        Intrinsics.m151744j(adUnitId, "adUnitId");
        Intrinsics.m151744j(mediation, "mediation");
        this.f160639a = name;
        this.f160640b = format;
        this.f160641c = adUnitId;
        this.f160642d = mediation;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m142555a() {
        return this.f160641c;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final String m142556b() {
        return this.f160640b;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C22907zt m142557c() {
        return this.f160642d;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final String m142558d() {
        return this.f160639a;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22713wt)) {
            return false;
        }
        C22713wt c22713wt = (C22713wt) obj;
        return Intrinsics.m151739e(this.f160639a, c22713wt.f160639a) && Intrinsics.m151739e(this.f160640b, c22713wt.f160640b) && Intrinsics.m151739e(this.f160641c, c22713wt.f160641c) && Intrinsics.m151739e(this.f160642d, c22713wt.f160642d);
    }

    public final int hashCode() {
        return this.f160642d.hashCode() + C22159o3.m139341a(this.f160641c, C22159o3.m139341a(this.f160640b, this.f160639a.hashCode() * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelAdUnitFullData(name=" + this.f160639a + ", format=" + this.f160640b + ", adUnitId=" + this.f160641c + ", mediation=" + this.f160642d + ")";
    }
}
