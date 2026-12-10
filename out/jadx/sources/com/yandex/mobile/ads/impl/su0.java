package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.MainThread;
import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.mediation.banner.MediatedBannerSize;
import com.monetization.ads.mediation.base.C17678a;
import com.monetization.ads.mediation.base.MediatedBidderTokenLoadListener;
import com.monetization.ads.mediation.base.MediatedBidderTokenLoader;
import java.util.HashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes14.dex */
public final class su0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Executor f158493a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final it0<C17678a> f158494b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final ru0 f158495c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final qu0 f158496d;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.su0$a */
    /* JADX INFO: loaded from: classes13.dex */
    public interface InterfaceC22464a {
        /* JADX INFO: renamed from: a */
        void mo140877a(@Nullable JSONObject jSONObject);
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.su0$b */
    public static final class C22465b implements MediatedBidderTokenLoadListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ MediationNetwork f158497a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ su0 f158498b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Context f158499c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C17678a f158500d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ InterfaceC22464a f158501e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ C21346bj f158502f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ long f158503g;

        C22465b(MediationNetwork mediationNetwork, su0 su0Var, Context context, C17678a c17678a, InterfaceC22464a interfaceC22464a, C21346bj c21346bj, long j3) {
            this.f158497a = mediationNetwork;
            this.f158498b = su0Var;
            this.f158499c = context;
            this.f158500d = c17678a;
            this.f158501e = interfaceC22464a;
            this.f158502f = c21346bj;
            this.f158503g = j3;
        }

        @Override // com.monetization.ads.mediation.base.MediatedBidderTokenLoadListener
        public final void onBidderTokenFailedToLoad(@NotNull String failureReason) {
            Intrinsics.m151744j(failureReason, "failureReason");
            su0.m140873a(this.f158498b, this.f158499c, this.f158497a, this.f158500d, failureReason, null, this.f158501e);
        }

        @Override // com.monetization.ads.mediation.base.MediatedBidderTokenLoadListener
        public final void onBidderTokenLoaded(@NotNull String bidderToken, @Nullable MediatedBannerSize mediatedBannerSize) {
            Intrinsics.m151744j(bidderToken, "bidderToken");
            if (bidderToken.length() == 0) {
                su0.m140873a(this.f158498b, this.f158499c, this.f158497a, this.f158500d, this.f158497a.getAdapter() + " provided empty token", null, this.f158501e);
                return;
            }
            if (this.f158502f.m134496a()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f158503g;
                su0.m140873a(this.f158498b, this.f158499c, this.f158497a, this.f158500d, this.f158497a.getAdapter() + " didn't provide bidder token after timeout", Long.valueOf(jElapsedRealtime), this.f158501e);
                return;
            }
            ru0 ru0Var = this.f158498b.f158495c;
            MediationNetwork mediationNetwork = this.f158497a;
            ru0Var.getClass();
            JSONObject jSONObjectM140501a = ru0.m140501a(mediationNetwork, bidderToken, mediatedBannerSize);
            if (jSONObjectM140501a == null) {
                su0.m140873a(this.f158498b, this.f158499c, this.f158497a, this.f158500d, "Can't create bidding data json object for network.", null, this.f158501e);
            } else {
                su0.m140874a(this.f158498b, this.f158499c, this.f158497a, this.f158500d, jSONObjectM140501a, this.f158501e);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ su0(mt0 mt0Var) {
        this(mt0Var, xn0.C22772a.m142805a().m142804c(), new it0(mt0Var), new ru0(), new qu0(mt0Var));
        int i3 = xn0.f161007f;
    }

    public su0(@NotNull mt0 mediatedAdapterReporter, @NotNull Executor loadingExecutor, @NotNull it0<C17678a> mediatedAdapterCreator, @NotNull ru0 mediationNetworkBiddingDataJsonCreator, @NotNull qu0 bidderTokenLoadingReporter) {
        Intrinsics.m151744j(mediatedAdapterReporter, "mediatedAdapterReporter");
        Intrinsics.m151744j(loadingExecutor, "loadingExecutor");
        Intrinsics.m151744j(mediatedAdapterCreator, "mediatedAdapterCreator");
        Intrinsics.m151744j(mediationNetworkBiddingDataJsonCreator, "mediationNetworkBiddingDataJsonCreator");
        Intrinsics.m151744j(bidderTokenLoadingReporter, "bidderTokenLoadingReporter");
        this.f158493a = loadingExecutor;
        this.f158494b = mediatedAdapterCreator;
        this.f158495c = mediationNetworkBiddingDataJsonCreator;
        this.f158496d = bidderTokenLoadingReporter;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m140872a(C17678a c17678a, Context context, HashMap extras, MediationNetwork mediationNetwork, su0 this$0, InterfaceC22464a listener, C21346bj timeoutHolder, long j3) {
        Intrinsics.m151744j(context, "$context");
        Intrinsics.m151744j(extras, "$extras");
        Intrinsics.m151744j(mediationNetwork, "$mediationNetwork");
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(listener, "$listener");
        Intrinsics.m151744j(timeoutHolder, "$timeoutHolder");
        ((MediatedBidderTokenLoader) c17678a).loadBidderToken(context, extras, new C22465b(mediationNetwork, this$0, context, c17678a, listener, timeoutHolder, j3));
    }

    /* JADX INFO: renamed from: a */
    public static final void m140873a(su0 su0Var, Context context, MediationNetwork mediationNetwork, C17678a c17678a, String str, Long l2, InterfaceC22464a interfaceC22464a) {
        su0Var.f158496d.m140142a(context, mediationNetwork, c17678a, str, l2);
        interfaceC22464a.mo140877a(null);
    }

    /* JADX INFO: renamed from: a */
    public static final void m140874a(su0 su0Var, Context context, MediationNetwork mediationNetwork, C17678a c17678a, JSONObject jSONObject, InterfaceC22464a interfaceC22464a) {
        su0Var.f158496d.m140141a(context, mediationNetwork, c17678a);
        interfaceC22464a.mo140877a(jSONObject);
    }

    @MainThread
    /* JADX INFO: renamed from: a */
    public final void m140876a(@NotNull final Context context, @Nullable ms1 ms1Var, @NotNull final MediationNetwork mediationNetwork, @NotNull final C21346bj timeoutHolder, @NotNull final InterfaceC22464a listener) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(mediationNetwork, "mediationNetwork");
        Intrinsics.m151744j(timeoutHolder, "timeoutHolder");
        Intrinsics.m151744j(listener, "listener");
        final C17678a c17678aM137594a = this.f158494b.m137594a(context, mediationNetwork, (Class<C17678a>) C17678a.class);
        if (!(c17678aM137594a instanceof MediatedBidderTokenLoader)) {
            if (c17678aM137594a == null) {
                listener.mo140877a(null);
                return;
            } else {
                this.f158496d.m140142a(context, mediationNetwork, c17678aM137594a, "Can't create bidder token loader.", null);
                listener.mo140877a(null);
                return;
            }
        }
        try {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            final HashMap map = new HashMap(mediationNetwork.m116055i());
            if (ms1Var != null) {
                map.put("width", String.valueOf(ms1Var.getWidth()));
                map.put("height", String.valueOf(ms1Var.getHeight()));
            }
            this.f158493a.execute(new Runnable() { // from class: com.yandex.mobile.ads.impl.zs2
                @Override // java.lang.Runnable
                public final void run() {
                    su0.m140872a(c17678aM137594a, context, map, mediationNetwork, this, listener, timeoutHolder, jElapsedRealtime);
                }
            });
        } catch (Throwable th) {
            this.f158496d.m140142a(context, mediationNetwork, c17678aM137594a, th.toString(), null);
            listener.mo140877a(null);
        }
    }
}
