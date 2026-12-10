package com.kursx.smartbook.p211db.repository;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.BookStatisticsRepository", m151441f = "BookStatisticsRepository.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_SUCCESS}, m151443m = "getAll")
final class BookStatisticsRepository$getAll$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107942l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107943m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsRepository f107944n;

    /* JADX INFO: renamed from: o */
    int f107945o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsRepository$getAll$1(BookStatisticsRepository bookStatisticsRepository, Continuation continuation) {
        super(continuation);
        this.f107944n = bookStatisticsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107943m = obj;
        this.f107945o |= Integer.MIN_VALUE;
        return this.f107944n.m101553f(this);
    }
}
