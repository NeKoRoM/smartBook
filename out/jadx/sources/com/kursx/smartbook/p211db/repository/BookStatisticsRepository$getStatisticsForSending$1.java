package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.BookStatisticsRepository", m151441f = "BookStatisticsRepository.kt", m151442l = {32}, m151443m = "getStatisticsForSending")
final class BookStatisticsRepository$getStatisticsForSending$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107959l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107960m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsRepository f107961n;

    /* JADX INFO: renamed from: o */
    int f107962o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsRepository$getStatisticsForSending$1(BookStatisticsRepository bookStatisticsRepository, Continuation continuation) {
        super(continuation);
        this.f107961n = bookStatisticsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107960m = obj;
        this.f107962o |= Integer.MIN_VALUE;
        return this.f107961n.m101559l(this);
    }
}
