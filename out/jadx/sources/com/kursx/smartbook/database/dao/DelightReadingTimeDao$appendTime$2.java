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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightReadingTimeDao$appendTime$2", m151441f = "ReadingTimeDao.kt", m151442l = {137}, m151443m = "invokeSuspend")
final class DelightReadingTimeDao$appendTime$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {

    /* JADX INFO: renamed from: l */
    int f107314l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightReadingTimeDao f107315m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107316n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f107317o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f107318p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f107319q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f107320r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightReadingTimeDao$appendTime$2(DelightReadingTimeDao delightReadingTimeDao, int i3, int i4, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f107315m = delightReadingTimeDao;
        this.f107316n = i3;
        this.f107317o = i4;
        this.f107318p = str;
        this.f107319q = str2;
        this.f107320r = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightReadingTimeDao$appendTime$2(this.f107315m, this.f107316n, this.f107317o, this.f107318p, this.f107319q, this.f107320r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightReadingTimeDao$appendTime$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107314l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ReadingTimeV2Queries readingTimeV2Queries = this.f107315m.database.getReadingTimeV2Queries();
            long j3 = this.f107316n;
            long j4 = this.f107317o;
            String str = this.f107318p;
            String str2 = this.f107319q;
            String str3 = this.f107320r;
            this.f107314l = 1;
            if (readingTimeV2Queries.m167891V(j4, j3, str, str2, str3, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Boxing.m151437e((int) ((Number) this.f107315m.database.getReadingTimeV2Queries().m167892Y().m42582c()).longValue());
    }
}
