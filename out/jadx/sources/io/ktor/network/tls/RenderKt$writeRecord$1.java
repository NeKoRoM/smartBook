package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.RenderKt", m151441f = "Render.kt", m151442l = {17, 18, 19, 20, 21}, m151443m = "writeRecord")
final class RenderKt$writeRecord$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168725l;

    /* JADX INFO: renamed from: m */
    Object f168726m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f168727n;

    /* JADX INFO: renamed from: o */
    int f168728o;

    RenderKt$writeRecord$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168727n = obj;
        this.f168728o |= Integer.MIN_VALUE;
        return RenderKt.m147840n(null, null, this);
    }
}
