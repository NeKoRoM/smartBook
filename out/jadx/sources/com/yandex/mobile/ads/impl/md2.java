package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.appopenad.AppOpenAdEventListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class md2 implements InterfaceC21881jq {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final AppOpenAdEventListener f155457a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.md2$a */
    /* JADX INFO: loaded from: classes11.dex */
    static final class C22056a extends Lambda implements Function0<Unit> {
        C22056a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AppOpenAdEventListener appOpenAdEventListener = md2.this.f155457a;
            if (appOpenAdEventListener != null) {
                appOpenAdEventListener.onAdClicked();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.md2$b */
    /* JADX INFO: loaded from: classes2.dex */
    static final class C22057b extends Lambda implements Function0<Unit> {
        C22057b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AppOpenAdEventListener appOpenAdEventListener = md2.this.f155457a;
            if (appOpenAdEventListener != null) {
                appOpenAdEventListener.onAdDismissed();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.md2$c */
    static final class C22058c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ed2 f155461c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22058c(ed2 ed2Var) {
            super(0);
            this.f155461c = ed2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AppOpenAdEventListener appOpenAdEventListener = md2.this.f155457a;
            if (appOpenAdEventListener != null) {
                appOpenAdEventListener.onAdFailedToShow(this.f155461c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.md2$d */
    /* JADX INFO: loaded from: classes11.dex */
    static final class C22059d extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ td2 f155463c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22059d(td2 td2Var) {
            super(0);
            this.f155463c = td2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AppOpenAdEventListener appOpenAdEventListener = md2.this.f155457a;
            if (appOpenAdEventListener != null) {
                appOpenAdEventListener.onAdImpression(this.f155463c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.md2$e */
    /* JADX INFO: loaded from: classes.dex */
    static final class C22060e extends Lambda implements Function0<Unit> {
        C22060e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            AppOpenAdEventListener appOpenAdEventListener = md2.this.f155457a;
            if (appOpenAdEventListener != null) {
                appOpenAdEventListener.onAdShown();
            }
            return Unit.f175455a;
        }
    }

    public md2(@Nullable AppOpenAdEventListener appOpenAdEventListener) {
        this.f155457a = appOpenAdEventListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21881jq
    /* JADX INFO: renamed from: a */
    public final void mo137817a(@Nullable AdImpressionData adImpressionData) {
        new CallbackStackTraceMarker(new C22059d(adImpressionData != null ? new td2(adImpressionData) : null));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21881jq
    /* JADX INFO: renamed from: a */
    public final void mo137818a(@NotNull qr1 adError) {
        Intrinsics.m151744j(adError, "adError");
        new CallbackStackTraceMarker(new C22058c(new ed2(adError.m140139a())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21881jq
    public final void onAdClicked() {
        new CallbackStackTraceMarker(new C22056a());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21881jq
    public final void onAdDismissed() {
        new CallbackStackTraceMarker(new C22057b());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21881jq
    public final void onAdShown() {
        new CallbackStackTraceMarker(new C22060e());
    }
}
