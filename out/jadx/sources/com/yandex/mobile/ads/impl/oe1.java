package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.base.model.mediation.prefetch.config.MediationPrefetchNetwork;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes4.dex */
@DebugMetadata(m151440c = "com.monetization.ads.base.mediation.prefetch.PrefetchedMediationNetworksDataLoader$loadNetworksMediationDataInternal$asyncAdaptersResults$1", m151441f = "PrefetchedMediationNetworksDataLoader.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class oe1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Deferred<? extends ge1>>>, Object> {

    /* JADX INFO: renamed from: b */
    private /* synthetic */ Object f156267b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ List<MediationPrefetchNetwork> f156268c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ me1 f156269d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ Context f156270e;

    /* JADX INFO: renamed from: f */
    final /* synthetic */ ms1 f156271f;

    /* JADX INFO: renamed from: g */
    final /* synthetic */ long f156272g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    oe1(long j3, Context context, ms1 ms1Var, me1 me1Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f156268c = list;
        this.f156269d = me1Var;
        this.f156270e = context;
        this.f156271f = ms1Var;
        this.f156272g = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        List<MediationPrefetchNetwork> list = this.f156268c;
        me1 me1Var = this.f156269d;
        oe1 oe1Var = new oe1(this.f156272g, this.f156270e, this.f156271f, me1Var, list, continuation);
        oe1Var.f156267b = obj;
        return oe1Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((oe1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.m151432f();
        ResultKt.m150695b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.f156267b;
        List<MediationPrefetchNetwork> list = this.f156268c;
        me1 me1Var = this.f156269d;
        Context context = this.f156270e;
        ms1 ms1Var = this.f156271f;
        long j3 = this.f156272g;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (MediationPrefetchNetwork mediationPrefetchNetwork : list) {
            me1Var.getClass();
            ArrayList arrayList2 = arrayList;
            arrayList2.add(BuildersKt__Builders_commonKt.m158292b(coroutineScope, null, null, new le1(me1Var, mediationPrefetchNetwork, context, j3, ms1Var, null), 3, null));
            arrayList = arrayList2;
        }
        return arrayList;
    }
}
