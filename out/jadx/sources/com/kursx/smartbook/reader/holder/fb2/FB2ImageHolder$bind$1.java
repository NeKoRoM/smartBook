package com.kursx.smartbook.reader.holder.fb2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.fb2.FB2ImageHolder", m151441f = "FB2ImageHolder.kt", m151442l = {19, 27}, m151443m = "bind")
final class FB2ImageHolder$bind$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f113561l;

    /* JADX INFO: renamed from: m */
    Object f113562m;

    /* JADX INFO: renamed from: n */
    Object f113563n;

    /* JADX INFO: renamed from: o */
    int f113564o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f113565p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ FB2ImageHolder f113566q;

    /* JADX INFO: renamed from: r */
    int f113567r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FB2ImageHolder$bind$1(FB2ImageHolder fB2ImageHolder, Continuation continuation) {
        super(continuation);
        this.f113566q = fB2ImageHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f113565p = obj;
        this.f113567r |= Integer.MIN_VALUE;
        return this.f113566q.mo105437f(0, null, null, this);
    }
}
