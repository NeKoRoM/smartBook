package com.kursx.smartbook.statistics;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsViewModel", m151441f = "StatisticsViewModel.kt", m151442l = {15}, m151443m = "top")
final class StatisticsViewModel$top$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f118718l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ StatisticsViewModel f118719m;

    /* JADX INFO: renamed from: n */
    int f118720n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StatisticsViewModel$top$1(StatisticsViewModel statisticsViewModel, Continuation continuation) {
        super(continuation);
        this.f118719m = statisticsViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118718l = obj;
        this.f118720n |= Integer.MIN_VALUE;
        return this.f118719m.m109216g(this);
    }
}
