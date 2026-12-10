package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1953, 1996}, m151443m = "readUTF8LineToUtf8Suspend")
final class ByteBufferChannel$readUTF8LineToUtf8Suspend$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169589l;

    /* JADX INFO: renamed from: m */
    Object f169590m;

    /* JADX INFO: renamed from: n */
    Object f169591n;

    /* JADX INFO: renamed from: o */
    Object f169592o;

    /* JADX INFO: renamed from: p */
    Object f169593p;

    /* JADX INFO: renamed from: q */
    Object f169594q;

    /* JADX INFO: renamed from: r */
    Object f169595r;

    /* JADX INFO: renamed from: s */
    int f169596s;

    /* JADX INFO: renamed from: t */
    /* synthetic */ Object f169597t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ ByteBufferChannel f169598u;

    /* JADX INFO: renamed from: v */
    int f169599v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$readUTF8LineToUtf8Suspend$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169598u = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169597t = obj;
        this.f169599v |= Integer.MIN_VALUE;
        return this.f169598u.m148303G1(null, 0, this);
    }
}
