package com.yandex.mobile.ads.impl;

import com.monetization.ads.video.parser.vmap.configurator.AdBreakParameters;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.i2 */
/* JADX INFO: loaded from: classes5.dex */
public final class C21764i2 implements k82 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21719h8 f153429a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private final String f153430b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final wx1 f153431c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final List<String> f153432d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final Map<String, List<String>> f153433e;

    /* JADX INFO: renamed from: f */
    @Nullable
    private AdBreakParameters f153434f;

    public C21764i2(@NotNull C21719h8 adSource, @Nullable String str, @NotNull wx1 timeOffset, @NotNull List breakTypes, @NotNull ArrayList extensions, @NotNull HashMap trackingEvents) {
        Intrinsics.m151744j(adSource, "adSource");
        Intrinsics.m151744j(timeOffset, "timeOffset");
        Intrinsics.m151744j(breakTypes, "breakTypes");
        Intrinsics.m151744j(extensions, "extensions");
        Intrinsics.m151744j(trackingEvents, "trackingEvents");
        this.f153429a = adSource;
        this.f153430b = str;
        this.f153431c = timeOffset;
        this.f153432d = breakTypes;
        this.f153433e = trackingEvents;
    }

    @Override // com.yandex.mobile.ads.impl.k82
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, List<String>> mo136078a() {
        return this.f153433e;
    }

    /* JADX INFO: renamed from: a */
    public final void m137183a(@Nullable AdBreakParameters adBreakParameters) {
        this.f153434f = adBreakParameters;
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final C21719h8 m137184b() {
        return this.f153429a;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m137185c() {
        return this.f153430b;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public final List<String> m137186d() {
        return this.f153432d;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final AdBreakParameters m137187e() {
        return this.f153434f;
    }

    @NotNull
    /* JADX INFO: renamed from: f */
    public final wx1 m137188f() {
        return this.f153431c;
    }
}
