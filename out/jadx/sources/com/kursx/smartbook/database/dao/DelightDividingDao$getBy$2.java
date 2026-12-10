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
import tables.Dividing;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Ltables/Dividing;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightDividingDao$getBy$2", m151441f = "DividingDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightDividingDao$getBy$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Dividing>, Object> {

    /* JADX INFO: renamed from: l */
    int f107183l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightDividingDao f107184m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107185n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107186o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f107187p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightDividingDao$getBy$2(DelightDividingDao delightDividingDao, int i3, String str, int i4, Continuation continuation) {
        super(2, continuation);
        this.f107184m = delightDividingDao;
        this.f107185n = i3;
        this.f107186o = str;
        this.f107187p = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightDividingDao$getBy$2(this.f107184m, this.f107185n, this.f107186o, this.f107187p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightDividingDao$getBy$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107183l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return this.f107184m.database.getDividingQueries().m167592K(this.f107185n, this.f107186o, this.f107187p).m42583d();
    }
}
