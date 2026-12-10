package com.kursx.smartbook.chapters;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.ChaptersActivity", m151441f = "ChaptersActivity.kt", m151442l = {312}, m151443m = "redrawStatistics")
final class ChaptersActivity$redrawStatistics$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f106685l;

    /* JADX INFO: renamed from: m */
    Object f106686m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f106687n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ChaptersActivity f106688o;

    /* JADX INFO: renamed from: p */
    int f106689p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChaptersActivity$redrawStatistics$1(ChaptersActivity chaptersActivity, Continuation continuation) {
        super(continuation);
        this.f106688o = chaptersActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f106687n = obj;
        this.f106689p |= Integer.MIN_VALUE;
        return this.f106688o.m100774m1(null, this);
    }
}
