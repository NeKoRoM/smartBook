package com.yandex.mobile.ads.impl;

import android.content.Context;
import androidx.annotation.WorkerThread;
import com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchNetwork;
import com.monetization.ads.mediation.base.C17678a;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class me1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final it0<C17678a> f155472a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final ie1 f155473b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final je1 f155474c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final CoroutineContext f155475d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final CoroutineContext f155476e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.me1$a */
    /* JADX INFO: loaded from: classes9.dex */
    @DebugMetadata(m151440c = "com.monetization.ads.base.mediation.prefetch.PrefetchedMediationNetworksDataLoader$loadNetworksMediationData$2", m151441f = "PrefetchedMediationNetworksDataLoader.kt", m151442l = {46}, m151443m = "invokeSuspend")
    static final class C22062a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ee1>, Object> {

        /* JADX INFO: renamed from: b */
        int f155477b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ me1 f155478c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Context f155479d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ms1 f155480e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ List<MediationPrefetchNetwork> f155481f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ long f155482g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C22062a(long j3, Context context, ms1 ms1Var, me1 me1Var, List list, Continuation continuation) {
            super(2, continuation);
            this.f155478c = me1Var;
            this.f155479d = context;
            this.f155480e = ms1Var;
            this.f155481f = list;
            this.f155482g = j3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            me1 me1Var = this.f155478c;
            return new C22062a(this.f155482g, this.f155479d, this.f155480e, me1Var, this.f155481f, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C22062a) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f155477b;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                me1 me1Var = this.f155478c;
                Context context = this.f155479d;
                ms1 ms1Var = this.f155480e;
                List<MediationPrefetchNetwork> list = this.f155481f;
                long j3 = this.f155482g;
                this.f155477b = 1;
                obj = me1.m138852a(j3, context, ms1Var, me1Var, list, this);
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

    public /* synthetic */ me1(mt0 mt0Var) {
        this(mt0Var, new it0(mt0Var), new ie1(), new je1(), Dispatchers.m158455c().mo158676G0(), wn0.m142470b());
    }

    public me1(@NotNull mt0 mediatedAdapterReporter, @NotNull it0<C17678a> mediatedAdapterCreator, @NotNull ie1 prefetchedMediationNetworkDataLoader, @NotNull je1 prefetchedMediationNetworkMapper, @NotNull CoroutineContext mainThreadContext, @NotNull CoroutineContext loadingContext) {
        Intrinsics.m151744j(mediatedAdapterReporter, "mediatedAdapterReporter");
        Intrinsics.m151744j(mediatedAdapterCreator, "mediatedAdapterCreator");
        Intrinsics.m151744j(prefetchedMediationNetworkDataLoader, "prefetchedMediationNetworkDataLoader");
        Intrinsics.m151744j(prefetchedMediationNetworkMapper, "prefetchedMediationNetworkMapper");
        Intrinsics.m151744j(mainThreadContext, "mainThreadContext");
        Intrinsics.m151744j(loadingContext, "loadingContext");
        this.f155472a = mediatedAdapterCreator;
        this.f155473b = prefetchedMediationNetworkDataLoader;
        this.f155474c = prefetchedMediationNetworkMapper;
        this.f155475d = mainThreadContext;
        this.f155476e = loadingContext;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001b  */
    /* JADX INFO: renamed from: a */
    public static final Object m138852a(long j3, Context context, ms1 ms1Var, me1 me1Var, List list, Continuation continuation) {
        ne1 ne1Var;
        me1 me1Var2;
        me1Var.getClass();
        if (continuation instanceof ne1) {
            ne1Var = (ne1) continuation;
            int i3 = ne1Var.f155891e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ne1Var.f155891e = i3 - Integer.MIN_VALUE;
            } else {
                ne1Var = new ne1(me1Var, continuation);
            }
        } else {
            ne1Var = new ne1(me1Var, continuation);
        }
        ne1 ne1Var2 = ne1Var;
        Object objM158413g = ne1Var2.f155889c;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = ne1Var2.f155891e;
        if (i4 != 0) {
            if (i4 == 1) {
                me1Var2 = ne1Var2.f155888b;
                ResultKt.m150695b(objM158413g);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(objM158413g);
            }
            return new ee1((List) objM158413g);
        }
        ResultKt.m150695b(objM158413g);
        oe1 oe1Var = new oe1(j3, context, ms1Var, me1Var, list, null);
        ne1Var2.f155888b = me1Var;
        ne1Var2.f155891e = 1;
        objM158413g = CoroutineScopeKt.m158413g(oe1Var, ne1Var2);
        if (objM158413g == objF) {
            return objF;
        }
        me1Var2 = me1Var;
        CoroutineContext coroutineContext = me1Var2.f155476e;
        pe1 pe1Var = new pe1((List) objM158413g, null);
        ne1Var2.f155888b = null;
        ne1Var2.f155891e = 2;
        objM158413g = BuildersKt.m158288g(coroutineContext, pe1Var, ne1Var2);
        if (objM158413g == objF) {
            return objF;
        }
        return new ee1((List) objM158413g);
    }

    @WorkerThread
    @Nullable
    /* JADX INFO: renamed from: a */
    public final Object m138855a(@NotNull Context context, @Nullable ms1 ms1Var, @NotNull List<MediationPrefetchNetwork> list, long j3, @NotNull Continuation<? super ee1> continuation) {
        return BuildersKt.m158288g(this.f155475d, new C22062a(j3, context, ms1Var, this, list, null), continuation);
    }
}
