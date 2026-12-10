package io.ktor.network.tls;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "io.ktor.network.tls.TLSClientSessionJvmKt", m151441f = "TLSClientSessionJvm.kt", m151442l = {26}, m151443m = "openTLSSession")
final class TLSClientSessionJvmKt$openTLSSession$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f168854l;

    /* JADX INFO: renamed from: m */
    Object f168855m;

    /* JADX INFO: renamed from: n */
    Object f168856n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f168857o;

    /* JADX INFO: renamed from: p */
    int f168858p;

    TLSClientSessionJvmKt$openTLSSession$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f168857o = obj;
        this.f168858p |= Integer.MIN_VALUE;
        return TLSClientSessionJvmKt.m147904a(null, null, null, null, null, this);
    }
}
