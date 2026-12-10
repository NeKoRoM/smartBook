package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSKt", m151441f = "TLS.kt", m151442l = {23}, m151443m = "tls")
final class TLSKt$tls$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168890l;

    /* JADX INFO: renamed from: m */
    Object f168891m;

    /* JADX INFO: renamed from: n */
    Object f168892n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f168893o;

    /* JADX INFO: renamed from: p */
    int f168894p;

    TLSKt$tls$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168893o = obj;
        this.f168894p |= Integer.MIN_VALUE;
        return TLSKt.m147935a(null, null, null, this);
    }
}
