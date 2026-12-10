package com.kursx.smartbook.reader.holder;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.EpubImageHolder", m151441f = "EpubImageHolder.kt", m151442l = {23, 24}, m151443m = "bind")
final class EpubImageHolder$bind$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f113352l;

    /* JADX INFO: renamed from: m */
    Object f113353m;

    /* JADX INFO: renamed from: n */
    Object f113354n;

    /* JADX INFO: renamed from: o */
    int f113355o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f113356p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ EpubImageHolder f113357q;

    /* JADX INFO: renamed from: r */
    int f113358r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EpubImageHolder$bind$1(EpubImageHolder epubImageHolder, Continuation continuation) {
        super(continuation);
        this.f113357q = epubImageHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f113356p = obj;
        this.f113358r |= Integer.MIN_VALUE;
        return this.f113357q.mo105437f(0, null, null, this);
    }
}
