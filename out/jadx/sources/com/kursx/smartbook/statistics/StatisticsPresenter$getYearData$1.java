package com.kursx.smartbook.statistics;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsPresenter", m151441f = "StatisticsPresenter.kt", m151442l = {245}, m151443m = "getYearData")
final class StatisticsPresenter$getYearData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f118686l;

    /* JADX INFO: renamed from: m */
    Object f118687m;

    /* JADX INFO: renamed from: n */
    Object f118688n;

    /* JADX INFO: renamed from: o */
    int f118689o;

    /* JADX INFO: renamed from: p */
    int f118690p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f118691q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ StatisticsPresenter f118692r;

    /* JADX INFO: renamed from: s */
    int f118693s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StatisticsPresenter$getYearData$1(StatisticsPresenter statisticsPresenter, Continuation continuation) {
        super(continuation);
        this.f118692r = statisticsPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118691q = obj;
        this.f118693s |= Integer.MIN_VALUE;
        return this.f118692r.m109203N(0, this);
    }
}
