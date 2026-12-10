package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.ReadingTimeRepositoryImpl", m151441f = "ReadingTimeRepositoryImpl.kt", m151442l = {265}, m151443m = "getYearsWithData")
final class ReadingTimeRepositoryImpl$getYearsWithData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108060l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f108061m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeRepositoryImpl f108062n;

    /* JADX INFO: renamed from: o */
    int f108063o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeRepositoryImpl$getYearsWithData$1(ReadingTimeRepositoryImpl readingTimeRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.f108062n = readingTimeRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108061m = obj;
        this.f108063o |= Integer.MIN_VALUE;
        return this.f108062n.mo101602h(this);
    }
}
