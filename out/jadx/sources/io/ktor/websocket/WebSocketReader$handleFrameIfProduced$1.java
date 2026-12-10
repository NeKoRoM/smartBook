package io.ktor.websocket;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.WebSocketReader", m151441f = "WebSocketReader.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_DESTROYED}, m151443m = "handleFrameIfProduced")
final class WebSocketReader$handleFrameIfProduced$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170594l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f170595m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ WebSocketReader f170596n;

    /* JADX INFO: renamed from: o */
    int f170597o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketReader$handleFrameIfProduced$1(WebSocketReader webSocketReader, Continuation continuation) {
        super(continuation);
        this.f170596n = webSocketReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170595m = obj;
        this.f170597o |= Integer.MIN_VALUE;
        return this.f170596n.m149330e(this);
    }
}
