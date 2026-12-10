package io.ktor.websocket;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.websocket.RawWebSocketCommonKt", m151441f = "RawWebSocketCommon.kt", m151442l = {207, 208, 211, 212, 217, 225}, m151443m = "readFrame")
final class RawWebSocketCommonKt$readFrame$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f170514l;

    /* JADX INFO: renamed from: m */
    long f170515m;

    /* JADX INFO: renamed from: n */
    long f170516n;

    /* JADX INFO: renamed from: o */
    int f170517o;

    /* JADX INFO: renamed from: p */
    int f170518p;

    /* JADX INFO: renamed from: q */
    byte f170519q;

    /* JADX INFO: renamed from: r */
    byte f170520r;

    /* JADX INFO: renamed from: s */
    /* synthetic */ Object f170521s;

    /* JADX INFO: renamed from: t */
    int f170522t;

    RawWebSocketCommonKt$readFrame$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f170521s = obj;
        this.f170522t |= Integer.MIN_VALUE;
        return RawWebSocketCommonKt.m149277b(null, 0L, 0, this);
    }
}
