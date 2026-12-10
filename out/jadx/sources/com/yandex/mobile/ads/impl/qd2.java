package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.common.BidderTokenLoadListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class qd2 implements InterfaceC22204oq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final BidderTokenLoadListener f157265a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.qd2$a */
    /* JADX INFO: loaded from: classes5.dex */
    static final class C22312a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f157267c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22312a(String str) {
            super(0);
            this.f157267c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            qd2.this.f157265a.onBidderTokenLoaded(this.f157267c);
            return Unit.f175455a;
        }
    }

    public qd2(@NotNull BidderTokenLoadListener bidderTokenLoadListener) {
        Intrinsics.m151744j(bidderTokenLoadListener, "bidderTokenLoadListener");
        this.f157265a = bidderTokenLoadListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22204oq
    /* JADX INFO: renamed from: a */
    public final void mo139522a() {
        Intrinsics.m151744j("Cannot load bidder token. Token generation failed", "failureReason");
        new CallbackStackTraceMarker(new pd2(this));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22204oq
    public final void onBidderTokenLoaded(@NotNull String bidderToken) {
        Intrinsics.m151744j(bidderToken, "bidderToken");
        new CallbackStackTraceMarker(new C22312a(bidderToken));
    }
}
