package com.kursx.smartbook.p211db.table;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.table.BookStatisticsEntity", m151441f = "BookStatisticsEntity.kt", m151442l = {58, 58}, m151443m = "isSpeedReal")
final class BookStatisticsEntity$isSpeedReal$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f108218l;

    /* JADX INFO: renamed from: m */
    Object f108219m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f108220n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ BookStatisticsEntity f108221o;

    /* JADX INFO: renamed from: p */
    int f108222p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookStatisticsEntity$isSpeedReal$1(BookStatisticsEntity bookStatisticsEntity, Continuation continuation) {
        super(continuation);
        this.f108221o = bookStatisticsEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f108220n = obj;
        this.f108222p |= Integer.MIN_VALUE;
        return this.f108221o.m101736o(null, this);
    }
}
