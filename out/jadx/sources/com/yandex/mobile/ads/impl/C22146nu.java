package com.yandex.mobile.ads.impl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nu */
/* JADX INFO: loaded from: classes7.dex */
public final class C22146nu {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21885ju f156020a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21956kv f156021b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22462st f156022c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21627fu f156023d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22091mu f156024e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22522tu f156025f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final List<C22521tt> f156026g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final List<C21751hu> f156027h;

    public C22146nu(@NotNull C21885ju appData, @NotNull C21956kv sdkData, @NotNull C22462st networkSettingsData, @NotNull C21627fu adaptersData, @NotNull C22091mu consentsData, @NotNull C22522tu debugErrorIndicatorData, @NotNull List<C22521tt> adUnits, @NotNull List<C21751hu> alerts) {
        Intrinsics.m151744j(appData, "appData");
        Intrinsics.m151744j(sdkData, "sdkData");
        Intrinsics.m151744j(networkSettingsData, "networkSettingsData");
        Intrinsics.m151744j(adaptersData, "adaptersData");
        Intrinsics.m151744j(consentsData, "consentsData");
        Intrinsics.m151744j(debugErrorIndicatorData, "debugErrorIndicatorData");
        Intrinsics.m151744j(adUnits, "adUnits");
        Intrinsics.m151744j(alerts, "alerts");
        this.f156020a = appData;
        this.f156021b = sdkData;
        this.f156022c = networkSettingsData;
        this.f156023d = adaptersData;
        this.f156024e = consentsData;
        this.f156025f = debugErrorIndicatorData;
        this.f156026g = adUnits;
        this.f156027h = alerts;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final List<C22521tt> m139231a() {
        return this.f156026g;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C21627fu m139232b() {
        return this.f156023d;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<C21751hu> m139233c() {
        return this.f156027h;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final C21885ju m139234d() {
        return this.f156020a;
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public final C22091mu m139235e() {
        return this.f156024e;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C22146nu)) {
            return false;
        }
        C22146nu c22146nu = (C22146nu) obj;
        return Intrinsics.m151739e(this.f156020a, c22146nu.f156020a) && Intrinsics.m151739e(this.f156021b, c22146nu.f156021b) && Intrinsics.m151739e(this.f156022c, c22146nu.f156022c) && Intrinsics.m151739e(this.f156023d, c22146nu.f156023d) && Intrinsics.m151739e(this.f156024e, c22146nu.f156024e) && Intrinsics.m151739e(this.f156025f, c22146nu.f156025f) && Intrinsics.m151739e(this.f156026g, c22146nu.f156026g) && Intrinsics.m151739e(this.f156027h, c22146nu.f156027h);
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final C22522tu m139236f() {
        return this.f156025f;
    }

    @NotNull
    /* JADX INFO: renamed from: g */
    public final C22462st m139237g() {
        return this.f156022c;
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final C21956kv m139238h() {
        return this.f156021b;
    }

    public final int hashCode() {
        return this.f156027h.hashCode() + C22677w8.m142350a(this.f156026g, (this.f156025f.hashCode() + ((this.f156024e.hashCode() + ((this.f156023d.hashCode() + ((this.f156022c.hashCode() + ((this.f156021b.hashCode() + (this.f156020a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31, 31);
    }

    @NotNull
    public final String toString() {
        return "DebugPanelData(appData=" + this.f156020a + ", sdkData=" + this.f156021b + ", networkSettingsData=" + this.f156022c + ", adaptersData=" + this.f156023d + ", consentsData=" + this.f156024e + ", debugErrorIndicatorData=" + this.f156025f + ", adUnits=" + this.f156026g + ", alerts=" + this.f156027h + ")";
    }
}
