package io.ktor.utils.p391io.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.internal.WriteSessionImpl", m151441f = "WriteSessionImpl.kt", m151442l = {86}, m151443m = "tryAwaitJoinSwitch")
final class WriteSessionImpl$tryAwaitJoinSwitch$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170242l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f170243m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WriteSessionImpl f170244n;

    /* JADX INFO: renamed from: o */
    int f170245o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WriteSessionImpl$tryAwaitJoinSwitch$1(WriteSessionImpl writeSessionImpl, Continuation continuation) {
        super(continuation);
        this.f170244n = writeSessionImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170243m = obj;
        this.f170245o |= Integer.MIN_VALUE;
        return this.f170244n.m149124h(0, this);
    }
}
