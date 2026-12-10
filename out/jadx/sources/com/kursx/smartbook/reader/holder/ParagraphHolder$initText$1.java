package com.kursx.smartbook.reader.holder;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.ParagraphHolder", m151441f = "ParagraphHolder.kt", m151442l = {648, 684}, m151443m = "initText$suspendImpl")
final class ParagraphHolder$initText$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f113470l;

    /* JADX INFO: renamed from: m */
    Object f113471m;

    /* JADX INFO: renamed from: n */
    Object f113472n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f113473o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ParagraphHolder f113474p;

    /* JADX INFO: renamed from: q */
    int f113475q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParagraphHolder$initText$1(ParagraphHolder paragraphHolder, Continuation continuation) {
        super(continuation);
        this.f113474p = paragraphHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f113473o = obj;
        this.f113475q |= Integer.MIN_VALUE;
        return ParagraphHolder.m105501n0(this.f113474p, null, 0, null, false, null, this);
    }
}
