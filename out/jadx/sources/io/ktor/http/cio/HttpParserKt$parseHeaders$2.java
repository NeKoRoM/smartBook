package io.ktor.http.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.HttpParserKt", m151441f = "HttpParser.kt", m151442l = {101}, m151443m = "parseHeaders")
final class HttpParserKt$parseHeaders$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168165l;

    /* JADX INFO: renamed from: m */
    Object f168166m;

    /* JADX INFO: renamed from: n */
    Object f168167n;

    /* JADX INFO: renamed from: o */
    Object f168168o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f168169p;

    /* JADX INFO: renamed from: q */
    int f168170q;

    HttpParserKt$parseHeaders$2(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168169p = obj;
        this.f168170q |= Integer.MIN_VALUE;
        return HttpParserKt.m147368g(null, null, null, this);
    }
}
