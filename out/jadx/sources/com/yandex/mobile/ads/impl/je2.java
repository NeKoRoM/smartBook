package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.common.AdRequestError;
import com.yandex.mobile.ads.interstitial.InterstitialAdLoadListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
public final class je2 implements InterfaceC21422cr {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final InterstitialAdLoadListener f154182a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.je2$a */
    /* JADX INFO: loaded from: classes9.dex */
    static final class C21865a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AdRequestError f154184c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21865a(AdRequestError adRequestError) {
            super(0);
            this.f154184c = adRequestError;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            InterstitialAdLoadListener interstitialAdLoadListener = je2.this.f154182a;
            if (interstitialAdLoadListener != null) {
                interstitialAdLoadListener.onAdFailedToLoad(this.f154184c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.je2$b */
    /* JADX INFO: loaded from: classes5.dex */
    static final class C21866b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ he2 f154186c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21866b(he2 he2Var) {
            super(0);
            this.f154186c = he2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            InterstitialAdLoadListener interstitialAdLoadListener = je2.this.f154182a;
            if (interstitialAdLoadListener != null) {
                interstitialAdLoadListener.onAdLoaded(this.f154186c);
            }
            return Unit.f175455a;
        }
    }

    public je2(@Nullable InterstitialAdLoadListener interstitialAdLoadListener) {
        this.f154182a = interstitialAdLoadListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21422cr
    /* JADX INFO: renamed from: a */
    public final void mo135009a(@NotNull InterfaceC21292ar interstitialAd) {
        Intrinsics.m151744j(interstitialAd, "interstitialAd");
        new CallbackStackTraceMarker(new C21866b(new he2(interstitialAd, new fd2())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21422cr
    /* JADX INFO: renamed from: a */
    public final void mo135010a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        Intrinsics.m151744j(error, "error");
        new CallbackStackTraceMarker(new C21865a(new AdRequestError(error.m139730b(), error.m139732d(), error.m139729a())));
    }
}
