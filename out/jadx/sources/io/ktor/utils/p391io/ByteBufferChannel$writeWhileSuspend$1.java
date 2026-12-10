package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1532, 1544}, m151443m = "writeWhileSuspend")
final class ByteBufferChannel$writeWhileSuspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169695l;

    /* JADX INFO: renamed from: m */
    Object f169696m;

    /* JADX INFO: renamed from: n */
    Object f169697n;

    /* JADX INFO: renamed from: o */
    Object f169698o;

    /* JADX INFO: renamed from: p */
    Object f169699p;

    /* JADX INFO: renamed from: q */
    Object f169700q;

    /* JADX INFO: renamed from: r */
    Object f169701r;

    /* JADX INFO: renamed from: s */
    Object f169702s;

    /* JADX INFO: renamed from: t */
    Object f169703t;

    /* JADX INFO: renamed from: u */
    long f169704u;

    /* JADX INFO: renamed from: v */
    /* synthetic */ Object f169705v;

    /* JADX INFO: renamed from: w */
    final /* synthetic */ ByteBufferChannel f169706w;

    /* JADX INFO: renamed from: x */
    int f169707x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeWhileSuspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169706w = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169705v = obj;
        this.f169707x |= Integer.MIN_VALUE;
        return this.f169706w.m148317L2(null, this);
    }
}
