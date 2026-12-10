package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.RawWebSocketCommonKt", m151441f = "RawWebSocketCommon.kt", m151442l = {169, 179, 182, 183, 191, 196}, m151443m = "writeFrame")
final class RawWebSocketCommonKt$writeFrame$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170524l;

    /* JADX INFO: renamed from: m */
    Object f170525m;

    /* JADX INFO: renamed from: n */
    boolean f170526n;

    /* JADX INFO: renamed from: o */
    int f170527o;

    /* JADX INFO: renamed from: p */
    int f170528p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f170529q;

    /* JADX INFO: renamed from: r */
    int f170530r;

    RawWebSocketCommonKt$writeFrame$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170529q = obj;
        this.f170530r |= Integer.MIN_VALUE;
        return RawWebSocketCommonKt.m149278c(null, null, false, this);
    }
}
