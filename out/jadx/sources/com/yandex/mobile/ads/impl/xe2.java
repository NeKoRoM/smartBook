package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.rewarded.RewardedAdEventListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@SourceDebugExtension
public final class xe2 implements InterfaceC22578ur {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final RewardedAdEventListener f160864a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xe2$a */
    /* JADX INFO: loaded from: classes14.dex */
    static final class C22749a extends Lambda implements Function0<Unit> {
        C22749a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RewardedAdEventListener rewardedAdEventListener = xe2.this.f160864a;
            if (rewardedAdEventListener != null) {
                rewardedAdEventListener.onAdClicked();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xe2$b */
    /* JADX INFO: loaded from: classes3.dex */
    static final class C22750b extends Lambda implements Function0<Unit> {
        C22750b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RewardedAdEventListener rewardedAdEventListener = xe2.this.f160864a;
            if (rewardedAdEventListener != null) {
                rewardedAdEventListener.onAdDismissed();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xe2$c */
    static final class C22751c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ed2 f160868c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22751c(ed2 ed2Var) {
            super(0);
            this.f160868c = ed2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RewardedAdEventListener rewardedAdEventListener = xe2.this.f160864a;
            if (rewardedAdEventListener != null) {
                rewardedAdEventListener.onAdFailedToShow(this.f160868c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xe2$d */
    /* JADX INFO: loaded from: classes13.dex */
    static final class C22752d extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ td2 f160870c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22752d(td2 td2Var) {
            super(0);
            this.f160870c = td2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RewardedAdEventListener rewardedAdEventListener = xe2.this.f160864a;
            if (rewardedAdEventListener != null) {
                rewardedAdEventListener.onAdImpression(this.f160870c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xe2$e */
    /* JADX INFO: loaded from: classes.dex */
    static final class C22753e extends Lambda implements Function0<Unit> {
        C22753e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RewardedAdEventListener rewardedAdEventListener = xe2.this.f160864a;
            if (rewardedAdEventListener != null) {
                rewardedAdEventListener.onAdShown();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xe2$f */
    /* JADX INFO: loaded from: classes7.dex */
    static final class C22754f extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ve2 f160873c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22754f(ve2 ve2Var) {
            super(0);
            this.f160873c = ve2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RewardedAdEventListener rewardedAdEventListener = xe2.this.f160864a;
            if (rewardedAdEventListener != null) {
                rewardedAdEventListener.onRewarded(this.f160873c);
            }
            return Unit.f175455a;
        }
    }

    public xe2(@Nullable RewardedAdEventListener rewardedAdEventListener) {
        this.f160864a = rewardedAdEventListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22578ur
    /* JADX INFO: renamed from: a */
    public final void mo141665a(@Nullable AdImpressionData adImpressionData) {
        new CallbackStackTraceMarker(new C22752d(adImpressionData != null ? new td2(adImpressionData) : null));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22578ur
    /* JADX INFO: renamed from: a */
    public final void mo141666a(@NotNull hl1 reward) {
        Intrinsics.m151744j(reward, "reward");
        new CallbackStackTraceMarker(new C22754f(new ve2(reward)));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22578ur
    /* JADX INFO: renamed from: a */
    public final void mo141667a(@NotNull qr1 adError) {
        Intrinsics.m151744j(adError, "adError");
        new CallbackStackTraceMarker(new C22751c(new ed2(adError.m140139a())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22578ur
    public final void onAdClicked() {
        new CallbackStackTraceMarker(new C22749a());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22578ur
    public final void onAdDismissed() {
        new CallbackStackTraceMarker(new C22750b());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22578ur
    public final void onAdShown() {
        new CallbackStackTraceMarker(new C22753e());
    }
}
