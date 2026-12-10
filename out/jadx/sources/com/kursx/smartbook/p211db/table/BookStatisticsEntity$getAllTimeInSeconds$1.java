package com.kursx.smartbook.p211db.table;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.table.BookStatisticsEntity", m151441f = "BookStatisticsEntity.kt", m151442l = {45, 46}, m151443m = "getAllTimeInSeconds")
final class BookStatisticsEntity$getAllTimeInSeconds$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108207l;

    /* JADX INFO: renamed from: m */
    Object f108208m;

    /* JADX INFO: renamed from: n */
    Object f108209n;

    /* JADX INFO: renamed from: o */
    int f108210o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f108211p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ BookStatisticsEntity f108212q;

    /* JADX INFO: renamed from: r */
    int f108213r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsEntity$getAllTimeInSeconds$1(BookStatisticsEntity bookStatisticsEntity, Continuation continuation) {
        super(continuation);
        this.f108212q = bookStatisticsEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108211p = obj;
        this.f108213r |= Integer.MIN_VALUE;
        return this.f108212q.m101723b(null, this);
    }
}
