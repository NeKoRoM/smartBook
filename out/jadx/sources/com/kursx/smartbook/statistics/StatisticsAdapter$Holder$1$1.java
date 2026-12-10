package com.kursx.smartbook.statistics;

import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import com.kursx.smartbook.shared.routing.Router;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsAdapter$Holder$1$1", m151441f = "StatisticsAdapter.kt", m151442l = {}, m151443m = "invokeSuspend")
final class StatisticsAdapter$Holder$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118644l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ StatisticsAdapter f118645m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f118646n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StatisticsAdapter$Holder$1$1(StatisticsAdapter statisticsAdapter, int i3, Continuation continuation) {
        super(2, continuation);
        this.f118645m = statisticsAdapter;
        this.f118646n = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StatisticsAdapter$Holder$1$1(this.f118645m, this.f118646n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StatisticsAdapter$Holder$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f118644l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Router.DefaultImpls.m108932a(this.f118645m.getRouter(), ((BookStatisticsEntity) this.f118645m.getStatistics().get(this.f118646n)).getFileName(), false, false, CollectionsKt.m151042n(), null, 16, null);
        return Unit.f175455a;
    }
}
