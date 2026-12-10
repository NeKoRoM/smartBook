package io.ktor.http.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.ChunkedTransferEncodingKt", m151441f = "ChunkedTransferEncoding.kt", m151442l = {76, 86, 92}, m151443m = "decodeChunked")
final class ChunkedTransferEncodingKt$decodeChunked$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168111l;

    /* JADX INFO: renamed from: m */
    Object f168112m;

    /* JADX INFO: renamed from: n */
    Object f168113n;

    /* JADX INFO: renamed from: o */
    long f168114o;

    /* JADX INFO: renamed from: p */
    long f168115p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f168116q;

    /* JADX INFO: renamed from: r */
    int f168117r;

    ChunkedTransferEncodingKt$decodeChunked$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168116q = obj;
        this.f168117r |= Integer.MIN_VALUE;
        return ChunkedTransferEncodingKt.m147317b(null, null, 0L, this);
    }
}
