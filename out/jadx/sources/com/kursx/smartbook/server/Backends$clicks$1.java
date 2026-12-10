package com.kursx.smartbook.server;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.server.Backends", m151441f = "Backends.kt", m151442l = {69}, m151443m = "clicks")
final class Backends$clicks$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f114461l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Backends f114462m;

    /* JADX INFO: renamed from: n */
    int f114463n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Backends$clicks$1(Backends backends, Continuation continuation) {
        super(continuation);
        this.f114462m = backends;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f114461l = obj;
        this.f114463n |= Integer.MIN_VALUE;
        return this.f114462m.m106039e(null, this);
    }
}
