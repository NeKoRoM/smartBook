package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialJVM", m151441f = "ByteChannelSequentialJVM.kt", m151442l = {127}, m151443m = "readFullySuspend")
final class ByteChannelSequentialJVM$readFullySuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169928l;

    /* JADX INFO: renamed from: m */
    Object f169929m;

    /* JADX INFO: renamed from: n */
    int f169930n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169931o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteChannelSequentialJVM f169932p;

    /* JADX INFO: renamed from: q */
    int f169933q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialJVM$readFullySuspend$1(ByteChannelSequentialJVM byteChannelSequentialJVM, Continuation continuation) {
        super(continuation);
        this.f169932p = byteChannelSequentialJVM;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169931o = obj;
        this.f169933q |= Integer.MIN_VALUE;
        return this.f169932p.m148599Q1(null, 0, this);
    }
}
