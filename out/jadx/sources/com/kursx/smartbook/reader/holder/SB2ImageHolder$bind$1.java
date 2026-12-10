package com.kursx.smartbook.reader.holder;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.SB2ImageHolder", m151441f = "SB2ImageHolder.kt", m151442l = {17}, m151443m = "bind")
final class SB2ImageHolder$bind$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f113542l;

    /* JADX INFO: renamed from: m */
    Object f113543m;

    /* JADX INFO: renamed from: n */
    Object f113544n;

    /* JADX INFO: renamed from: o */
    int f113545o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f113546p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ SB2ImageHolder f113547q;

    /* JADX INFO: renamed from: r */
    int f113548r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SB2ImageHolder$bind$1(SB2ImageHolder sB2ImageHolder, Continuation continuation) {
        super(continuation);
        this.f113547q = sB2ImageHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f113546p = obj;
        this.f113548r |= Integer.MIN_VALUE;
        return this.f113547q.mo105437f(0, null, null, this);
    }
}
