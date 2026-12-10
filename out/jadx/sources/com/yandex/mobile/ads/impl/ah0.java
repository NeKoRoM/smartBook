package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class ah0 implements AbstractC22190oi.a<C21503dv> {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Function1<C21503dv, Unit> f149944a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Function1<sa2, Unit> f149945b;

    /* JADX WARN: Multi-variable type inference failed */
    ah0(Function1<? super C21503dv, Unit> function1, Function1<? super sa2, Unit> function2) {
        this.f149944a = function1;
        this.f149945b = function2;
    }

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21938a
    /* JADX INFO: renamed from: a */
    public final void mo133953a(@NotNull sa2 error) {
        Intrinsics.m151744j(error, "error");
        this.f149945b.invoke(error);
    }

    @Override // com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
    /* JADX INFO: renamed from: a */
    public final void mo133680a(Object obj) {
        C21503dv response = (C21503dv) obj;
        Intrinsics.m151744j(response, "response");
        this.f149944a.invoke(response);
    }
}
