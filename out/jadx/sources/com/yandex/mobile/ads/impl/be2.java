package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.instream.InstreamAdLoadListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes10.dex */
public final class be2 implements InterfaceC22709wq {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InstreamAdLoadListener f150362a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.be2$a */
    static final class C21335a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f150364c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21335a(String str) {
            super(0);
            this.f150364c = str;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            be2.this.f150362a.onInstreamAdFailedToLoad(this.f150364c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.be2$b */
    /* JADX INFO: loaded from: classes3.dex */
    static final class C21336b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ vd2 f150366c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21336b(vd2 vd2Var) {
            super(0);
            this.f150366c = vd2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            be2.this.f150362a.onInstreamAdLoaded(this.f150366c);
            return Unit.f175455a;
        }
    }

    public be2(@NotNull InstreamAdLoadListener yandexAdLoadListener) {
        Intrinsics.m151744j(yandexAdLoadListener, "yandexAdLoadListener");
        this.f150362a = yandexAdLoadListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22709wq
    /* JADX INFO: renamed from: a */
    public final void mo134399a(@NotNull C22458sq instreamAd) {
        Intrinsics.m151744j(instreamAd, "instreamAd");
        new CallbackStackTraceMarker(new C21336b(new vd2(instreamAd)));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22709wq
    public final void onInstreamAdFailedToLoad(@NotNull String reason) {
        Intrinsics.m151744j(reason, "reason");
        new CallbackStackTraceMarker(new C21335a(reason));
    }
}
