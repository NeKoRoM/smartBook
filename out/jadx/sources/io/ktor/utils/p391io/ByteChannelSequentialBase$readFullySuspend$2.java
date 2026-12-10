package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {552}, m151443m = "readFullySuspend")
final class ByteChannelSequentialBase$readFullySuspend$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169805l;

    /* JADX INFO: renamed from: m */
    Object f169806m;

    /* JADX INFO: renamed from: n */
    int f169807n;

    /* JADX INFO: renamed from: o */
    int f169808o;

    /* JADX INFO: renamed from: p */
    int f169809p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f169810q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteChannelSequentialBase f169811r;

    /* JADX INFO: renamed from: s */
    int f169812s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$readFullySuspend$2(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169811r = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169810q = obj;
        this.f169812s |= Integer.MIN_VALUE;
        return this.f169811r.m148527a1(null, 0, 0, this);
    }
}
