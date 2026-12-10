package io.ktor.http.cio;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.HttpParserKt", m151441f = "HttpParser.kt", m151442l = {63, IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN}, m151443m = "parseResponse")
final class HttpParserKt$parseResponse$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168178l;

    /* JADX INFO: renamed from: m */
    Object f168179m;

    /* JADX INFO: renamed from: n */
    Object f168180n;

    /* JADX INFO: renamed from: o */
    int f168181o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f168182p;

    /* JADX INFO: renamed from: q */
    int f168183q;

    HttpParserKt$parseResponse$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168182p = obj;
        this.f168183q |= Integer.MIN_VALUE;
        return HttpParserKt.m147374m(null, this);
    }
}
