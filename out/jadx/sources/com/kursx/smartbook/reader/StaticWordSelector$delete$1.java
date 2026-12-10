package com.kursx.smartbook.reader;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.StaticWordSelector", m151441f = "StaticWordSelector.kt", m151442l = {66}, m151443m = "delete")
final class StaticWordSelector$delete$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f113004l;

    /* JADX INFO: renamed from: m */
    Object f113005m;

    /* JADX INFO: renamed from: n */
    Object f113006n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f113007o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ StaticWordSelector f113008p;

    /* JADX INFO: renamed from: q */
    int f113009q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StaticWordSelector$delete$1(StaticWordSelector staticWordSelector, Continuation continuation) {
        super(continuation);
        this.f113008p = staticWordSelector;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f113007o = obj;
        this.f113009q |= Integer.MIN_VALUE;
        return this.f113008p.mo101473b(null, null, this);
    }
}
