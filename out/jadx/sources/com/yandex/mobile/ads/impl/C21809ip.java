package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ip */
/* JADX INFO: loaded from: classes10.dex */
public final class C21809ip {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final wp1 f153879a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final InterfaceC22848yn f153880b;

    public C21809ip(@NotNull wp1 sdkSettings, @NotNull InterfaceC22848yn cmpSettings) {
        Intrinsics.m151744j(sdkSettings, "sdkSettings");
        Intrinsics.m151744j(cmpSettings, "cmpSettings");
        this.f153879a = sdkSettings;
        this.f153880b = cmpSettings;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final C22091mu m137560a() {
        String strMo134041c;
        String strMo134038a;
        boolean zM142495d = this.f153879a.m142495d();
        Boolean boolM142498f = this.f153879a.m142498f();
        Boolean boolM142503j = this.f153879a.m142503j();
        String strMo134040b = this.f153880b.mo134040b();
        return new C22091mu(zM142495d, boolM142498f, boolM142503j, ((strMo134040b == null || StringsKt.m158041n0(strMo134040b)) && ((strMo134041c = this.f153880b.mo134041c()) == null || StringsKt.m158041n0(strMo134041c)) && ((strMo134038a = this.f153880b.mo134038a()) == null || StringsKt.m158041n0(strMo134038a))) ? false : true);
    }
}
