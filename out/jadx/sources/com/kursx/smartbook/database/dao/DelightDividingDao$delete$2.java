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
import tables.DividingQueries;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightDividingDao$delete$2", m151441f = "DividingDao.kt", m151442l = {48}, m151443m = "invokeSuspend")
final class DelightDividingDao$delete$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107174l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightDividingDao f107175m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107176n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightDividingDao$delete$2(DelightDividingDao delightDividingDao, int i3, Continuation continuation) {
        super(2, continuation);
        this.f107175m = delightDividingDao;
        this.f107176n = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightDividingDao$delete$2(this.f107175m, this.f107176n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightDividingDao$delete$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107174l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            DividingQueries dividingQueries = this.f107175m.database.getDividingQueries();
            long j3 = this.f107176n;
            this.f107174l = 1;
            if (dividingQueries.m167591H(j3, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
