package com.kursx.smartbook.statistics;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.statistics.StatisticsPresenter", m151441f = "StatisticsPresenter.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_SPLICE_INFO}, m151443m = "getData")
final class StatisticsPresenter$getData$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f118675l;

    /* JADX INFO: renamed from: m */
    Object f118676m;

    /* JADX INFO: renamed from: n */
    Object f118677n;

    /* JADX INFO: renamed from: o */
    Object f118678o;

    /* JADX INFO: renamed from: p */
    Object f118679p;

    /* JADX INFO: renamed from: q */
    boolean f118680q;

    /* JADX INFO: renamed from: r */
    int f118681r;

    /* JADX INFO: renamed from: s */
    int f118682s;

    /* JADX INFO: renamed from: t */
    /* synthetic */ Object f118683t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ StatisticsPresenter f118684u;

    /* JADX INFO: renamed from: v */
    int f118685v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StatisticsPresenter$getData$1(StatisticsPresenter statisticsPresenter, Continuation continuation) {
        super(continuation);
        this.f118684u = statisticsPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f118683t = obj;
        this.f118685v |= Integer.MIN_VALUE;
        return this.f118684u.m109202M(false, this);
    }
}
