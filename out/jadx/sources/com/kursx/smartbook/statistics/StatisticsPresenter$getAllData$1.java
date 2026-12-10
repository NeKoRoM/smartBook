package com.kursx.smartbook.statistics;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsPresenter", m151441f = "StatisticsPresenter.kt", m151442l = {277}, m151443m = "getAllData")
final class StatisticsPresenter$getAllData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f118663l;

    /* JADX INFO: renamed from: m */
    Object f118664m;

    /* JADX INFO: renamed from: n */
    Object f118665n;

    /* JADX INFO: renamed from: o */
    Object f118666o;

    /* JADX INFO: renamed from: p */
    int f118667p;

    /* JADX INFO: renamed from: q */
    int f118668q;

    /* JADX INFO: renamed from: r */
    int f118669r;

    /* JADX INFO: renamed from: s */
    int f118670s;

    /* JADX INFO: renamed from: t */
    int f118671t;

    /* JADX INFO: renamed from: u */
    /* synthetic */ Object f118672u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ StatisticsPresenter f118673v;

    /* JADX INFO: renamed from: w */
    int f118674w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StatisticsPresenter$getAllData$1(StatisticsPresenter statisticsPresenter, Continuation continuation) {
        super(continuation);
        this.f118673v = statisticsPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118672u = obj;
        this.f118674w |= Integer.MIN_VALUE;
        return this.f118673v.m109201L(this);
    }
}
