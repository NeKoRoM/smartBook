package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.ReadingTimeRepositoryImpl", m151441f = "ReadingTimeRepositoryImpl.kt", m151442l = {180}, m151443m = "getAllTime")
final class ReadingTimeRepositoryImpl$getAllTime$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108037l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f108038m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ReadingTimeRepositoryImpl f108039n;

    /* JADX INFO: renamed from: o */
    int f108040o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeRepositoryImpl$getAllTime$1(ReadingTimeRepositoryImpl readingTimeRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.f108039n = readingTimeRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108038m = obj;
        this.f108040o |= Integer.MIN_VALUE;
        return this.f108039n.mo101596b(this);
    }
}
