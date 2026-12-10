package com.kursx.smartbook.database.dao;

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
import tables.readingTimeV2.GetBookTimeSeconds;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightReadingTimeDao$getBookTimeSeconds$2", m151441f = "ReadingTimeDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightReadingTimeDao$getBookTimeSeconds$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {

    /* JADX INFO: renamed from: l */
    int f107333l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightReadingTimeDao f107334m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107335n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107336o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightReadingTimeDao$getBookTimeSeconds$2(DelightReadingTimeDao delightReadingTimeDao, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f107334m = delightReadingTimeDao;
        this.f107335n = str;
        this.f107336o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightReadingTimeDao$getBookTimeSeconds$2(this.f107334m, this.f107335n, this.f107336o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightReadingTimeDao$getBookTimeSeconds$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107333l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Long sum = ((GetBookTimeSeconds) this.f107334m.database.getReadingTimeV2Queries().m167900p0(this.f107335n, this.f107336o).m42582c()).getSUM();
        return Boxing.m151437e(sum != null ? (int) sum.longValue() : 0);
    }
}
