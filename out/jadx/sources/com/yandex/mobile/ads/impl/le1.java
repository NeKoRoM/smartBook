package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.monetization.ads.base.model.MediationNetwork;
import com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchNetwork;
import com.monetization.ads.mediation.base.C17678a;
import com.monetization.ads.mediation.base.prefetch.MediatedAdapterPrefetcher;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.TimeoutKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@DebugMetadata(m151440c = "com.monetization.ads.base.mediation.prefetch.PrefetchedMediationNetworksDataLoader$loadNetworkMediationDataAsync$1", m151441f = "PrefetchedMediationNetworksDataLoader.kt", m151442l = {80}, m151443m = "invokeSuspend")
final class le1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ge1>, Object> {

    /* JADX INFO: renamed from: b */
    MediatedAdapterPrefetcher f155062b;

    /* JADX INFO: renamed from: c */
    int f155063c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ me1 f155064d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ MediationPrefetchNetwork f155065e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ Context f155066f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ long f155067g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ ms1 f155068h;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.le1$a */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.mediation.prefetch.PrefetchedMediationNetworksDataLoader$loadNetworkMediationDataAsync$1$1", m151441f = "PrefetchedMediationNetworksDataLoader.kt", m151442l = {IronSourceConstants.TROUBLESHOOTING_AD_QUALITY_SDK_INITIALIZED_SUCCESSFULLY_EVENT}, m151443m = "invokeSuspend")
    static final class C21991a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ge1>, Object> {

        /* JADX INFO: renamed from: b */
        int f155069b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ me1 f155070c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Context f155071d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ms1 f155072e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ MediationNetwork f155073f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ MediatedAdapterPrefetcher f155074g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C21991a(me1 me1Var, Context context, ms1 ms1Var, MediationNetwork mediationNetwork, MediatedAdapterPrefetcher mediatedAdapterPrefetcher, Continuation<? super C21991a> continuation) {
            super(2, continuation);
            this.f155070c = me1Var;
            this.f155071d = context;
            this.f155072e = ms1Var;
            this.f155073f = mediationNetwork;
            this.f155074g = mediatedAdapterPrefetcher;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C21991a(this.f155070c, this.f155071d, this.f155072e, this.f155073f, this.f155074g, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21991a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f155069b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ie1 ie1Var = this.f155070c.f155473b;
                Context context = this.f155071d;
                ms1 ms1Var = this.f155072e;
                MediationNetwork mediationNetwork = this.f155073f;
                MediatedAdapterPrefetcher mediatedAdapterPrefetcher = this.f155074g;
                this.f155069b = 1;
                obj = ie1Var.m137433a(context, ms1Var, mediationNetwork, mediatedAdapterPrefetcher, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return obj;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    le1(me1 me1Var, MediationPrefetchNetwork mediationPrefetchNetwork, Context context, long j3, ms1 ms1Var, Continuation<? super le1> continuation) {
        super(2, continuation);
        this.f155064d = me1Var;
        this.f155065e = mediationPrefetchNetwork;
        this.f155066f = context;
        this.f155067g = j3;
        this.f155068h = ms1Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new le1(this.f155064d, this.f155065e, this.f155066f, this.f155067g, this.f155068h, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((le1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
        MediatedAdapterPrefetcher mediatedAdapterPrefetcher;
        MediatedAdapterPrefetcher mediatedAdapterPrefetcher2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f155063c;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            je1 je1Var = this.f155064d.f155474c;
            MediationPrefetchNetwork mediationPrefetchNetwork = this.f155065e;
            je1Var.getClass();
            Intrinsics.m151744j(mediationPrefetchNetwork, "mediationPrefetchNetwork");
            MediationNetwork mediationNetwork = new MediationNetwork(mediationPrefetchNetwork.getAdapter(), mediationPrefetchNetwork.m116063e(), null, null, null, null, null);
            Object objM137594a = this.f155064d.f155472a.m137594a(this.f155066f, mediationNetwork, (Class<Object>) C17678a.class);
            mediatedAdapterPrefetcher = objM137594a instanceof MediatedAdapterPrefetcher ? (MediatedAdapterPrefetcher) objM137594a : null;
            if (mediatedAdapterPrefetcher == null) {
                return null;
            }
            try {
                long j3 = this.f155067g;
                C21991a c21991a = new C21991a(this.f155064d, this.f155066f, this.f155068h, mediationNetwork, mediatedAdapterPrefetcher, null);
                this.f155062b = mediatedAdapterPrefetcher;
                this.f155063c = 1;
                obj = TimeoutKt.m158662c(j3, c21991a, this);
                if (obj == objF) {
                    return objF;
                }
                mediatedAdapterPrefetcher2 = mediatedAdapterPrefetcher;
            } catch (Exception unused) {
                mediatedAdapterPrefetcher.onInvalidate();
                return null;
            } catch (Throwable th) {
                th = th;
                mediatedAdapterPrefetcher.onInvalidate();
                throw th;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mediatedAdapterPrefetcher2 = this.f155062b;
            try {
                ResultKt.m150695b(obj);
            } catch (Exception unused2) {
                mediatedAdapterPrefetcher = mediatedAdapterPrefetcher2;
                mediatedAdapterPrefetcher.onInvalidate();
                return null;
            } catch (Throwable th2) {
                th = th2;
                mediatedAdapterPrefetcher = mediatedAdapterPrefetcher2;
                mediatedAdapterPrefetcher.onInvalidate();
                throw th;
            }
        }
        ge1 ge1Var = (ge1) obj;
        mediatedAdapterPrefetcher2.onInvalidate();
        return ge1Var;
    }
}
