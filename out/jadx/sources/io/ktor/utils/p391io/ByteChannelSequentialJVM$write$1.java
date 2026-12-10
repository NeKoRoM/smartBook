package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialJVM", m151441f = "ByteChannelSequentialJVM.kt", m151442l = {233}, m151443m = "write")
final class ByteChannelSequentialJVM$write$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169934l;

    /* JADX INFO: renamed from: m */
    Object f169935m;

    /* JADX INFO: renamed from: n */
    int f169936n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169937o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteChannelSequentialJVM f169938p;

    /* JADX INFO: renamed from: q */
    int f169939q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialJVM$write$1(ByteChannelSequentialJVM byteChannelSequentialJVM, Continuation continuation) {
        super(continuation);
        this.f169938p = byteChannelSequentialJVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169937o = obj;
        this.f169939q |= Integer.MIN_VALUE;
        return this.f169938p.mo148457j(0, null, this);
    }
}
