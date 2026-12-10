package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.uu */
/* JADX INFO: loaded from: classes9.dex */
public final class C22582uu {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<C21751hu> f159582a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21885ju f159583b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22022lv f159584c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C22462st f159585d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C21627fu f159586e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22091mu f159587f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final C22522tu f159588g;

    public C22582uu(@NotNull List<C21751hu> alertsData, @NotNull C21885ju appData, @NotNull C22022lv sdkIntegrationData, @NotNull C22462st adNetworkSettingsData, @NotNull C21627fu adaptersData, @NotNull C22091mu consentsData, @NotNull C22522tu debugErrorIndicatorData) {
        Intrinsics.m151744j(alertsData, "alertsData");
        Intrinsics.m151744j(appData, "appData");
        Intrinsics.m151744j(sdkIntegrationData, "sdkIntegrationData");
        Intrinsics.m151744j(adNetworkSettingsData, "adNetworkSettingsData");
        Intrinsics.m151744j(adaptersData, "adaptersData");
        Intrinsics.m151744j(consentsData, "consentsData");
        Intrinsics.m151744j(debugErrorIndicatorData, "debugErrorIndicatorData");
        this.f159582a = alertsData;
        this.f159583b = appData;
        this.f159584c = sdkIntegrationData;
        this.f159585d = adNetworkSettingsData;
        this.f159586e = adaptersData;
        this.f159587f = consentsData;
        this.f159588g = debugErrorIndicatorData;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22462st m141770a() {
        return this.f159585d;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C21627fu m141771b() {
        return this.f159586e;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final C21885ju m141772c() {
        return this.f159583b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final C22091mu m141773d() {
        return this.f159587f;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C22522tu m141774e() {
        return this.f159588g;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22582uu)) {
            return false;
        }
        C22582uu c22582uu = (C22582uu) obj;
        return Intrinsics.m151739e(this.f159582a, c22582uu.f159582a) && Intrinsics.m151739e(this.f159583b, c22582uu.f159583b) && Intrinsics.m151739e(this.f159584c, c22582uu.f159584c) && Intrinsics.m151739e(this.f159585d, c22582uu.f159585d) && Intrinsics.m151739e(this.f159586e, c22582uu.f159586e) && Intrinsics.m151739e(this.f159587f, c22582uu.f159587f) && Intrinsics.m151739e(this.f159588g, c22582uu.f159588g);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final C22022lv m141775f() {
        return this.f159584c;
    }

    public final int hashCode() {
        return this.f159588g.hashCode() + ((this.f159587f.hashCode() + ((this.f159586e.hashCode() + ((this.f159585d.hashCode() + ((this.f159584c.hashCode() + ((this.f159583b.hashCode() + (this.f159582a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelFeedData(alertsData=" + this.f159582a + ", appData=" + this.f159583b + ", sdkIntegrationData=" + this.f159584c + ", adNetworkSettingsData=" + this.f159585d + ", adaptersData=" + this.f159586e + ", consentsData=" + this.f159587f + ", debugErrorIndicatorData=" + this.f159588g + ")";
    }
}
