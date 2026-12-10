package com.yandex.mobile.ads.impl;

import com.monetization.ads.common.AdImpressionData;
import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.banner.BannerAdEventListener;
import com.yandex.mobile.ads.common.AdRequestError;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class od2 implements InterfaceC22084mq {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final BannerAdEventListener f156252a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.od2$a */
    static final class C22176a extends Lambda implements Function0<Unit> {
        C22176a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            BannerAdEventListener bannerAdEventListener = od2.this.f156252a;
            if (bannerAdEventListener != null) {
                bannerAdEventListener.onAdClicked();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.od2$b */
    /* JADX INFO: loaded from: classes14.dex */
    static final class C22177b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AdRequestError f156255c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22177b(AdRequestError adRequestError) {
            super(0);
            this.f156255c = adRequestError;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            BannerAdEventListener bannerAdEventListener = od2.this.f156252a;
            if (bannerAdEventListener != null) {
                bannerAdEventListener.onAdFailedToLoad(this.f156255c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.od2$c */
    /* JADX INFO: loaded from: classes7.dex */
    static final class C22178c extends Lambda implements Function0<Unit> {
        C22178c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            BannerAdEventListener bannerAdEventListener = od2.this.f156252a;
            if (bannerAdEventListener != null) {
                bannerAdEventListener.onAdLoaded();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.od2$d */
    /* JADX INFO: loaded from: classes11.dex */
    static final class C22179d extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ td2 f156258c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22179d(td2 td2Var) {
            super(0);
            this.f156258c = td2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            BannerAdEventListener bannerAdEventListener = od2.this.f156252a;
            if (bannerAdEventListener != null) {
                bannerAdEventListener.onImpression(this.f156258c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.od2$e */
    /* JADX INFO: loaded from: classes2.dex */
    static final class C22180e extends Lambda implements Function0<Unit> {
        C22180e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            BannerAdEventListener bannerAdEventListener = od2.this.f156252a;
            if (bannerAdEventListener != null) {
                bannerAdEventListener.onLeftApplication();
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.od2$f */
    /* JADX INFO: loaded from: classes5.dex */
    static final class C22181f extends Lambda implements Function0<Unit> {
        C22181f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            BannerAdEventListener bannerAdEventListener = od2.this.f156252a;
            if (bannerAdEventListener != null) {
                bannerAdEventListener.onReturnedToApplication();
            }
            return Unit.f175455a;
        }
    }

    public od2(@Nullable BannerAdEventListener bannerAdEventListener) {
        this.f156252a = bannerAdEventListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22084mq
    /* JADX INFO: renamed from: a */
    public final void mo138935a(@Nullable AdImpressionData adImpressionData) {
        new CallbackStackTraceMarker(new C22179d(adImpressionData != null ? new td2(adImpressionData) : null));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22084mq
    /* JADX INFO: renamed from: a */
    public final void mo138936a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        Intrinsics.m151744j(error, "error");
        new CallbackStackTraceMarker(new C22177b(new AdRequestError(error.m139730b(), error.m139732d(), error.m139729a())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22084mq
    public final void onAdClicked() {
        new CallbackStackTraceMarker(new C22176a());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22084mq
    public final void onAdLoaded() {
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22084mq
    public final void onLeftApplication() {
        new CallbackStackTraceMarker(new C22180e());
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22084mq
    public final void onReturnedToApplication() {
        new CallbackStackTraceMarker(new C22181f());
    }
}
