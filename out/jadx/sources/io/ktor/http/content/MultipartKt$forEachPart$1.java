package io.ktor.http.content;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.content.MultipartKt", m151441f = "Multipart.kt", m151442l = {WebSocketProtocol.PAYLOAD_SHORT, 127}, m151443m = "forEachPart")
final class MultipartKt$forEachPart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168307l;

    /* JADX INFO: renamed from: m */
    Object f168308m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f168309n;

    /* JADX INFO: renamed from: o */
    int f168310o;

    MultipartKt$forEachPart$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168309n = obj;
        this.f168310o |= Integer.MIN_VALUE;
        return MultipartKt.m147481a(null, null, this);
    }
}
