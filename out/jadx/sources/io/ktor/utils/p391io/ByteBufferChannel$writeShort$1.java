package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {933, 933, 933, 2386, 2441, 933, 933, 2468}, m151443m = "writeShort$suspendImpl")
final class ByteBufferChannel$writeShort$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    short f169670l;

    /* JADX INFO: renamed from: m */
    Object f169671m;

    /* JADX INFO: renamed from: n */
    Object f169672n;

    /* JADX INFO: renamed from: o */
    Object f169673o;

    /* JADX INFO: renamed from: p */
    int f169674p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f169675q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteBufferChannel f169676r;

    /* JADX INFO: renamed from: s */
    int f169677s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeShort$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169676r = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169675q = obj;
        this.f169677s |= Integer.MIN_VALUE;
        return ByteBufferChannel.m148292C2(this.f169676r, (short) 0, this);
    }
}
