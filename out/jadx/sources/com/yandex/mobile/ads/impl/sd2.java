package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.nativeads.ClosableNativeAdEventListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class sd2 implements InterfaceC21624fr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ClosableNativeAdEventListener f158309a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sd2$a */
    /* JADX INFO: loaded from: classes12.dex */
    static final class C22435a extends Lambda implements Function0<Unit> {
        C22435a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            sd2.this.f158309a.closeNativeAd();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sd2$b */
    /* JADX INFO: loaded from: classes3.dex */
    static final class C22436b extends Lambda implements Function0<Unit> {
        C22436b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            sd2.this.f158309a.onAdClicked();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sd2$c */
    /* JADX INFO: loaded from: classes11.dex */
    static final class C22437c extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ td2 f158313c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22437c(td2 td2Var) {
            super(0);
            this.f158313c = td2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            sd2.this.f158309a.onImpression(this.f158313c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sd2$d */
    /* JADX INFO: loaded from: classes14.dex */
    static final class C22438d extends Lambda implements Function0<Unit> {
        C22438d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            sd2.this.f158309a.onLeftApplication();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.sd2$e */
    /* JADX INFO: loaded from: classes12.dex */
    static final class C22439e extends Lambda implements Function0<Unit> {
        C22439e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            sd2.this.f158309a.onReturnedToApplication();
            return Unit.f175455a;
        }
    }

    public sd2(@NotNull ClosableNativeAdEventListener adEventListener) {
        Intrinsics.m151744j(adEventListener, "adEventListener");
        this.f158309a = adEventListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    /* JADX INFO: renamed from: a */
    public final void mo133658a(@Nullable AdImpressionData adImpressionData) {
        new CallbackStackTraceMarker(new C22437c(adImpressionData != null ? new td2(adImpressionData) : null));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void closeNativeAd() {
        new CallbackStackTraceMarker(new C22435a());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onAdClicked() {
        new CallbackStackTraceMarker(new C22436b());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onLeftApplication() {
        new CallbackStackTraceMarker(new C22438d());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onReturnedToApplication() {
        new CallbackStackTraceMarker(new C22439e());
    }
}
