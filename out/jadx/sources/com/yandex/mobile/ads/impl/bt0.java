package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class bt0 implements l01 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21370a f150635a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.bt0$a */
    public interface InterfaceC21370a {
        /* JADX INFO: renamed from: a */
        void mo134619a(@NotNull k01 k01Var);
    }

    public bt0(@NotNull InterfaceC21370a createEventControllerListener) {
        Intrinsics.m151744j(createEventControllerListener, "createEventControllerListener");
        this.f150635a = createEventControllerListener;
    }

    @Override // com.yandex.mobile.ads.impl.l01
    @NotNull
    /* JADX INFO: renamed from: a */
    public final k01 mo134618a(@NotNull Context context, @NotNull C21976l7 adResponse, @NotNull C21645g3 adConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adResponse, "adResponse");
        k01 k01Var = new k01(context, adConfiguration, adResponse);
        this.f150635a.mo134619a(k01Var);
        return k01Var;
    }
}
