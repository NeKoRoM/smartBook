package io.ktor.http.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.MultipartKt", m151441f = "Multipart.kt", m151442l = {368, 371}, m151443m = "copyUntilBoundary")
final class MultipartKt$copyUntilBoundary$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168194l;

    /* JADX INFO: renamed from: m */
    Object f168195m;

    /* JADX INFO: renamed from: n */
    Object f168196n;

    /* JADX INFO: renamed from: o */
    Object f168197o;

    /* JADX INFO: renamed from: p */
    Object f168198p;

    /* JADX INFO: renamed from: q */
    long f168199q;

    /* JADX INFO: renamed from: r */
    long f168200r;

    /* JADX INFO: renamed from: s */
    int f168201s;

    /* JADX INFO: renamed from: t */
    /* synthetic */ Object f168202t;

    /* JADX INFO: renamed from: u */
    int f168203u;

    MultipartKt$copyUntilBoundary$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168202t = obj;
        this.f168203u |= Integer.MIN_VALUE;
        return MultipartKt.m147395j(null, null, null, null, 0L, this);
    }
}
