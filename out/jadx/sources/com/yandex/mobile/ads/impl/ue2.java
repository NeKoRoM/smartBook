package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.common.AdRequestError;
import com.yandex.mobile.ads.nativeads.C22920e;
import com.yandex.mobile.ads.nativeads.InterfaceC22916a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
public final class ue2 implements InterfaceC21812ir {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC22916a f159188a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ue2$a */
    /* JADX INFO: loaded from: classes6.dex */
    static final class C22554a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AdRequestError f159190c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22554a(AdRequestError adRequestError) {
            super(0);
            this.f159190c = adRequestError;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ue2.this.f159188a.onAdFailedToLoad(this.f159190c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ue2$b */
    /* JADX INFO: loaded from: classes4.dex */
    static final class C22555b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C22920e f159192c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22555b(C22920e c22920e) {
            super(0);
            this.f159192c = c22920e;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ue2.this.f159188a.onAdLoaded(this.f159192c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ue2$c */
    /* JADX INFO: loaded from: classes11.dex */
    static final class C22556c extends Lambda implements Function0<Unit> {
        C22556c(C22920e c22920e) {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            ue2.this.f159188a.m143652a();
            return Unit.f175455a;
        }
    }

    public ue2(@NotNull InterfaceC22916a loadListener) {
        Intrinsics.m151744j(loadListener, "loadListener");
        this.f159188a = loadListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21812ir
    /* JADX INFO: renamed from: a */
    public final void mo137580a(@NotNull k11 nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        new CallbackStackTraceMarker(new C22555b(new C22920e(nativeAd)));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21812ir
    /* JADX INFO: renamed from: a */
    public final void mo137581a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        Intrinsics.m151744j(error, "error");
        new CallbackStackTraceMarker(new C22554a(new AdRequestError(error.m139730b(), error.m139732d(), error.m139729a())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21812ir
    /* JADX INFO: renamed from: b */
    public final void mo137582b(@NotNull k11 nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        new CallbackStackTraceMarker(new C22556c(new C22920e(nativeAd)));
    }
}
