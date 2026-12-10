package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialJVM", m151441f = "ByteChannelSequentialJVM.kt", m151442l = {245}, m151443m = "writeWhile")
final class ByteChannelSequentialJVM$writeWhile$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169950l;

    /* JADX INFO: renamed from: m */
    Object f169951m;

    /* JADX INFO: renamed from: n */
    Object f169952n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169953o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteChannelSequentialJVM f169954p;

    /* JADX INFO: renamed from: q */
    int f169955q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialJVM$writeWhile$1(ByteChannelSequentialJVM byteChannelSequentialJVM, Continuation continuation) {
        super(continuation);
        this.f169954p = byteChannelSequentialJVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169953o = obj;
        this.f169955q |= Integer.MIN_VALUE;
        return this.f169954p.mo148459k(null, this);
    }
}
