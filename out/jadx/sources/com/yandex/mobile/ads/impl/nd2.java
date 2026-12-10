package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.appopenad.AppOpenAdLoadListener;
import com.yandex.mobile.ads.common.AdRequestError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class nd2 implements InterfaceC21950kq {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final AppOpenAdLoadListener f155877a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nd2$a */
    /* JADX INFO: loaded from: classes11.dex */
    static final class C22124a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AdRequestError f155879c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22124a(AdRequestError adRequestError) {
            super(0);
            this.f155879c = adRequestError;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AppOpenAdLoadListener appOpenAdLoadListener = nd2.this.f155877a;
            if (appOpenAdLoadListener != null) {
                appOpenAdLoadListener.onAdFailedToLoad(this.f155879c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.nd2$b */
    /* JADX INFO: loaded from: classes14.dex */
    static final class C22125b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ld2 f155881c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22125b(ld2 ld2Var) {
            super(0);
            this.f155881c = ld2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AppOpenAdLoadListener appOpenAdLoadListener = nd2.this.f155877a;
            if (appOpenAdLoadListener != null) {
                appOpenAdLoadListener.onAdLoaded(this.f155881c);
            }
            return Unit.f175455a;
        }
    }

    public nd2(@Nullable AppOpenAdLoadListener appOpenAdLoadListener) {
        this.f155877a = appOpenAdLoadListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21950kq
    /* JADX INFO: renamed from: a */
    public final void mo135492a(@NotNull InterfaceC21811iq appOpenAd) {
        Intrinsics.m151744j(appOpenAd, "appOpenAd");
        new CallbackStackTraceMarker(new C22125b(new ld2(appOpenAd, new fd2())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21950kq
    /* JADX INFO: renamed from: a */
    public final void mo135493a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        Intrinsics.m151744j(error, "error");
        new CallbackStackTraceMarker(new C22124a(new AdRequestError(error.m139730b(), error.m139732d(), error.m139729a())));
    }
}
