package com.kursx.smartbook.book.text;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.book.text.TxtBookTextProvider", m151441f = "TxtBookTextProvider.kt", m151442l = {68, 69}, m151443m = "findAllTextLines")
final class TxtBookTextProvider$findAllTextLines$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f106045l;

    /* JADX INFO: renamed from: m */
    Object f106046m;

    /* JADX INFO: renamed from: n */
    Object f106047n;

    /* JADX INFO: renamed from: o */
    Object f106048o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f106049p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ TxtBookTextProvider f106050q;

    /* JADX INFO: renamed from: r */
    int f106051r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TxtBookTextProvider$findAllTextLines$1(TxtBookTextProvider txtBookTextProvider, Continuation continuation) {
        super(continuation);
        this.f106050q = txtBookTextProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f106049p = obj;
        this.f106051r |= Integer.MIN_VALUE;
        return this.f106050q.mo100295c(null, this);
    }
}
