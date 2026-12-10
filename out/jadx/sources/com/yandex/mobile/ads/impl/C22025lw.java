package com.yandex.mobile.ads.impl;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.lw */
/* JADX INFO: loaded from: classes6.dex */
final class C22025lw extends Lambda implements Function0<Long> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C22093mw f155241b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C22025lw(C22093mw c22093mw) {
        super(0);
        this.f155241b = c22093mw;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Long.valueOf(this.f155241b.f155725a.toMillis(C22093mw.m138994a(this.f155241b)));
    }
}
