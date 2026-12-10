package com.kursx.smartbook.database.dao;

import com.json.mediationsdk.utils.IronSourceConstants;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightDividingDao$delete$4", m151441f = "DividingDao.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "invokeSuspend")
final class DelightDividingDao$delete$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107177l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightDividingDao f107178m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107179n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f107180o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightDividingDao$delete$4(DelightDividingDao delightDividingDao, int i3, int i4, Continuation continuation) {
        super(2, continuation);
        this.f107178m = delightDividingDao;
        this.f107179n = i3;
        this.f107180o = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightDividingDao$delete$4(this.f107178m, this.f107179n, this.f107180o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightDividingDao$delete$4) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107177l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            DividingQueries dividingQueries = this.f107178m.database.getDividingQueries();
            long j3 = this.f107179n;
            long j4 = this.f107180o;
            this.f107177l = 1;
            if (dividingQueries.m167589C(j3, j4, this) == objF) {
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
