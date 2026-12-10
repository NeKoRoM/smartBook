package io.ktor.utils.p391io;

import com.json.mediationsdk.demandOnly.InterfaceC13754e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1156, InterfaceC13754e.a.ERROR_INSTANCE_LOAD_AUCTION_FAILED}, m151443m = "joinFromSuspend")
final class ByteBufferChannel$joinFromSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169455l;

    /* JADX INFO: renamed from: m */
    Object f169456m;

    /* JADX INFO: renamed from: n */
    boolean f169457n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f169458o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ByteBufferChannel f169459p;

    /* JADX INFO: renamed from: q */
    int f169460q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$joinFromSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169459p = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169458o = obj;
        this.f169460q |= Integer.MIN_VALUE;
        return this.f169459p.m148341Z0(null, false, null, this);
    }
}
