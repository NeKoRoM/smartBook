package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.BookStatisticsRepository", m151441f = "BookStatisticsRepository.kt", m151442l = {27}, m151443m = "getFinishedBooks")
final class BookStatisticsRepository$getFinishedBooks$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107946l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107947m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsRepository f107948n;

    /* JADX INFO: renamed from: o */
    int f107949o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsRepository$getFinishedBooks$1(BookStatisticsRepository bookStatisticsRepository, Continuation continuation) {
        super(continuation);
        this.f107948n = bookStatisticsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107947m = obj;
        this.f107949o |= Integer.MIN_VALUE;
        return this.f107948n.m101555h(this);
    }
}
