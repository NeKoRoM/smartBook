package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.common.AdRequestError;
import com.yandex.mobile.ads.feed.FeedAdLoadListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class h50 implements InterfaceC22261pq {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final FeedAdLoadListener f153080a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h50$a */
    /* JADX INFO: loaded from: classes14.dex */
    static final class C21715a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AdRequestError f153082c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21715a(AdRequestError adRequestError) {
            super(0);
            this.f153082c = adRequestError;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            FeedAdLoadListener feedAdLoadListener = h50.this.f153080a;
            if (feedAdLoadListener != null) {
                feedAdLoadListener.onAdFailedToLoad(this.f153082c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.h50$b */
    static final class C21716b extends Lambda implements Function0<Unit> {
        C21716b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            FeedAdLoadListener feedAdLoadListener = h50.this.f153080a;
            if (feedAdLoadListener != null) {
                feedAdLoadListener.onAdLoaded();
            }
            return Unit.f175455a;
        }
    }

    public h50(@Nullable FeedAdLoadListener feedAdLoadListener) {
        this.f153080a = feedAdLoadListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22261pq
    /* JADX INFO: renamed from: a */
    public final void mo136904a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        Intrinsics.m151744j(error, "error");
        new CallbackStackTraceMarker(new C21715a(new AdRequestError(error.m139730b(), error.m139732d(), error.m139729a())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22261pq
    public final void onAdLoaded() {
    }
}
