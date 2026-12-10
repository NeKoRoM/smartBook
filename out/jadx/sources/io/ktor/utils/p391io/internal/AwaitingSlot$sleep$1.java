package io.ktor.utils.p391io.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.internal.AwaitingSlot", m151441f = "AwaitingSlot.kt", m151442l = {24}, m151443m = "sleep")
final class AwaitingSlot$sleep$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170170l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f170171m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AwaitingSlot f170172n;

    /* JADX INFO: renamed from: o */
    int f170173o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AwaitingSlot$sleep$1(AwaitingSlot awaitingSlot, Continuation continuation) {
        super(continuation);
        this.f170172n = awaitingSlot;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170171m = obj;
        this.f170173o |= Integer.MIN_VALUE;
        return this.f170172n.m149038d(null, this);
    }
}
