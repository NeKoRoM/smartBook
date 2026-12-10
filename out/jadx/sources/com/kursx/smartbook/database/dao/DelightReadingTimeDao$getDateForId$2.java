package com.kursx.smartbook.database.dao;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightReadingTimeDao$getDateForId$2", m151441f = "ReadingTimeDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightReadingTimeDao$getDateForId$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: l */
    int f107346l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightReadingTimeDao f107347m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107348n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightReadingTimeDao$getDateForId$2(DelightReadingTimeDao delightReadingTimeDao, int i3, Continuation continuation) {
        super(2, continuation);
        this.f107347m = delightReadingTimeDao;
        this.f107348n = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightReadingTimeDao$getDateForId$2(this.f107347m, this.f107348n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightReadingTimeDao$getDateForId$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107346l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return this.f107347m.database.getReadingTimeV2Queries().m167883F0(this.f107348n).m42583d();
    }
}
