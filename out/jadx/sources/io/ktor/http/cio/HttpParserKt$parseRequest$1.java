package io.ktor.http.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.HttpParserKt", m151441f = "HttpParser.kt", m151442l = {30, 45}, m151443m = "parseRequest")
final class HttpParserKt$parseRequest$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168172l;

    /* JADX INFO: renamed from: m */
    Object f168173m;

    /* JADX INFO: renamed from: n */
    Object f168174n;

    /* JADX INFO: renamed from: o */
    Object f168175o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f168176p;

    /* JADX INFO: renamed from: q */
    int f168177q;

    HttpParserKt$parseRequest$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168176p = obj;
        this.f168177q |= Integer.MIN_VALUE;
        return HttpParserKt.m147373l(null, this);
    }
}
