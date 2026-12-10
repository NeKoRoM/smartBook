package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.common.AdRequestError;
import com.yandex.mobile.ads.nativeads.C22920e;
import com.yandex.mobile.ads.nativeads.NativeAdLoadListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
public final class pe2 implements InterfaceC21812ir {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final NativeAdLoadListener f156693a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pe2$a */
    static final class C22240a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AdRequestError f156695c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22240a(AdRequestError adRequestError) {
            super(0);
            this.f156695c = adRequestError;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            pe2.this.f156693a.onAdFailedToLoad(this.f156695c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pe2$b */
    /* JADX INFO: loaded from: classes3.dex */
    static final class C22241b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C22920e f156697c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22241b(C22920e c22920e) {
            super(0);
            this.f156697c = c22920e;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            pe2.this.f156693a.onAdLoaded(this.f156697c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.pe2$c */
    /* JADX INFO: loaded from: classes4.dex */
    static final class C22242c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C22920e f156699c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22242c(C22920e c22920e) {
            super(0);
            this.f156699c = c22920e;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            pe2.this.f156693a.onAdLoaded(this.f156699c);
            return Unit.f175455a;
        }
    }

    public pe2(@NotNull NativeAdLoadListener nativeAdLoadListener) {
        Intrinsics.m151744j(nativeAdLoadListener, "nativeAdLoadListener");
        this.f156693a = nativeAdLoadListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21812ir
    /* JADX INFO: renamed from: a */
    public final void mo137580a(@NotNull k11 nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        new CallbackStackTraceMarker(new C22241b(new C22920e(nativeAd)));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21812ir
    /* JADX INFO: renamed from: a */
    public final void mo137581a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        new CallbackStackTraceMarker(new C22240a(new AdRequestError(error.m139730b(), error.m139732d(), error.m139729a())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21812ir
    /* JADX INFO: renamed from: b */
    public final void mo137582b(@NotNull k11 nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        new CallbackStackTraceMarker(new C22242c(new C22920e(nativeAd)));
    }
}
