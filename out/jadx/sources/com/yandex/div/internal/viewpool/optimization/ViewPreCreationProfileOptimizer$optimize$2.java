package com.yandex.div.internal.viewpool.optimization;

import com.yandex.div.internal.Log;
import com.yandex.div.internal.viewpool.ViewPreCreationProfile;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 5, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "com.yandex.div.internal.viewpool.optimization.ViewPreCreationProfileOptimizer$optimize$2", m151441f = "ViewPreCreationProfileOptimizer.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ViewPreCreationProfileOptimizer$optimize$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ViewPreCreationProfile>, Object> {

    /* JADX INFO: renamed from: l */
    int f135816l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ViewPreCreationProfile f135817m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ PerformanceDependentSession f135818n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ double f135819o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ViewPreCreationProfileOptimizer$optimize$2(ViewPreCreationProfile viewPreCreationProfile, PerformanceDependentSession performanceDependentSession, double d3, Continuation continuation) {
        super(2, continuation);
        this.f135817m = viewPreCreationProfile;
        this.f135818n = performanceDependentSession;
        this.f135819o = d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ViewPreCreationProfileOptimizer$optimize$2(this.f135817m, this.f135818n, this.f135819o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ViewPreCreationProfileOptimizer$optimize$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f135816l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        ViewPreCreationProfileOptimizer viewPreCreationProfileOptimizer = ViewPreCreationProfileOptimizer.f135813a;
        ViewPreCreationProfile viewPreCreationProfileM123665e = viewPreCreationProfileOptimizer.m123665e(this.f135817m, this.f135818n.mo123652a(), this.f135819o);
        if (Log.m123256e()) {
            viewPreCreationProfileOptimizer.m123664d(this.f135818n, this.f135817m, viewPreCreationProfileM123665e);
        }
        return viewPreCreationProfileM123665e;
    }
}
