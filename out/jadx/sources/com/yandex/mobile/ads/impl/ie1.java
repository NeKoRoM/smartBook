package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.MainThread;
import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.mediation.base.prefetch.MediatedAdapterPrefetchListener;
import com.monetization.ads.mediation.base.prefetch.MediatedAdapterPrefetcher;
import com.monetization.ads.mediation.base.prefetch.model.MediatedPrefetchAdapterData;
import java.util.HashMap;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public final class ie1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final he1 f153739a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ie1$a */
    /* JADX INFO: loaded from: classes12.dex */
    public static final class C21788a implements MediatedAdapterPrefetchListener {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ MediationNetwork f153741b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ CancellableContinuation<ge1> f153742c;

        C21788a(MediationNetwork mediationNetwork, CancellableContinuationImpl cancellableContinuationImpl) {
            this.f153741b = mediationNetwork;
            this.f153742c = cancellableContinuationImpl;
        }

        @Override // com.monetization.ads.mediation.base.prefetch.MediatedAdapterPrefetchListener
        public final void onPrefetchFailed(@Nullable Integer num, @Nullable String str) {
            he1 he1Var = ie1.this.f153739a;
            String adapter = this.f153741b.getAdapter();
            he1Var.getClass();
            Intrinsics.m151744j(adapter, "adapter");
            ge1 ge1Var = new ge1(adapter, null, null, new qe1(re1.f157696d, str, num), null);
            if (this.f153742c.isActive()) {
                this.f153742c.resumeWith(Result.m150685b(ge1Var));
            }
        }

        @Override // com.monetization.ads.mediation.base.prefetch.MediatedAdapterPrefetchListener
        public final void onPrefetched(@NotNull MediatedPrefetchAdapterData adapterData) {
            Intrinsics.m151744j(adapterData, "mediatedPrefetchAdapterData");
            he1 he1Var = ie1.this.f153739a;
            String adapter = this.f153741b.getAdapter();
            he1Var.getClass();
            Intrinsics.m151744j(adapter, "adapter");
            Intrinsics.m151744j(adapterData, "adapterData");
            ge1 ge1Var = new ge1(adapter, new ke1(adapterData.getNetworkWinner().getNetworkName(), adapterData.getNetworkWinner().getNetworkAdUnit()), new se1(adapterData.getRevenue().getValue()), new qe1(re1.f157695c, null, null), adapterData.getNetworkAdInfo());
            if (this.f153742c.isActive()) {
                this.f153742c.resumeWith(Result.m150685b(ge1Var));
            }
        }
    }

    public /* synthetic */ ie1() {
        this(new he1());
    }

    public ie1(@NotNull he1 prefetchedMediationInfoFactory) {
        Intrinsics.m151744j(prefetchedMediationInfoFactory, "prefetchedMediationInfoFactory");
        this.f153739a = prefetchedMediationInfoFactory;
    }

    @MainThread
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m137433a(@NotNull Context context, @Nullable ms1 ms1Var, @NotNull MediationNetwork mediationNetwork, @NotNull MediatedAdapterPrefetcher mediatedAdapterPrefetcher, @NotNull Continuation<? super ge1> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(continuation), 1);
        cancellableContinuationImpl.m158328C();
        try {
            Context contextM139722a = C22219p0.m139722a();
            if (contextM139722a != null) {
                context = contextM139722a;
            }
            HashMap map = new HashMap(mediationNetwork.m116055i());
            if (ms1Var != null) {
                map.put("width", String.valueOf(ms1Var.getWidth()));
                map.put("height", String.valueOf(ms1Var.getHeight()));
            }
            mediatedAdapterPrefetcher.prefetchAd(context, map, new C21788a(mediationNetwork, cancellableContinuationImpl));
        } catch (Exception unused) {
            if (cancellableContinuationImpl.isActive()) {
                mediatedAdapterPrefetcher.onInvalidate();
                Result.Companion companion = Result.INSTANCE;
                he1 he1Var = this.f153739a;
                String adapter = mediationNetwork.getAdapter();
                he1Var.getClass();
                Intrinsics.m151744j(adapter, "adapter");
                cancellableContinuationImpl.resumeWith(Result.m150685b(new ge1(adapter, null, null, new qe1(re1.f157696d, null, null), null)));
            }
        }
        Object objM158345v = cancellableContinuationImpl.m158345v();
        if (objM158345v == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM158345v;
    }
}
