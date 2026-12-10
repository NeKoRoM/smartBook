package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zu */
/* JADX INFO: loaded from: classes4.dex */
public final class C22908zu {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21885ju f162023a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21956kv f162024b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final List<tu0> f162025c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22091mu f162026d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22522tu f162027e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private final C21296av f162028f;

    public C22908zu(@NotNull C21885ju appData, @NotNull C21956kv sdkData, @NotNull ArrayList mediationNetworksData, @NotNull C22091mu consentsData, @NotNull C22522tu debugErrorIndicatorData, @Nullable C21296av c21296av) {
        Intrinsics.m151744j(appData, "appData");
        Intrinsics.m151744j(sdkData, "sdkData");
        Intrinsics.m151744j(mediationNetworksData, "mediationNetworksData");
        Intrinsics.m151744j(consentsData, "consentsData");
        Intrinsics.m151744j(debugErrorIndicatorData, "debugErrorIndicatorData");
        this.f162023a = appData;
        this.f162024b = sdkData;
        this.f162025c = mediationNetworksData;
        this.f162026d = consentsData;
        this.f162027e = debugErrorIndicatorData;
        this.f162028f = c21296av;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C21885ju m143623a() {
        return this.f162023a;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C22091mu m143624b() {
        return this.f162026d;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C22522tu m143625c() {
        return this.f162027e;
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final C21296av m143626d() {
        return this.f162028f;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final List<tu0> m143627e() {
        return this.f162025c;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22908zu)) {
            return false;
        }
        C22908zu c22908zu = (C22908zu) obj;
        return Intrinsics.m151739e(this.f162023a, c22908zu.f162023a) && Intrinsics.m151739e(this.f162024b, c22908zu.f162024b) && Intrinsics.m151739e(this.f162025c, c22908zu.f162025c) && Intrinsics.m151739e(this.f162026d, c22908zu.f162026d) && Intrinsics.m151739e(this.f162027e, c22908zu.f162027e) && Intrinsics.m151739e(this.f162028f, c22908zu.f162028f);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final C21956kv m143628f() {
        return this.f162024b;
    }

    public final int hashCode() {
        int iHashCode = (this.f162027e.hashCode() + ((this.f162026d.hashCode() + C22677w8.m142350a(this.f162025c, (this.f162024b.hashCode() + (this.f162023a.hashCode() * 31)) * 31, 31)) * 31)) * 31;
        C21296av c21296av = this.f162028f;
        return iHashCode + (c21296av == null ? 0 : c21296av.hashCode());
    }

    @NotNull
    public final String toString() {
        return "DebugPanelLocalData(appData=" + this.f162023a + ", sdkData=" + this.f162024b + ", mediationNetworksData=" + this.f162025c + ", consentsData=" + this.f162026d + ", debugErrorIndicatorData=" + this.f162027e + ", logsData=" + this.f162028f + ")";
    }
}
