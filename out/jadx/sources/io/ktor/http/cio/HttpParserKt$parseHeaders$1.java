package io.ktor.http.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.HttpParserKt", m151441f = "HttpParser.kt", m151442l = {86}, m151443m = "parseHeaders")
final class HttpParserKt$parseHeaders$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168162l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168163m;

    /* JADX INFO: renamed from: n */
    int f168164n;

    HttpParserKt$parseHeaders$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168163m = obj;
        this.f168164n |= Integer.MIN_VALUE;
        return HttpParserKt.m147369h(null, this);
    }
}
