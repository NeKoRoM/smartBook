package com.yandex.mobile.ads.impl;

import com.monetization.ads.video.parser.vmap.configurator.AdBreakParameters;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.x6 */
/* JADX INFO: loaded from: classes8.dex */
public final class C22732x6 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21764i2 f160782a;

    public C22732x6(@NotNull C21764i2 adBreak) {
        Intrinsics.m151744j(adBreak, "adBreak");
        this.f160782a = adBreak;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22301q8 m142664a() {
        return this.f160782a.m137184b().m136912a();
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public final String m142665b() {
        AdBreakParameters adBreakParametersM137187e = this.f160782a.m137187e();
        if (adBreakParametersM137187e != null) {
            return adBreakParametersM137187e.getF127832c();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public final String m142666c() {
        return this.f160782a.m137184b().m136913b();
    }

    @Nullable
    /* JADX INFO: renamed from: d */
    public final String m142667d() {
        AdBreakParameters adBreakParametersM137187e = this.f160782a.m137187e();
        if (adBreakParametersM137187e != null) {
            return adBreakParametersM137187e.getF127831b();
        }
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final String m142668e() {
        AdBreakParameters adBreakParametersM137187e = this.f160782a.m137187e();
        if (adBreakParametersM137187e != null) {
            return adBreakParametersM137187e.getF127833d();
        }
        return null;
    }
}
