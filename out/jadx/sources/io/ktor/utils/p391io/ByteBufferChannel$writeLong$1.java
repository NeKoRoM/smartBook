package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {941, 941, 941, 2386, 2441, 941, 941, 2468}, m151443m = "writeLong$suspendImpl")
final class ByteBufferChannel$writeLong$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    long f169657l;

    /* JADX INFO: renamed from: m */
    Object f169658m;

    /* JADX INFO: renamed from: n */
    Object f169659n;

    /* JADX INFO: renamed from: o */
    Object f169660o;

    /* JADX INFO: renamed from: p */
    int f169661p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f169662q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ ByteBufferChannel f169663r;

    /* JADX INFO: renamed from: s */
    int f169664s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$writeLong$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169663r = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169662q = obj;
        this.f169664s |= Integer.MIN_VALUE;
        return ByteBufferChannel.m148411z2(this.f169663r, 0L, this);
    }
}
