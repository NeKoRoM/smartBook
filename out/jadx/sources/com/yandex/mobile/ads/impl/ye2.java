package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.common.AdRequestError;
import com.yandex.mobile.ads.rewarded.RewardedAdLoadListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class ye2 implements InterfaceC22649vr {

    /* JADX INFO: renamed from: a */
    @Nullable
    private final RewardedAdLoadListener f161406a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ye2$a */
    /* JADX INFO: loaded from: classes4.dex */
    static final class C22828a extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AdRequestError f161408c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22828a(AdRequestError adRequestError) {
            super(0);
            this.f161408c = adRequestError;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RewardedAdLoadListener rewardedAdLoadListener = ye2.this.f161406a;
            if (rewardedAdLoadListener != null) {
                rewardedAdLoadListener.onAdFailedToLoad(this.f161408c);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ye2$b */
    /* JADX INFO: loaded from: classes6.dex */
    static final class C22829b extends Lambda implements Function0<Unit> {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ we2 f161410c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22829b(we2 we2Var) {
            super(0);
            this.f161410c = we2Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            RewardedAdLoadListener rewardedAdLoadListener = ye2.this.f161406a;
            if (rewardedAdLoadListener != null) {
                rewardedAdLoadListener.onAdLoaded(this.f161410c);
            }
            return Unit.f175455a;
        }
    }

    public ye2(@Nullable RewardedAdLoadListener rewardedAdLoadListener) {
        this.f161406a = rewardedAdLoadListener;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22649vr
    /* JADX INFO: renamed from: a */
    public final void mo137056a(@NotNull C22224p3 error) {
        Intrinsics.m151744j(error, "error");
        Intrinsics.m151744j(error, "error");
        new CallbackStackTraceMarker(new C22828a(new AdRequestError(error.m139730b(), error.m139732d(), error.m139729a())));
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22649vr
    /* JADX INFO: renamed from: a */
    public final void mo137057a(@NotNull InterfaceC22519tr rewarded) {
        Intrinsics.m151744j(rewarded, "rewarded");
        new CallbackStackTraceMarker(new C22829b(new we2(rewarded, new fd2())));
    }
}
