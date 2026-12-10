package io.ktor.utils.p391io;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ByteChannelSequentialBase", m151441f = "ByteChannelSequential.kt", m151442l = {162}, m151443m = "writeInt$suspendImpl")
final class ByteChannelSequentialBase$writeInt$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f169895l;

    /* JADX INFO: renamed from: m */
    int f169896m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f169897n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ ByteChannelSequentialBase f169898o;

    /* JADX INFO: renamed from: p */
    int f169899p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ByteChannelSequentialBase$writeInt$1(ByteChannelSequentialBase byteChannelSequentialBase, Continuation continuation) {
        super(continuation);
        this.f169898o = byteChannelSequentialBase;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f169897n = obj;
        this.f169899p |= Integer.MIN_VALUE;
        return ByteChannelSequentialBase.m148501F1(this.f169898o, 0, this);
    }
}
