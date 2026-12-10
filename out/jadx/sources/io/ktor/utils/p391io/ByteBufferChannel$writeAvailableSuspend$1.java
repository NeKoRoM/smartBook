package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1065, 1067, 1069}, m151443m = "writeAvailableSuspend")
final class ByteBufferChannel$writeAvailableSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169614l;

    /* JADX INFO: renamed from: m */
    Object f169615m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169616n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteBufferChannel f169617o;

    /* JADX INFO: renamed from: p */
    int f169618p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeAvailableSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169617o = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169616n = obj;
        this.f169618p |= Integer.MIN_VALUE;
        return this.f169617o.m148383p2(null, this);
    }
}
