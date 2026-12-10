package io.ktor.utils.p391io;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.utils.io.ReadSessionKt", m151441f = "ReadSession.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, m151443m = "requestBufferFallback")
final class ReadSessionKt$requestBufferFallback$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170074l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f170075m;

    /* JADX INFO: renamed from: n */
    int f170076n;

    ReadSessionKt$requestBufferFallback$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170075m = obj;
        this.f170076n |= Integer.MIN_VALUE;
        return ReadSessionKt.m148696f(null, 0, this);
    }
}
