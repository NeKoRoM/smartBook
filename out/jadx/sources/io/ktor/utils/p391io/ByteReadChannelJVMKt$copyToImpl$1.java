package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteReadChannelJVMKt", m151441f = "ByteReadChannelJVM.kt", m151442l = {302, 305}, m151443m = "copyToImpl")
final class ByteReadChannelJVMKt$copyToImpl$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169960l;

    /* JADX INFO: renamed from: m */
    Object f169961m;

    /* JADX INFO: renamed from: n */
    Object f169962n;

    /* JADX INFO: renamed from: o */
    long f169963o;

    /* JADX INFO: renamed from: p */
    long f169964p;

    /* JADX INFO: renamed from: q */
    int f169965q;

    /* JADX INFO: renamed from: r */
    int f169966r;

    /* JADX INFO: renamed from: s */
    /* synthetic */ Object f169967s;

    /* JADX INFO: renamed from: t */
    int f169968t;

    ByteReadChannelJVMKt$copyToImpl$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169967s = obj;
        this.f169968t |= Integer.MIN_VALUE;
        return ByteReadChannelJVMKt.m148611d(null, null, 0L, this);
    }
}
