package com.kursx.smartbook.reader.holder.fb2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.holder.fb2.PHolder", m151441f = "PHolder.kt", m151442l = {67}, m151443m = "initText$suspendImpl")
final class PHolder$initText$1<T> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f113568l;

    /* JADX INFO: renamed from: m */
    Object f113569m;

    /* JADX INFO: renamed from: n */
    Object f113570n;

    /* JADX INFO: renamed from: o */
    Object f113571o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f113572p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ PHolder f113573q;

    /* JADX INFO: renamed from: r */
    int f113574r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PHolder$initText$1(PHolder pHolder, Continuation continuation) {
        super(continuation);
        this.f113573q = pHolder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f113572p = obj;
        this.f113574r |= Integer.MIN_VALUE;
        return PHolder.m105577x0(this.f113573q, null, 0, null, false, null, this);
    }
}
