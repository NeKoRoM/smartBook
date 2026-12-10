package com.kursx.smartbook.database.dao;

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

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightKnownWordsDao$insert$2", m151441f = "KnownWordsDao.kt", m151442l = {44}, m151443m = "invokeSuspend")
final class DelightKnownWordsDao$insert$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107231l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightKnownWordsDao f107232m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107233n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Direction f107234o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightKnownWordsDao$insert$2(DelightKnownWordsDao delightKnownWordsDao, String str, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f107232m = delightKnownWordsDao;
        this.f107233n = str;
        this.f107234o = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightKnownWordsDao$insert$2(this.f107232m, this.f107233n, this.f107234o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightKnownWordsDao$insert$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107231l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            KnownWordsQueries knownWordsQueries = this.f107232m.database.getKnownWordsQueries();
            String str = this.f107233n;
            String value = this.f107234o.getValue();
            this.f107231l = 1;
            if (knownWordsQueries.m167671P(str, value, this) == objF) {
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
