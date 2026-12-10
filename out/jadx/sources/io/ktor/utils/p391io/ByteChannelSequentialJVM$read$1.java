package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialJVM", m151441f = "ByteChannelSequentialJVM.kt", m151442l = {195}, m151443m = "read")
final class ByteChannelSequentialJVM$read$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169917l;

    /* JADX INFO: renamed from: m */
    Object f169918m;

    /* JADX INFO: renamed from: n */
    int f169919n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169920o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteChannelSequentialJVM f169921p;

    /* JADX INFO: renamed from: q */
    int f169922q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialJVM$read$1(ByteChannelSequentialJVM byteChannelSequentialJVM, Continuation continuation) {
        super(continuation);
        this.f169921p = byteChannelSequentialJVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169920o = obj;
        this.f169922q |= Integer.MIN_VALUE;
        return this.f169921p.mo148428N(0, null, this);
    }
}
