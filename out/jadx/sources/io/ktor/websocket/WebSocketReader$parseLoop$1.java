package io.ktor.websocket;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.WebSocketReader", m151441f = "WebSocketReader.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS, 97}, m151443m = "parseLoop")
final class WebSocketReader$parseLoop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170598l;

    /* JADX INFO: renamed from: m */
    Object f170599m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f170600n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ WebSocketReader f170601o;

    /* JADX INFO: renamed from: p */
    int f170602p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketReader$parseLoop$1(WebSocketReader webSocketReader, Continuation continuation) {
        super(continuation);
        this.f170601o = webSocketReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170600n = obj;
        this.f170602p |= Integer.MIN_VALUE;
        return this.f170601o.m149331f(null, this);
    }
}
