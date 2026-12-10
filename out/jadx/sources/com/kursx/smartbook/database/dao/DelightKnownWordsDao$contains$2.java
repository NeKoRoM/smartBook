package com.kursx.smartbook.database.dao;

import com.kursx.smartbook.entities.Direction;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightKnownWordsDao$contains$2", m151441f = "KnownWordsDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightKnownWordsDao$contains$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: l */
    int f107219l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightKnownWordsDao f107220m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Direction f107221n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107222o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightKnownWordsDao$contains$2(DelightKnownWordsDao delightKnownWordsDao, Direction direction, String str, Continuation continuation) {
        super(2, continuation);
        this.f107220m = delightKnownWordsDao;
        this.f107221n = direction;
        this.f107222o = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightKnownWordsDao$contains$2(this.f107220m, this.f107221n, this.f107222o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightKnownWordsDao$contains$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107219l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return Boxing.m151433a(((Number) this.f107220m.database.getKnownWordsQueries().m167667F(this.f107221n.getValue(), this.f107222o).m42582c()).longValue() > 0);
    }
}
