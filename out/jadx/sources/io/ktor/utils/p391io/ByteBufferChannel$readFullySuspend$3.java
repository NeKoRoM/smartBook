package io.ktor.utils.p391io;

import com.json.mediationsdk.logger.IronSourceError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {IronSourceError.ERROR_BN_LOAD_NO_CONFIG}, m151443m = "readFullySuspend")
final class ByteBufferChannel$readFullySuspend$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169532l;

    /* JADX INFO: renamed from: m */
    Object f169533m;

    /* JADX INFO: renamed from: n */
    int f169534n;

    /* JADX INFO: renamed from: o */
    int f169535o;

    /* JADX INFO: renamed from: p */
    int f169536p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f169537q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteBufferChannel f169538r;

    /* JADX INFO: renamed from: s */
    int f169539s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readFullySuspend$3(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169538r = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169537q = obj;
        this.f169539s |= Integer.MIN_VALUE;
        return this.f169538r.m148398v1(null, 0, 0, this);
    }
}
