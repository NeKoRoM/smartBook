package io.ktor.utils.p391io;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {IronSourceError.ERROR_BN_LOAD_EXCEPTION}, m151443m = "awaitSuspend")
final class ByteChannelSequentialBase$awaitSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169740l;

    /* JADX INFO: renamed from: m */
    int f169741m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169742n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169743o;

    /* JADX INFO: renamed from: p */
    int f169744p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$awaitSuspend$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169743o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169742n = obj;
        this.f169744p |= Integer.MIN_VALUE;
        return this.f169743o.m148584s0(0, this);
    }
}
