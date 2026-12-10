package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.BookStatisticsRepository", m151441f = "BookStatisticsRepository.kt", m151442l = {68}, m151443m = "insert")
final class BookStatisticsRepository$insert$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f107963l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f107964m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookStatisticsRepository f107965n;

    /* JADX INFO: renamed from: o */
    int f107966o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsRepository$insert$1(BookStatisticsRepository bookStatisticsRepository, Continuation continuation) {
        super(continuation);
        this.f107965n = bookStatisticsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f107964m = obj;
        this.f107966o |= Integer.MIN_VALUE;
        return this.f107965n.m101560m(null, this);
    }
}
