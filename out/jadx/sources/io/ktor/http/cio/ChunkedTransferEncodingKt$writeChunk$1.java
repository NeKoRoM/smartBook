package io.ktor.http.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.ChunkedTransferEncodingKt", m151441f = "ChunkedTransferEncoding.kt", m151442l = {162, 163, 165, 166}, m151443m = "writeChunk-yRinSxo")
final class ChunkedTransferEncodingKt$writeChunk$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168128l;

    /* JADX INFO: renamed from: m */
    Object f168129m;

    /* JADX INFO: renamed from: n */
    int f168130n;

    /* JADX INFO: renamed from: o */
    int f168131o;

    /* JADX INFO: renamed from: p */
    int f168132p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f168133q;

    /* JADX INFO: renamed from: r */
    int f168134r;

    ChunkedTransferEncodingKt$writeChunk$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168133q = obj;
        this.f168134r |= Integer.MIN_VALUE;
        return ChunkedTransferEncodingKt.m147322g(null, null, 0, 0, this);
    }
}
