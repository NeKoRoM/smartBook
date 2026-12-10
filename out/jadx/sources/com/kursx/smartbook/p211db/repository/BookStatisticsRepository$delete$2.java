package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.database.dao.BookStatisticsDao;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.BookStatisticsRepository$delete$2", m151441f = "BookStatisticsRepository.kt", m151442l = {96}, m151443m = "invokeSuspend")
final class BookStatisticsRepository$delete$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107939l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BookStatisticsRepository f107940m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsEntity f107941n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsRepository$delete$2(BookStatisticsRepository bookStatisticsRepository, BookStatisticsEntity bookStatisticsEntity, Continuation continuation) {
        super(2, continuation);
        this.f107940m = bookStatisticsRepository;
        this.f107941n = bookStatisticsEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BookStatisticsRepository$delete$2(this.f107940m, this.f107941n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BookStatisticsRepository$delete$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107939l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BookStatisticsDao unused = this.f107940m.dao;
            BookStatisticsDao bookStatisticsDao = this.f107940m.dao;
            Long l2 = this.f107941n.getCom.kursx.smartbook.db.model.BaseEntity.ID java.lang.String();
            Intrinsics.m151741g(l2);
            long jLongValue = l2.longValue();
            this.f107939l = 1;
            if (bookStatisticsDao.mo101142h(jLongValue, this) == objF) {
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
