package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes2.dex */
public final class k90 implements rw0, sw0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Context f154550a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21976l7<String> f154551b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22296q7 f154552c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final in1 f154553d;

    public k90(@NotNull Context context, @NotNull C21645g3 adConfiguration, @NotNull C21976l7<String> adResponse, @NotNull C22296q7 adResultReceiver) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adResultReceiver, "adResultReceiver");
        this.f154550a = context;
        this.f154551b = adResponse;
        this.f154552c = adResultReceiver;
        this.f154553d = new in1(adConfiguration);
    }

    @Override // com.yandex.mobile.ads.impl.sw0
    /* JADX INFO: renamed from: a */
    public final void mo138105a() {
        this.f154553d.m137554b(this.f154550a, this.f154551b);
        this.f154552c.mo134130a(13, null);
    }

    @Override // com.yandex.mobile.ads.impl.rw0
    /* JADX INFO: renamed from: b */
    public final void mo135450b() {
        this.f154552c.mo134130a(15, null);
    }

    @Override // com.yandex.mobile.ads.impl.rw0
    /* JADX INFO: renamed from: e */
    public final void mo135455e() {
        this.f154552c.mo134130a(14, null);
    }
}
