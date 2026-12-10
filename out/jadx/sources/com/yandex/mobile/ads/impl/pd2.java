package com.yandex.mobile.ads.impl;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes3.dex */
final class pd2 extends Lambda implements Function0<Unit> {

    /* JADX INFO: renamed from: b */
    final /* synthetic */ qd2 f156683b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ String f156684c = "Cannot load bidder token. Token generation failed";

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    pd2(qd2 qd2Var) {
        super(0);
        this.f156683b = qd2Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f156683b.f157265a.onBidderTokenFailedToLoad(this.f156684c);
        return Unit.f175455a;
    }
}
