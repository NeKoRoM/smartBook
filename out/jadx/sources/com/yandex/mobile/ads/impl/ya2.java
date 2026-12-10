package com.yandex.mobile.ads.impl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public final class ya2 implements AbstractC22190oi.a<d71> {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final sj1<d71> f161349a = null;

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
    /* JADX INFO: renamed from: a */
    public final void mo133953a(@NotNull sa2 error) {
        b42 b42Var;
        Intrinsics.m151744j(error, "error");
        if (error.f158277b == null) {
            String message = error.getMessage();
            if (message == null) {
                message = "Ad request failed with network error";
            }
            b42Var = new b42(2, message);
        } else {
            Intrinsics.m151744j("Ping error", "description");
            b42Var = new b42(1, "Ping error");
        }
        sj1<d71> sj1Var = this.f161349a;
        if (sj1Var != null) {
            sj1Var.mo135243a(b42Var);
        }
    }

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
    /* JADX INFO: renamed from: a */
    public final void mo133680a(Object obj) {
        d71 response = (d71) obj;
        Intrinsics.m151744j(response, "response");
        sj1<d71> sj1Var = this.f161349a;
        if (sj1Var != null) {
            sj1Var.mo135244a(response);
        }
    }
}
