package io.ktor.http.content;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.content.MultipartKt", m151441f = "Multipart.kt", m151442l = {136, 141}, m151443m = "readAllParts")
final class MultipartKt$readAllParts$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168311l;

    /* JADX INFO: renamed from: m */
    Object f168312m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f168313n;

    /* JADX INFO: renamed from: o */
    int f168314o;

    MultipartKt$readAllParts$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168313n = obj;
        this.f168314o |= Integer.MIN_VALUE;
        return MultipartKt.m147482b(null, this);
    }
}
