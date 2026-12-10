package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteBufferChannel", m151441f = "ByteBufferChannel.kt", m151442l = {1195, 1266, 1274}, m151443m = "copyDirect$ktor_io")
final class ByteBufferChannel$copyDirect$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: A */
    int f169433A;

    /* JADX INFO: renamed from: l */
    Object f169434l;

    /* JADX INFO: renamed from: m */
    Object f169435m;

    /* JADX INFO: renamed from: n */
    Object f169436n;

    /* JADX INFO: renamed from: o */
    Object f169437o;

    /* JADX INFO: renamed from: p */
    Object f169438p;

    /* JADX INFO: renamed from: q */
    Object f169439q;

    /* JADX INFO: renamed from: r */
    Object f169440r;

    /* JADX INFO: renamed from: s */
    Object f169441s;

    /* JADX INFO: renamed from: t */
    Object f169442t;

    /* JADX INFO: renamed from: u */
    Object f169443u;

    /* JADX INFO: renamed from: v */
    long f169444v;

    /* JADX INFO: renamed from: w */
    long f169445w;

    /* JADX INFO: renamed from: x */
    boolean f169446x;

    /* JADX INFO: renamed from: y */
    /* synthetic */ Object f169447y;

    /* JADX INFO: renamed from: z */
    final /* synthetic */ ByteBufferChannel f169448z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteBufferChannel$copyDirect$1(ByteBufferChannel byteBufferChannel, Continuation continuation) {
        super(continuation);
        this.f169448z = byteBufferChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169447y = obj;
        this.f169433A |= Integer.MIN_VALUE;
        return this.f169448z.m148429N0(null, 0L, null, this);
    }
}
