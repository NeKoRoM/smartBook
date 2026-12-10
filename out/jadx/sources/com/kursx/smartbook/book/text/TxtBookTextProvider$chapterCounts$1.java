package com.kursx.smartbook.book.text;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.book.text.TxtBookTextProvider", m151441f = "TxtBookTextProvider.kt", m151442l = {78}, m151443m = "chapterCounts")
final class TxtBookTextProvider$chapterCounts$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f106038l;

    /* JADX INFO: renamed from: m */
    Object f106039m;

    /* JADX INFO: renamed from: n */
    Object f106040n;

    /* JADX INFO: renamed from: o */
    int f106041o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f106042p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ TxtBookTextProvider f106043q;

    /* JADX INFO: renamed from: r */
    int f106044r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TxtBookTextProvider$chapterCounts$1(TxtBookTextProvider txtBookTextProvider, Continuation continuation) {
        super(continuation);
        this.f106043q = txtBookTextProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f106042p = obj;
        this.f106044r |= Integer.MIN_VALUE;
        return this.f106043q.mo100294b(null, 0, this);
    }
}
