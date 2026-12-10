package io.ktor.http.cio;

import io.appmetrica.analytics.BuildConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.MultipartKt", m151441f = "Multipart.kt", m151442l = {BuildConfig.API_LEVEL, 117}, m151443m = "parsePart")
final class MultipartKt$parsePart$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168214l;

    /* JADX INFO: renamed from: m */
    Object f168215m;

    /* JADX INFO: renamed from: n */
    Object f168216n;

    /* JADX INFO: renamed from: o */
    long f168217o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f168218p;

    /* JADX INFO: renamed from: q */
    int f168219q;

    MultipartKt$parsePart$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168218p = obj;
        this.f168219q |= Integer.MIN_VALUE;
        return MultipartKt.m147397l(null, null, null, 0L, this);
    }
}
