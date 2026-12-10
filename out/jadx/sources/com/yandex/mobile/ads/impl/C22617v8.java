package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v8 */
/* JADX INFO: loaded from: classes12.dex */
public final class C22617v8 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final dz1 f159801a;

    public /* synthetic */ C22617v8() {
        this(new dz1());
    }

    @JvmOverloads
    public C22617v8(@NotNull dz1 trackingDataCreator) {
        Intrinsics.m151744j(trackingDataCreator, "trackingDataCreator");
        this.f159801a = trackingDataCreator;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final q61 m141939a(@NotNull fz0 nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        dz1 dz1Var = this.f159801a;
        List<kr1> listM136497h = nativeAd.m136497h();
        dz1Var.getClass();
        ArrayList arrayListM135619a = dz1.m135619a(listM136497h, null);
        dz1 dz1Var2 = this.f159801a;
        List<String> listM136495f = nativeAd.m136495f();
        dz1Var2.getClass();
        return new q61(nativeAd.m136491b(), arrayListM135619a, dz1.m135619a(listM136495f, null), nativeAd.m136489a(), nativeAd.m136492c());
    }
}
