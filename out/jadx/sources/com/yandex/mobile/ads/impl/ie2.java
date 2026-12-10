package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.interstitial.InterstitialAdEventListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class ie2 implements InterfaceC21361br {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final InterstitialAdEventListener f153743a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ie2$a */
    static final class C21789a extends Lambda implements Function0<Unit> {
        C21789a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            InterstitialAdEventListener interstitialAdEventListener = ie2.this.f153743a;
            if (interstitialAdEventListener != null) {
                interstitialAdEventListener.onAdClicked();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ie2$b */
    static final class C21790b extends Lambda implements Function0<Unit> {
        C21790b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            InterstitialAdEventListener interstitialAdEventListener = ie2.this.f153743a;
            if (interstitialAdEventListener != null) {
                interstitialAdEventListener.onAdDismissed();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ie2$c */
    /* JADX INFO: loaded from: classes8.dex */
    static final class C21791c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ed2 f153747c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21791c(ed2 ed2Var) {
            super(0);
            this.f153747c = ed2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            InterstitialAdEventListener interstitialAdEventListener = ie2.this.f153743a;
            if (interstitialAdEventListener != null) {
                interstitialAdEventListener.onAdFailedToShow(this.f153747c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ie2$d */
    /* JADX INFO: loaded from: classes5.dex */
    static final class C21792d extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ td2 f153749c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21792d(td2 td2Var) {
            super(0);
            this.f153749c = td2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            InterstitialAdEventListener interstitialAdEventListener = ie2.this.f153743a;
            if (interstitialAdEventListener != null) {
                interstitialAdEventListener.onAdImpression(this.f153749c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ie2$e */
    /* JADX INFO: loaded from: classes9.dex */
    static final class C21793e extends Lambda implements Function0<Unit> {
        C21793e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            InterstitialAdEventListener interstitialAdEventListener = ie2.this.f153743a;
            if (interstitialAdEventListener != null) {
                interstitialAdEventListener.onAdShown();
            }
            return Unit.f175455a;
        }
    }

    public ie2(@Nullable InterstitialAdEventListener interstitialAdEventListener) {
        this.f153743a = interstitialAdEventListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21361br
    /* JADX INFO: renamed from: a */
    public final void mo134562a(@Nullable AdImpressionData adImpressionData) {
        new CallbackStackTraceMarker(new C21792d(adImpressionData != null ? new td2(adImpressionData) : null));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21361br
    /* JADX INFO: renamed from: a */
    public final void mo134563a(@NotNull qr1 adError) {
        Intrinsics.m151744j(adError, "adError");
        new CallbackStackTraceMarker(new C21791c(new ed2(adError.m140139a())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21361br
    public final void onAdClicked() {
        new CallbackStackTraceMarker(new C21789a());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21361br
    public final void onAdDismissed() {
        new CallbackStackTraceMarker(new C21790b());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21361br
    public final void onAdShown() {
        new CallbackStackTraceMarker(new C21793e());
    }
}
