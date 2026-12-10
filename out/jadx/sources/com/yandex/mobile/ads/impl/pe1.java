package com.yandex.mobile.ads.impl;

import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@DebugMetadata(m151440c = "com.monetization.ads.base.mediation.prefetch.PrefetchedMediationNetworksDataLoader$loadNetworksMediationDataInternal$prefetchedMediationAdapterInfos$1", m151441f = "PrefetchedMediationNetworksDataLoader.kt", m151442l = {IronSourceConstants.RETRY_LIMIT}, m151443m = "invokeSuspend")
final class pe1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends ge1>>, Object> {

    /* JADX INFO: renamed from: b */
    int f156691b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ List<Deferred<ge1>> f156692c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    pe1(List<? extends Deferred<ge1>> list, Continuation<? super pe1> continuation) {
        super(2, continuation);
        this.f156692c = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new pe1(this.f156692c, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return new pe1(this.f156692c, (Continuation) obj2).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f156691b;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            List<Deferred<ge1>> list = this.f156692c;
            this.f156691b = 1;
            obj = AwaitKt.m158274a(list, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return CollectionsKt.m151142r0((Iterable) obj);
    }
}
