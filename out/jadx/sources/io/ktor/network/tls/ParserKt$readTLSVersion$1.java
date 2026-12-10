package io.ktor.network.tls;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.ParserKt", m151441f = "Parser.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DTS}, m151443m = "readTLSVersion")
final class ParserKt$readTLSVersion$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168722l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168723m;

    /* JADX INFO: renamed from: n */
    int f168724n;

    ParserKt$readTLSVersion$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168723m = obj;
        this.f168724n |= Integer.MIN_VALUE;
        return ParserKt.m147825j(null, this);
    }
}
