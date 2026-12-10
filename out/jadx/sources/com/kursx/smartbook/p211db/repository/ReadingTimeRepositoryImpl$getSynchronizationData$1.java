package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.ReadingTimeRepositoryImpl", m151441f = "ReadingTimeRepositoryImpl.kt", m151442l = {77}, m151443m = "getSynchronizationData")
final class ReadingTimeRepositoryImpl$getSynchronizationData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108056l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f108057m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeRepositoryImpl f108058n;

    /* JADX INFO: renamed from: o */
    int f108059o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeRepositoryImpl$getSynchronizationData$1(ReadingTimeRepositoryImpl readingTimeRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.f108058n = readingTimeRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108057m = obj;
        this.f108059o |= Integer.MIN_VALUE;
        return this.f108058n.mo101601g(null, this);
    }
}
