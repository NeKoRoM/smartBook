package com.kursx.smartbook.p211db.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.ReadingTimeRepositoryImpl", m151441f = "ReadingTimeRepositoryImpl.kt", m151442l = {98, 98}, m151443m = "getAllTimeSeconds")
final class ReadingTimeRepositoryImpl$getAllTimeSeconds$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108041l;

    /* JADX INFO: renamed from: m */
    int f108042m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f108043n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ReadingTimeRepositoryImpl f108044o;

    /* JADX INFO: renamed from: p */
    int f108045p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReadingTimeRepositoryImpl$getAllTimeSeconds$1(ReadingTimeRepositoryImpl readingTimeRepositoryImpl, Continuation continuation) {
        super(continuation);
        this.f108044o = readingTimeRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108043n = obj;
        this.f108045p |= Integer.MIN_VALUE;
        return this.f108044o.mo101603i(this);
    }
}
