package com.kursx.smartbook.database.dao;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tables.Book_statistics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "Ltables/Book_statistics;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightBookStatisticsDao$getStatisticsForSending$2", m151441f = "BookStatisticsDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightBookStatisticsDao$getStatisticsForSending$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Book_statistics>>, Object> {

    /* JADX INFO: renamed from: l */
    int f107149l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightBookStatisticsDao f107150m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightBookStatisticsDao$getStatisticsForSending$2(DelightBookStatisticsDao delightBookStatisticsDao, Continuation continuation) {
        super(2, continuation);
        this.f107150m = delightBookStatisticsDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightBookStatisticsDao$getStatisticsForSending$2(this.f107150m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightBookStatisticsDao$getStatisticsForSending$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107149l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return this.f107150m.database.getBookStatisticsQueries().m167548s0().m42581b();
    }
}
