package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.BookStatisticsRepository", m151441f = "BookStatisticsRepository.kt", m151442l = {49}, m151443m = "isRead")
final class BookStatisticsRepository$isRead$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107967l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107968m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsRepository f107969n;

    /* JADX INFO: renamed from: o */
    int f107970o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsRepository$isRead$1(BookStatisticsRepository bookStatisticsRepository, Continuation continuation) {
        super(continuation);
        this.f107969n = bookStatisticsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107968m = obj;
        this.f107970o |= Integer.MIN_VALUE;
        return this.f107969n.m101561n(null, this);
    }
}
