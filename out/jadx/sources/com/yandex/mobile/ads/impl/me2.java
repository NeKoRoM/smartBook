package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.nativeads.NativeAdEventListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
@SourceDebugExtension
public final class me2 implements InterfaceC21624fr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final NativeAdEventListener f155483a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.me2$a */
    static final class C22063a extends Lambda implements Function0<Unit> {
        C22063a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            me2.this.f155483a.onAdClicked();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.me2$b */
    /* JADX INFO: loaded from: classes13.dex */
    static final class C22064b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ td2 f155486c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22064b(td2 td2Var) {
            super(0);
            this.f155486c = td2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            me2.this.f155483a.onImpression(this.f155486c);
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.me2$c */
    /* JADX INFO: loaded from: classes11.dex */
    static final class C22065c extends Lambda implements Function0<Unit> {
        C22065c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            me2.this.f155483a.onLeftApplication();
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.me2$d */
    /* JADX INFO: loaded from: classes10.dex */
    static final class C22066d extends Lambda implements Function0<Unit> {
        C22066d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            me2.this.f155483a.onReturnedToApplication();
            return Unit.f175455a;
        }
    }

    public me2(@NotNull NativeAdEventListener nativeAdEventListener) {
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        this.f155483a = nativeAdEventListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    /* JADX INFO: renamed from: a */
    public final void mo133658a(@Nullable AdImpressionData adImpressionData) {
        new CallbackStackTraceMarker(new C22064b(adImpressionData != null ? new td2(adImpressionData) : null));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void closeNativeAd() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onAdClicked() {
        new CallbackStackTraceMarker(new C22063a());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onLeftApplication() {
        new CallbackStackTraceMarker(new C22065c());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21624fr
    public final void onReturnedToApplication() {
        new CallbackStackTraceMarker(new C22066d());
    }
}
