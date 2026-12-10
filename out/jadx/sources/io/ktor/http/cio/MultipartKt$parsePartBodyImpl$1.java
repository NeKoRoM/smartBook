package io.ktor.http.cio;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.MultipartKt", m151441f = "Multipart.kt", m151442l = {175, 177}, m151443m = "parsePartBodyImpl")
final class MultipartKt$parsePartBodyImpl$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168220l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168221m;

    /* JADX INFO: renamed from: n */
    int f168222n;

    MultipartKt$parsePartBodyImpl$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168221m = obj;
        this.f168222n |= Integer.MIN_VALUE;
        return MultipartKt.m147398m(null, null, null, null, 0L, this);
    }
}
