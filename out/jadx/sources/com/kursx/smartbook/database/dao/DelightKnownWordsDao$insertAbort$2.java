package com.kursx.smartbook.database.dao;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.entities.Direction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tables.KnownWordsQueries;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightKnownWordsDao$insertAbort$2", m151441f = "KnownWordsDao.kt", m151442l = {IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
final class DelightKnownWordsDao$insertAbort$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107235l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightKnownWordsDao f107236m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107237n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Direction f107238o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightKnownWordsDao$insertAbort$2(DelightKnownWordsDao delightKnownWordsDao, String str, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f107236m = delightKnownWordsDao;
        this.f107237n = str;
        this.f107238o = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightKnownWordsDao$insertAbort$2(this.f107236m, this.f107237n, this.f107238o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightKnownWordsDao$insertAbort$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107235l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            KnownWordsQueries knownWordsQueries = this.f107236m.database.getKnownWordsQueries();
            String str = this.f107237n;
            String value = this.f107238o.getValue();
            this.f107235l = 1;
            if (knownWordsQueries.m167672S(str, value, this) == objF) {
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
