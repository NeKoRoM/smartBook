package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.RecommendationsRepositoryImpl", m151441f = "RecommendationsRepository.kt", m151442l = {80}, m151443m = "hasWordsClicks")
final class RecommendationsRepositoryImpl$hasWordsClicks$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f108112l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ RecommendationsRepositoryImpl f108113m;

    /* JADX INFO: renamed from: n */
    int f108114n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    RecommendationsRepositoryImpl$hasWordsClicks$1(RecommendationsRepositoryImpl recommendationsRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.f108113m = recommendationsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108112l = obj;
        this.f108114n |= Integer.MIN_VALUE;
        return this.f108113m.mo101628l(this);
    }
}
