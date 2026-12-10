package io.ktor.http.cio;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.ChunkedTransferEncodingKt", m151441f = "ChunkedTransferEncoding.kt", m151442l = {176, TsExtractor.TS_STREAM_TYPE_SPLICE_INFO, 180, 183, 139}, m151443m = "encodeChunked")
final class ChunkedTransferEncodingKt$encodeChunked$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168121l;

    /* JADX INFO: renamed from: m */
    Object f168122m;

    /* JADX INFO: renamed from: n */
    Object f168123n;

    /* JADX INFO: renamed from: o */
    Object f168124o;

    /* JADX INFO: renamed from: p */
    int f168125p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f168126q;

    /* JADX INFO: renamed from: r */
    int f168127r;

    ChunkedTransferEncodingKt$encodeChunked$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168126q = obj;
        this.f168127r |= Integer.MIN_VALUE;
        return ChunkedTransferEncodingKt.m147319d(null, null, this);
    }
}
