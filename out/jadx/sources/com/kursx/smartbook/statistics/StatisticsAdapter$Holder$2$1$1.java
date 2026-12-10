package com.kursx.smartbook.statistics;

import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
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

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsAdapter$Holder$2$1$1", m151441f = "StatisticsAdapter.kt", m151442l = {85, 86}, m151443m = "invokeSuspend")
final class StatisticsAdapter$Holder$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f118647l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ StatisticsAdapter f118648m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f118649n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StatisticsAdapter$Holder$2$1$1(StatisticsAdapter statisticsAdapter, int i3, Continuation continuation) {
        super(2, continuation);
        this.f118648m = statisticsAdapter;
        this.f118649n = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StatisticsAdapter$Holder$2$1$1(this.f118648m, this.f118649n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StatisticsAdapter$Holder$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f118647l;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            this.f118648m.getStatistics().remove(this.f118649n);
            this.f118648m.notifyItemRemoved(this.f118649n);
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        ReadingTimeRepository readingTimeRepositoryM109155P0 = this.f118648m.getActivity().m109155P0();
        String fileName = ((BookStatisticsEntity) this.f118648m.getStatistics().get(this.f118649n)).getFileName();
        this.f118647l = 1;
        if (readingTimeRepositoryM109155P0.mo101610p(fileName, this) == objF) {
            return objF;
        }
        BookStatisticsRepository bookStatisticsRepositoryM109151M0 = this.f118648m.getActivity().m109151M0();
        Object obj2 = this.f118648m.getStatistics().get(this.f118649n);
        Intrinsics.m151743i(obj2, "get(...)");
        this.f118647l = 2;
        if (bookStatisticsRepositoryM109151M0.m101550c((BookStatisticsEntity) obj2, this) == objF) {
            return objF;
        }
        this.f118648m.getStatistics().remove(this.f118649n);
        this.f118648m.notifyItemRemoved(this.f118649n);
        return Unit.f175455a;
    }
}
