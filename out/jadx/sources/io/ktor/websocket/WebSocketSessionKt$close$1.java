package io.ktor.websocket;

import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.WebSocketSessionKt", m151441f = "WebSocketSession.kt", m151442l = {InterfaceC13347c3.d.b.INSTANCE_DESTROYED, 113}, m151443m = CampaignEx.JSON_NATIVE_VIDEO_CLOSE)
final class WebSocketSessionKt$close$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170612l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f170613m;

    /* JADX INFO: renamed from: n */
    int f170614n;

    WebSocketSessionKt$close$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170613m = obj;
        this.f170614n |= Integer.MIN_VALUE;
        return WebSocketSessionKt.m149337a(null, null, this);
    }
}
