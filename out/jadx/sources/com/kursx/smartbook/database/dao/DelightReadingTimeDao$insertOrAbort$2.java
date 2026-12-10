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
import tables.ReadingTimeV2Queries;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightReadingTimeDao$insertOrAbort$2", m151441f = "ReadingTimeDao.kt", m151442l = {88}, m151443m = "invokeSuspend")
final class DelightReadingTimeDao$insertOrAbort$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107354l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightReadingTimeDao f107355m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107356n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f107357o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ boolean f107358p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f107359q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f107360r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ String f107361s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightReadingTimeDao$insertOrAbort$2(DelightReadingTimeDao delightReadingTimeDao, int i3, int i4, boolean z2, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f107355m = delightReadingTimeDao;
        this.f107356n = i3;
        this.f107357o = i4;
        this.f107358p = z2;
        this.f107359q = str;
        this.f107360r = str2;
        this.f107361s = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightReadingTimeDao$insertOrAbort$2(this.f107355m, this.f107356n, this.f107357o, this.f107358p, this.f107359q, this.f107360r, this.f107361s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightReadingTimeDao$insertOrAbort$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107354l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ReadingTimeV2Queries readingTimeV2Queries = this.f107355m.database.getReadingTimeV2Queries();
            long j3 = this.f107356n;
            long j4 = this.f107357o;
            long j5 = this.f107358p ? 1L : 0L;
            String str = this.f107359q;
            String str2 = this.f107360r;
            String str3 = this.f107361s;
            this.f107354l = 1;
            if (readingTimeV2Queries.m167887N0(str, str2, j3, j4, str3, j5, this) == objF) {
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
