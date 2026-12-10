package io.ktor.websocket;

import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.WebSocketReader", m151441f = "WebSocketReader.kt", m151442l = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH, IronSourceConstants.TEST_SUITE_OPENED_SUCCESSFULLY}, m151443m = "readLoop")
final class WebSocketReader$readLoop$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170603l;

    /* JADX INFO: renamed from: m */
    Object f170604m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f170605n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ WebSocketReader f170606o;

    /* JADX INFO: renamed from: p */
    int f170607p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WebSocketReader$readLoop$1(WebSocketReader webSocketReader, Continuation continuation) {
        super(continuation);
        this.f170606o = webSocketReader;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170605n = obj;
        this.f170607p |= Integer.MIN_VALUE;
        return this.f170606o.m149332g(null, this);
    }
}
