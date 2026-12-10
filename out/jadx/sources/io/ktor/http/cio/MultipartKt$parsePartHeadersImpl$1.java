package io.ktor.http.cio;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.MultipartKt", m151441f = "Multipart.kt", m151442l = {IronSourceConstants.USING_CACHE_FOR_INIT_EVENT}, m151443m = "parsePartHeadersImpl")
final class MultipartKt$parsePartHeadersImpl$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168226l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168227m;

    /* JADX INFO: renamed from: n */
    int f168228n;

    MultipartKt$parsePartHeadersImpl$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168227m = obj;
        this.f168228n |= Integer.MIN_VALUE;
        return MultipartKt.m147400o(null, this);
    }
}
