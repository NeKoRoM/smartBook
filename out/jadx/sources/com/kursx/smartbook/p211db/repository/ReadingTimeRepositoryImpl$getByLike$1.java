package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.ReadingTimeRepositoryImpl", m151441f = "ReadingTimeRepositoryImpl.kt", m151442l = {257}, m151443m = "getByLike")
final class ReadingTimeRepositoryImpl$getByLike$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108051l;

    /* JADX INFO: renamed from: m */
    Object f108052m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f108053n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ReadingTimeRepositoryImpl f108054o;

    /* JADX INFO: renamed from: p */
    int f108055p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeRepositoryImpl$getByLike$1(ReadingTimeRepositoryImpl readingTimeRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.f108054o = readingTimeRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108053n = obj;
        this.f108055p |= Integer.MIN_VALUE;
        return this.f108054o.mo101597c(null, this);
    }
}
