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
import tables.ReadingTimeV2Queries;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightReadingTimeDao$updateTime$2", m151441f = "ReadingTimeDao.kt", m151442l = {155}, m151443m = "invokeSuspend")
final class DelightReadingTimeDao$updateTime$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {

    /* JADX INFO: renamed from: l */
    int f107362l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightReadingTimeDao f107363m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107364n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f107365o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f107366p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f107367q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f107368r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightReadingTimeDao$updateTime$2(DelightReadingTimeDao delightReadingTimeDao, int i3, int i4, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f107363m = delightReadingTimeDao;
        this.f107364n = i3;
        this.f107365o = i4;
        this.f107366p = str;
        this.f107367q = str2;
        this.f107368r = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightReadingTimeDao$updateTime$2(this.f107363m, this.f107364n, this.f107365o, this.f107366p, this.f107367q, this.f107368r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightReadingTimeDao$updateTime$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int iLongValue;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107362l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                ReadingTimeV2Queries readingTimeV2Queries = this.f107363m.database.getReadingTimeV2Queries();
                long j3 = this.f107364n;
                long j4 = this.f107365o;
                String str = this.f107366p;
                String str2 = this.f107367q;
                String str3 = this.f107368r;
                this.f107362l = 1;
                if (readingTimeV2Queries.m167888Q0(j4, j3, str, str2, str3, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            iLongValue = (int) ((Number) this.f107363m.database.getReadingTimeV2Queries().m167892Y().m42582c()).longValue();
        } catch (Throwable th) {
            th.printStackTrace();
            iLongValue = 0;
        }
        return Boxing.m151437e(iLongValue);
    }
}
