package io.ktor.utils.p391io;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION}, m151443m = "readFullySuspend")
final class ByteBufferChannel$readFullySuspend$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169525l;

    /* JADX INFO: renamed from: m */
    Object f169526m;

    /* JADX INFO: renamed from: n */
    int f169527n;

    /* JADX INFO: renamed from: o */
    int f169528o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f169529p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ ByteBufferChannel f169530q;

    /* JADX INFO: renamed from: r */
    int f169531r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readFullySuspend$2(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169530q = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169529p = obj;
        this.f169531r |= Integer.MIN_VALUE;
        return this.f169530q.m148392t1(null, 0, this);
    }
}
