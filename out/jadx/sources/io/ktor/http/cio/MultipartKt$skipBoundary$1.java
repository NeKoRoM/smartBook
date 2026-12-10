package io.ktor.http.cio;

import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.http.cio.MultipartKt", m151441f = "Multipart.kt", m151442l = {197, InterfaceC13347c3.c.b.INSTANCE_LOAD_FAILED}, m151443m = "skipBoundary")
final class MultipartKt$skipBoundary$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168232l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f168233m;

    /* JADX INFO: renamed from: n */
    int f168234n;

    MultipartKt$skipBoundary$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168233m = obj;
        this.f168234n |= Integer.MIN_VALUE;
        return MultipartKt.m147402q(null, null, this);
    }
}
